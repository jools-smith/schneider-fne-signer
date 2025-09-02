/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.flexera.schneider.fnesigner;


import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.xml.bind.DatatypeConverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.flexera.schneider.fnesigner.LicenseResult.Status;
import com.flexnet.lm.binary.FlexLicenseRecord;
import com.flexnet.lm.binary.PublisherIdentityRecord;
import com.flexnet.lm.signer.Signer;
import com.flexnet.lm.signer.SignerFactory;


/**
 * @author juliansmith
 */
public class LicenseFactory implements Serializable {
    private static final long serialVersionUID = 1L;


    private static final Logger LOG = LoggerFactory.getLogger(LicenseFactory.class);


    private final Map<String, Feature> templates = new HashMap<>();

    private final static String licenseTemplate = "INCREMENT %s %s %s %s %d HOSTID=ID_STRING=%s";

    private String vendor;

    private Nova nova;

    private boolean initialized = false;

    public static LicenseFactory create() {
        final var factory = new LicenseFactory();
        
        try {
            return factory.load().initialize();
        }
        catch (final Throwable ex) {
            LOG.error("Error caught initializing the licensing factory", ex);
            return factory;
        }
        finally {
            if (factory.isInitialized()) {
                LOG.error("Licensing factory initialized");
            }
            else{
                LOG.error("Unable to resolve licensing properties");
            }
        }
    }
    
    private LicenseFactory() {
        
    }
    
    private LicenseFactory load() throws Exception {
        nova = new Nova();
        
//        if (!nova.populateSeed()) {
//            throw new RuntimeException("Unable to retrieve secret seed - " + nova.getMessage());  
//        }
        
//        if (!nova.testLibrary()) {
//            throw new RuntimeException("License check failed - " + nova.getMessage());  
//        }

        // if we can't get the identity then it's all over
        if (!nova.populateIdentity()) {
            throw new RuntimeException("Unable to retrieve backoffice identity - " + nova.getMessage());
        }
        
        return this;
    }
    
    private LicenseFactory initialize() throws Exception {
        try (final InputStream in = getClass().getClassLoader().getResourceAsStream("LicseningProperties.xml")) {
            final Properties properties = new Properties();

            properties.loadFromXML(in);

            if (LOG.isDebugEnabled()) {
                LOG.debug("<properties>");
                properties.forEach((key, value) ->
                        LOG.debug("property key:'{}' value:'{}'", key.toString(), value.toString()));

                LOG.debug("</properties>");
            }

            // get the vendor
            String vendorName = properties.getProperty("nova.vendor");
            if (vendorName == null) {
                vendorName = "SCHNEIDR";
                LOG.warn("No vendor provided assuming '{}'", vendorName);
            }
            setVendor(vendorName);

            final Set<String> keys = new HashSet<>();

            /* let's get the valid keys for the skus */
            LOG.debug("<skus>");
            for (final Map.Entry<?, ?> entry : properties.entrySet()) {
                final String[] tokens = entry.getKey().toString().split("\\.");
                if (tokens.length == 3) {
                    if ("nova".equals(tokens[0]) && "sku".equals(tokens[1])) {
                        LOG.debug(entry.toString());
                        keys.add(entry.getKey().toString());
                    }
                }
            }
            LOG.debug("</skus>");

            /* now iterate over the valid keys */
            for (final String key : keys) {
                final String sku = properties.getProperty(key);
                if (null == sku || sku.isEmpty()) {
                    LOG.error("No SKU provided for key ='{}'", key);
                    continue;
                }

                final String feature = properties.getProperty(key + ".feature");
                if (feature == null) {
                    LOG.error("No feature definition for SKU='{}'", sku);
                    continue;
                }

                String version = properties.getProperty(key + ".version");
                if (version == null) {
                    version = "1.0";
                    LOG.warn("No version provided for SKU='{}' assuming version={}", sku, version);
                }

                String count = properties.getProperty(key + ".count");
                if (count == null) {
                    count = "1";
                    LOG.warn("No count provided for SKU='{}' assuming count={}", sku, count);
                }

                addSku(sku, feature, version, Integer.parseInt(count));
            }

            // looks like its good to go
            initialized = true;
            
            return this;
        }
    }
    
//    private LicenseFactory() {
////        this.licenseTemplate = "INCREMENT %s %s %s %s %d HOSTID=ID_STRING=%s";
//
//        try (final InputStream in = getClass().getClassLoader().getResourceAsStream("LicseningProperties.xml")) {
//            final Properties properties = new Properties();
//
//            properties.loadFromXML(in);
//
//            if (LOG.isDebugEnabled()) {
//                LOG.debug("<properties>");
//                properties.forEach((key, value) ->
//                        LOG.debug("property key:'{}' value:'{}'", key.toString(), value.toString()));
//
//                LOG.debug("</properties>");
//            }
//
//            // get the vendor
//            String vendorName = properties.getProperty("nova.vendor");
//            if (vendorName == null) {
//                vendorName = "SCHNEIDR";
//                LOG.warn("No vendor provided assuming '{}'", vendorName);
//            }
//            setVendor(vendorName);
//
//            // now load the JNI dll - this will except if there is a problem
//            nova = new Nova();
//            
//            if (!nova.testLibrary()) {
//                throw new RuntimeException("License check failed - " + nova.getMessage());	
//            }
//
//            // if we can't get the identity then it's all over
//            if (!nova.populateIdentity()) {
//                throw new RuntimeException("Unable to retrieve backoffice identity - " + nova.getMessage());
//            }
//
//            final Set<String> keys = new HashSet<>();
//
//            /* let's get the valid keys for the skus */
//            LOG.debug("<skus>");
//            for (final Map.Entry<?, ?> entry : properties.entrySet()) {
//                final String[] tokens = entry.getKey().toString().split("\\.");
//                if (tokens.length == 3) {
//                    if ("nova".equals(tokens[0]) && "sku".equals(tokens[1])) {
//                        LOG.debug(entry.toString());
//                        keys.add(entry.getKey().toString());
//                    }
//                }
//            }
//            LOG.debug("</skus>");
//
//            /* now iterate over the valid keys */
//            for (final String key : keys) {
//                final String sku = properties.getProperty(key);
//                if (null == sku || sku.isEmpty()) {
//                    LOG.error("No SKU provided for key ='{}'", key);
//                    continue;
//                }
//
//                final String feature = properties.getProperty(key + ".feature");
//                if (feature == null) {
//                    LOG.error("No feature definition for SKU='{}'", sku);
//                    continue;
//                }
//
//                String version = properties.getProperty(key + ".version");
//                if (version == null) {
//                    version = "1.0";
//                    LOG.warn("No version provided for SKU='{}' assuming version={}", sku, version);
//                }
//
//                String count = properties.getProperty(key + ".count");
//                if (count == null) {
//                    count = "1";
//                    LOG.warn("No count provided for SKU='{}' assuming count={}", sku, count);
//                }
//
//                addSku(sku, feature, version, Integer.parseInt(count));
//            }
//
//            // looks like its good to go
//            initialized = true;
//        }
//        catch (final Throwable ex) {
//            LOG.error("Error caught initializing the licensing factory", ex);
//        }
//        finally {
//            if (!this.initialized) {
//                LOG.error("Unable to resolve licensing properties");
//            }
//        }
//    }

    /**
     * @return TRUE if the factory initialized successfully
     */
    public boolean isInitialized() {
        return initialized;
    }

    /**
     * @param sku      - the digital module part number
     * @param name     - the FNE Feature Name mapped to the SKU
     * @param version  - the FNE Feature Version mapped to the SKU
     * @param quantity - the seat count associated with the SKU - normally this will be 1 but this is not mandated
     * @return true if the operation changes the list
     */
    public final boolean addSku(final String sku, final String name, final String version, final int quantity) {
        boolean skuPresent = this.templates.containsKey(sku);

        if (!skuPresent) {
            final Feature feature = new Feature(name, version, quantity);
            this.templates.put(sku, feature);

            LOG.info("Added mapping for SKU '{}' to {}", sku, feature);
        }
        else {
            LOG.warn("SKU '{}' is already mapped to {}", sku, this.templates.get(sku).toString());
        }

        return !skuPresent;
    }

    /**
     * @param sku
     * @param name
     * @param version
     * @return true if the operation changes the list
     */
    public boolean addSku(final String sku, final String name, final String version) {
        return addSku(sku, name, version, 1);
    }

    /**
     * @param sku
     * @return true if the operation changes the list
     */
    public boolean removeSku(final String sku) {
        boolean skuPresent = this.templates.containsKey(sku);

        if (skuPresent) {
            final Feature feature = this.templates.remove(sku);

            LOG.info("Removed mapping for SKU '{}' to {}", sku, feature.toString());
        }
        else {
            LOG.warn("No mapping found for SKU '{}'", sku);
        }

        return skuPresent;
    }

    /**
     * @return the vendor name
     */
    public final String getVendor() {
        return vendor;
    }

    /**
     * @param vendor
     */
    public final void setVendor(final String vendor) {
        this.vendor = vendor;
    }

    private byte[] signLicense(final PublisherIdentityRecord publisher, final Signer signer, final String licenseTemplate) throws Exception {
        if (LOG.isDebugEnabled()) {
            LOG.debug("Signing license '{}'", licenseTemplate);
        }
        final FlexLicenseRecord rec = new FlexLicenseRecord(signer, publisher.getPublisherName());

        rec.setLegacyVersionFormat(false);
        /**
         * significantly reduces the license file size
         */
        rec.setSignedFeatures(false);
        rec.parseLicense(licenseTemplate.getBytes());

        final StringBuilder bfr = new StringBuilder();
        int errCount = 0;
        for (final String item : rec.getParseErrors()) {
            LOG.error("FNE license parse error '{}'", item);
            errCount++;
        }

        for (final String item : rec.getParseWarnings()) {
            LOG.warn("FNE license parse warning '{}'", item);
        }

        if (errCount > 0) {
            throw new IllegalStateException(bfr.toString());
        }

        return rec.getBytes();
    }

    /**
     * This method will generate a list of base64 encoded binary licenses for the Trip Unit serial number and list of Digital Module SKUs supplied. The
     * licenses are generated from code supplied in the Flexera FNE toolkit and the operation takes place in memory. This is important because
     * the Nova FNE Back-office Identity (effectively the private key) is required for the operation and exposure of this is a potentially serious security
     * risk.
     * <br>
     * The operation first unpacks the identity to a byte array from the static base64 encoded string, For each SKU passed, the FNE Feature mapping is
     * established and the license text created. Standard - but undocumented - FNE functionality is than used to create/sign a binary license which is
     * converted to a base64 encoded string as a return parameter.
     * <br>
     *
     * @param hostid
     * @param skus
     * @return A list of license results containing the SKU and bas64 encoded binary license. If an error was detected during the license creation the
     * encoded license text will be NULL and the state set as appropriate.
     * @throws Exception if the back-office identity cannot be un[packed or the identity once unpacked is incorrect
     */
    public List<LicenseResult> generateLicenses(final String hostid, final List<String> skus) throws Exception {
        final PublisherIdentityRecord publisher = new PublisherIdentityRecord();

        publisher.parseAll(
                DatatypeConverter.parseBase64Binary(
                        nova.getIdentity()));

        //OK this should never happen!
        if (publisher.getIdentityType() != PublisherIdentityRecord.IdentityType.BackOffice) {
            LOG.error("Embedded identity is not for a backoffice");

            throw new IllegalStateException("Embedded identity is not for a backoffice");
        }

        final Signer signer = SignerFactory.getInstance(publisher, SignerFactory.SignatureType.BACK_OFFICE);

        final List<LicenseResult> results = new ArrayList<>();
        
        for (final String sku : skus) {
            if (this.templates.containsKey(sku)) {
                try {
                    final Feature feature = this.templates.get(sku);

                    final String template = String.format(
                            LicenseFactory.licenseTemplate,
                            feature.getName(),
                            this.vendor,
                            feature.getVersion(),
                            "permanent",
                            feature.getCount(),
                            hostid);

                    results.add(new LicenseResult(sku,
                            DatatypeConverter.printBase64Binary(
                                    signLicense(publisher, signer, template))));
                }
                catch (final Throwable ex) {
                    results.add(new LicenseResult(sku, Status.UnexpectedError));
                    LOG.error("Unexpected error", ex);
                }
            }
            else {
                results.add(new LicenseResult(sku, Status.NoFeatureMapping));
                LOG.warn("No feature mapping found for SKU '{}'", sku);
            }
        }

        return results;
    }
}

