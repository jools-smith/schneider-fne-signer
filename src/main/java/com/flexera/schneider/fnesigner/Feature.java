/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;

/**
 *
 * @author juliansmith
 */
public final class Feature
{
    private final String name;
    private final String version;
    private final int count;
    
    protected Feature(final String name, final String version, final int count)
    {
        this.name = name;
        this.version = version;
        this.count = count;
    }

    protected String getName()
    {
        return name;
    }

    protected String getVersion()
    {
        return version;
    }

    protected int getCount()
    {
        return count;
    }

    @Override
    public String toString()
    {
        return "Feature{" + "name=" + name + ", version=" + version + ", count=" + count + '}';
    }
}