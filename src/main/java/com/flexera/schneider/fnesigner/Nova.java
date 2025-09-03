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

  private final static String version = "2025.09.03";

  /** populated from native code **/
  private String identity;

  /** populated from native code **/
  private String message;

  private native boolean process();

  static {
    LOG.info("Nova License Generator version {}", version);
    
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

  public boolean populateIdentity() throws Exception {
    /* call out to JNI to populate the identity field */
    final var status = process();
    if (!status) {
      LOG.error("Populate identity | {}", this.message);
    }
    else {
      LOG.info("Populate identity | {}", this.message);

//      this.identity = DatatypeConverter.printBase64Binary(NovaGenerator.singleton.unpack(this.identity));
    }

    return status;
  }

  public String getIdentity() throws Exception {
    /** generate on the fly **/
    return DatatypeConverter.printBase64Binary(NovaGenerator.singleton.unpack(this.identity)); 
  }

  public String getMessage() { return this.message; }

}
