/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

/**
 * @author juliansmith
 */
public record Feature(String name, String version, int count) {

    @Override
    public String toString() {
        return "Feature{" + "name=" + this.name + ", version=" + this.version + ", count=" + this.count + '}';
    }
}