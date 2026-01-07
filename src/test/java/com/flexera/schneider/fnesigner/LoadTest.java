package com.flexera.schneider.fnesigner;

import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

public class LoadTest {

  private static void loadNativeLibrary(final String libname) {
    System.out.printf("loading library | %s | %s \n",  libname, System.mapLibraryName(libname));
    
    System.loadLibrary(libname);
    
    System.out.println("OK");
  }
  
  public static void main(String[] args) {
    try {
      
      loadNativeLibrary("NovaJni");
      
      loadNativeLibrary("FlxCore64");
      
      System.out.println("OK");
    }
    catch (final Throwable t) {
      System.err.printf("%s | %s\n", t.getClass().getSimpleName(), t.getLocalizedMessage());
    }
    finally {
      
    }
  }

}
