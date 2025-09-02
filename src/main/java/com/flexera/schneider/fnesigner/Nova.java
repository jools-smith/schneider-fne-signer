/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.bind.DatatypeConverter;
import java.util.stream.Stream;

/**
 * @author juliansmith
 */
public final class Nova {
    private static final Logger LOG = LoggerFactory.getLogger(Nova.class);

    /** populated from native code **/
    private String identity;

    /** populated from native code **/
    private String message;

    private native boolean process();

    static {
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
        boolean status = process();
        if (!status) {
            LOG.error("Populate identity failed {}", message);
        }
        else {
//            System.out.println("ENCRYPTED-64");
//            System.out.println(identity);

            final byte[] id = NovaGenerator.singleton.unpack(identity);

//            System.out.println("DECRYPTED");
//            System.out.printf("Length = %d\n", id.length);

            identity = DatatypeConverter.printBase64Binary(id);
//            System.out.println("DECRYPTED-64");
//            System.out.println(identity);

//            status = NovaBackofficeIdentity.validate(identity);
//            if (status)
//            {
//                System.out.println("BO IDENTITY MATCHES!!!");
//            }
//            else
//            {
//                System.out.println("############ FAIL ######################");
//            }
        }

        return status;
    }

    public String getIdentity() {
        return identity;
    }

    public String getMessage() {
        return message;
    }

}
