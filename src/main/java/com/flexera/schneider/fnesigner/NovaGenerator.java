/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

import java.security.GeneralSecurityException;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
//import javax.xml.bind.DatatypeConverter;

/**
 * @author jools
 */
public final class NovaGenerator {
  private final String algorithm;
  private final String instance;
  private String key64;

  // this is the only instance
  final static NovaGenerator singleton = new NovaGenerator();

//  static {
//    singleton.key64 = ""; //"T2ybGsO2FrJ0ASK2ZMB9nQ==";
//  }

  public void setKey64(final String key64) { this.key64 = key64; }

  final IvParameterSpec ivspec = new IvParameterSpec(new byte[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 });

  private NovaGenerator() {
    this("AES", "AES/CBC/PKCS5Padding");
    
    this.key64 = "";
  }

  public NovaGenerator(final String algorithm, final String instance) {
    this.algorithm = algorithm;
    this.instance = instance;
  }

  void generateKey() throws Exception {
    final var generator = KeyGenerator.getInstance(this.algorithm);
    generator.init(128);

    final var key = generator.generateKey();
//    this.key64 = DatatypeConverter.printBase64Binary(key.getEncoded());
    
    this.key64 = Base64.getEncoder().encodeToString(key.getEncoded());
  }

  public String pack(final byte[] plainText) throws Exception {
//    final SecretKey key = new SecretKeySpec(DatatypeConverter.parseBase64Binary(this.key64), this.algorithm);
    final SecretKey key = new SecretKeySpec(Base64.getDecoder().decode(this.key64), this.algorithm);
    final var cipher = Cipher.getInstance(this.instance);

    cipher.init(Cipher.ENCRYPT_MODE, key, this.ivspec);

    //return DatatypeConverter.printBase64Binary(cipher.doFinal(plainText));
    return Base64.getEncoder().encodeToString(cipher.doFinal(plainText));
  }

  byte[] unpack(final String cypherText64) throws GeneralSecurityException {
//    final SecretKey key = new SecretKeySpec(DatatypeConverter.parseBase64Binary(this.key64), this.algorithm);
    final SecretKey key = new SecretKeySpec(Base64.getDecoder().decode(this.key64), this.algorithm);
    final var cipher = Cipher.getInstance(this.instance);

    cipher.init(Cipher.DECRYPT_MODE, key, this.ivspec);

//    return cipher.doFinal(DatatypeConverter.parseBase64Binary(cypherText64));
    return cipher.doFinal(Base64.getDecoder().decode(cypherText64));
  }

  public String getAlgorithm() { return this.algorithm; }

  public String getInstance() { return this.instance; }

  public String getKey64() { return this.key64; }
}
