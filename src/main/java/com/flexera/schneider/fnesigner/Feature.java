/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

/**
 * @author juliansmith
 */
public final class Feature {
    private final String name;
    private final String version;
    private final int count;

    Feature(final String name, final String version, final int count) {
        this.name = name;
        this.version = version;
        this.count = count;
    }

    String getName() {
        return this.name;
    }

    String getVersion() {
        return this.version;
    }

    int getCount() {
        return this.count;
    }

    @Override
    public String toString() {
        return "Feature{" + "name=" + this.name + ", version=" + this.version + ", count=" + this.count + '}';
    }
}