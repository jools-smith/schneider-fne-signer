/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.Base64;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * epoch wraper
 */
final class BuildVersion {
  final long build;

  public BuildVersion(final long build) {
    this.build = build;
  }

  public long getBuild() {
    return this.build;
  }

  public String getTimestamp() {
    return Instant.ofEpochMilli(this.build).toString();
  }

  public String getVersion() {
    return getTimestamp().substring(0, 10).replace("-", ".");
  }

  public String getTime() {
    return getTimestamp().substring(11, 23);
  }
}

/**
 * @author juliansmith
 */
public final class Nova {
  private static final Logger LOG = LoggerFactory.getLogger(Nova.class);

  private final static BuildVersion version = new BuildVersion(1767719082536L);

  // load native libraries
  static {
    LOG.info("Nova License Generator | {} | {} | {}", version.getVersion(), version.getBuild(), version.getTimestamp());

    Stream.of("FlxCore64", "NovaJni").forEach(lib -> {
      try {
        System.loadLibrary(lib);
        LOG.info("Loaded native library | {}", lib);
      }
      catch (final Throwable t) {
        LOG.error("Exception {} | {} | {}", t.getClass().getSimpleName(), t.getLocalizedMessage(), lib);
      }
    });
  }

  /** get identity */
  private native boolean process();

  /** get toolchain, TRA, FNE etc... versino info */
  private native boolean version();

  /** do setup */
  private native boolean initialize();

  /** populated from native code **/
  private final String identity;
  private final String message;
  private final String nativeLibraryVersion;
  private final String fneToolkitVersion;
  private final String compilerVersion;
  private final String traVersion;
  private final String identityKeySecret;
  /** populated from native code **/

  private AtomicBoolean initialized;

  public Nova() {
    this.identity = this.nativeLibraryVersion = this.fneToolkitVersion = this.message = this.compilerVersion = this.traVersion = this.identityKeySecret = "uninitialized";

    this.initialized = new AtomicBoolean(false);
  }

  public boolean populateBackOfficeIdentity() {
    try {
      /*
       * call out to JNI to initialize livrary -- will allow TRA to check for
       * tampering
       */
      var status = initialize();
      if (!status) {
        throw new AssertionError("Unable to initialize native library");
      }

      /*
       * call out to JNI to initialize livrary -- will allow TRA to check for
       * tampering
       */
      status = version();
      if (!status) {
        throw new AssertionError("Unable to retrieve native library version");
      }

      LOG.info("Nova Library  | {}", this.nativeLibraryVersion);
      LOG.info("TRA Version   | {}", this.traVersion);
      LOG.info("FNE Toolkit   | {}", this.fneToolkitVersion);
      LOG.info("GNU Toolchain | {}", this.compilerVersion);
      LOG.info("Secret        | {}", this.identityKeySecret);
      /* call out to JNI to populate the identity field */
      status = process();
      if (!status) {
        throw new AssertionError("Unable to retrieve back-office identity");
      }

      try (final var in = getClass().getClassLoader().getResourceAsStream("LicseningProperties.xml")) {
        final var properties = new Properties();

        properties.loadFromXML(in);

        var data = properties.getProperty("application.data");
        if (data == null) {
          throw new RuntimeException("application.data property not found");
        }

        var xor = Base64.getDecoder().decode(data);
        var password = Base64.getDecoder().decode(this.identityKeySecret);
        
        for (var i = 0; i < password.length; i++) {
          password[i] ^= xor[i];
        }

        // set actual AES key
        NovaGenerator.singleton.setKey64(Base64.getEncoder().encodeToString(password));
      }
      
      LOG.info("Back-office identity populated | {}", this.message);

      this.initialized.set(status);
    }
    catch (final Throwable e) {
      LOG.error("{} | {} | {}", e.getClass().getSimpleName(), e.getMessage(), this.message);
    }

    return this.initialized.get();
  }

  public String getIdentity() throws GeneralSecurityException {
    // generate on the fly
    if (!this.initialized.get()) {
      throw new GeneralSecurityException("Native library has not been initialized");
    }
    else {
//      return DatatypeConverter.printBase64Binary(NovaGenerator.singleton.unpack(this.identity));
      return Base64.getEncoder().encodeToString(NovaGenerator.singleton.unpack(this.identity));
    }
  }

  public String getMessage() {
    /**
     * message may be returned even if native library has not been initialized
     * correctly
     */
    return this.message;
  }

}
