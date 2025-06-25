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
public final class LicenseResult
{
    public enum Status
    {
        Valid, NoFeatureMapping, UnexpectedError
    }
    
    private final Status status;
    private final String sku;
    private final String license;

    protected LicenseResult(final String sku, final String license)
    {
        this.status = Status.Valid;
        this.sku = sku;
        this.license = license;
    }
    
    protected LicenseResult(final String sku, Status status)
    {
        this.sku = sku;
        this.status = status;
        this.license = null;
    }

    public Status getStatus()
    {
        return status;
    }

    public String getSku()
    {
        return sku;
    }

    public String getLicense()
    {
        return license;
    }
}