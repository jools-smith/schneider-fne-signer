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

  private final static String novaVersion = "2025.09.10";
  private final static long novaBuild = 0x68C138D0;

  /** populated from native code **/
  private final String identity;

  /** populated from native code **/
  private final String message;

  /** populated from native code **/
  private final String nativeLibraryVersion;
  private final String fneToolkitVersion;
  private final String compilerVersion;
  private final String traVersion;
  
  private native boolean process();

  private native boolean version();
  
  private native boolean initialize();

  // load native libraries
  static {
    LOG.info("Nova License Generator | {} | {}", novaVersion, Long.toHexString(novaBuild).toUpperCase());

    Stream.of("FlxCore64", "NovaJni").forEach(lib -> {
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
      this.identity = "";
      this.nativeLibraryVersion = "";
      this.fneToolkitVersion = "";
      this.message = "";
      this.compilerVersion = "";
      this.traVersion = "";
  }
  
  public boolean populateIdentity() {
    try {
      boolean status;
      
      status =initialize();
      if (!status) {
        throw new AssertionError("Unable to initialize native library");        
      }
      
      status = version();
      if (!status) {
        throw new AssertionError("Unable to retrieve native library version");    
      }
  
      LOG.info("Native Library | {}", this.nativeLibraryVersion);
      LOG.info("TRA Version    | {}", this.traVersion);
      LOG.info("FNE Toolkit    | {}", this.fneToolkitVersion);
      LOG.info("GNU Toolchain  | {}", this.compilerVersion);
      
      /* call out to JNI to populate the identity field */
      status = process();
      if (!status) {
        throw new AssertionError("Unable to retrieve back-office identity");  
      }
      
      LOG.info("Back-office identity populated | {}", this.message);
      return true;
    }
    catch (final Throwable e) {
      LOG.error("{} | {}", e.getMessage(), this.message);
      return false;
    }
    finally {
      
    }
  }

  public String getIdentity() throws Exception {
    // generate on the fly
    return DatatypeConverter.printBase64Binary(NovaGenerator.singleton.unpack(this.identity));
  }

  public String getMessage() { return this.message; }

}
