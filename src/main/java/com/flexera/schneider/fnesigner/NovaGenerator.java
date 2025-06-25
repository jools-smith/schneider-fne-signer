/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;

/**
 *
 * @author jools
 */
public class NovaGenerator
{
    private final String algorithm;
    private final String instance;
    private String key64;   
    
    // this is the only instance
    final static NovaGenerator singleton = new NovaGenerator();
    
    static
    {
        singleton.key64 = "T2ybGsO2FrJ0ASK2ZMB9nQ==";
    }
    
   
    public void setKey64(String key64)
    {
        this.key64 = key64;
    }

    IvParameterSpec ivspec = 
            new IvParameterSpec(
                    new byte[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 });
    
    private NovaGenerator()
    {
        this("AES", "AES/CBC/PKCS5Padding");
    }
    
    public NovaGenerator(final String algorithm, final String instance)
    {
        this.algorithm = algorithm;
        this.instance = instance;
    }
    
    void generateKey() throws Exception
    {
        final KeyGenerator generator = KeyGenerator.getInstance(this.algorithm);
        generator.init(128);
        
        final SecretKey key = generator.generateKey();
        this.key64 = DatatypeConverter.printBase64Binary(key.getEncoded());
    }
    
    public String pack(final byte[] plainText) throws Exception
    { 
        final SecretKey key = new SecretKeySpec(
                DatatypeConverter.parseBase64Binary(this.key64), this.algorithm);
        
        final Cipher cipher = Cipher.getInstance(this.instance);

        cipher.init(Cipher.ENCRYPT_MODE, key, this.ivspec);

        return DatatypeConverter.printBase64Binary(
                cipher.doFinal(plainText));
    }
    
    byte[] unpack(final String cypherText64) throws Exception
    {
        final SecretKey key = new SecretKeySpec(
                DatatypeConverter.parseBase64Binary(this.key64), this.algorithm);
        
        final Cipher cipher = Cipher.getInstance(this.instance);

        cipher.init(Cipher.DECRYPT_MODE, key, this.ivspec);

        return cipher.doFinal(
                DatatypeConverter.parseBase64Binary(cypherText64));
    }
    
    public String getAlgorithm()
    {
        return algorithm;
    }

    public String getInstance()
    {
        return instance;
    }

    public String getKey64()
    {
        return key64;
    }
}
