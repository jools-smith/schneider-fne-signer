/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import javax.xml.bind.DatatypeConverter;

/**
 *
 * @author juliansmith
 */
public final class Nova
{
    private String identity;
    private String message; 
        
    private native boolean process();
    
    static
    {
        System.loadLibrary("NovaJni");        
    }    
    
    public boolean populateIdentity() throws Exception
    {
        boolean status = process();
        if (status)
        {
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

    public String getIdentity()
    {       
        return identity;
    }
        
    public String getMessage() 
    {
        return message;
    }  
    

}
