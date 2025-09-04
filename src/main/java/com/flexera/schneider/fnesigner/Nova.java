/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import java.util.stream.Stream;

import javax.xml.bind.DatatypeConverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author juliansmith
 */
public final class Nova {
  private static final Logger LOG = LoggerFactory.getLogger(Nova.class);

  private final static String novaVersion = "2025.09.03";
  private final static long novaBuild = 0x68B86826;

  /** populated from native code **/
  private final String identity;

  /** populated from native code **/
  private final String message;

  /** populated from native code **/
  private final String nativeLibraryVersion;
  private final String fneToolkitVersion;
  private final String compilerVersion;
  
  private native boolean process();

  private native boolean version();

  // load native libraries
  static {
    LOG.info("Nova License Generator | {} | {}", novaVersion, Long.toHexString(novaBuild).toUpperCase());

    Stream.of("FlxCore64", "nova-jni").forEach(lib -> {
      try {
        System.loadLibrary(lib);
        LOG.debug("loaded native library {}", lib);
      }
      catch (final Throwable t) {
        LOG.error("Exception {} | {} | {}", t.getClass().getSimpleName(), t.getLocalizedMessage(), lib);
      }
    });
  }

  public Nova() {
      this.identity = null;
      this.nativeLibraryVersion = null;
      this.fneToolkitVersion = null;
      this.message = null;
      this.compilerVersion = null;
  }
  public boolean populateIdentity() {
    var status = version();
    if (!status) {
      LOG.error("Unable to retrieve native library version | {}", this.message);
    }
    else {
      LOG.info("Native library | {}", this.nativeLibraryVersion);
      LOG.info("FNE toolkit | {}", this.fneToolkitVersion);
      LOG.info("GNU compiler | {}", this.compilerVersion);
      
      /* call out to JNI to populate the identity field */
      status = process();
      if (!status) {
        LOG.error("Unable to retrieve back-office identity | {}", this.message);
      }
      else {
        LOG.info("Back-office identity populated");
      }
    }
    return status;
  }

  public String getIdentity() throws Exception {
    // generate on the fly
    return DatatypeConverter.printBase64Binary(NovaGenerator.singleton.unpack(this.identity));
  }

  public String getMessage() { return this.message; }

}
