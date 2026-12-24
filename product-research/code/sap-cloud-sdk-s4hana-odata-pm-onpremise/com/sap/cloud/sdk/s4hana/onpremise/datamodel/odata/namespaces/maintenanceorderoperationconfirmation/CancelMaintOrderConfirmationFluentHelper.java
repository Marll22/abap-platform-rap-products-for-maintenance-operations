/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation;

import java.net.URI;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestinationProperties;
import com.sap.cloud.sdk.datamodel.odata.helper.SingleValuedFluentHelperFunction;

/**
 * Fluent helper for the <b>CancelMaintOrderConfirmation</b> OData function import.
 *
 */
public class CancelMaintOrderConfirmationFluentHelper
    extends
    SingleValuedFluentHelperFunction<CancelMaintOrderConfirmationFluentHelper, MaintOrderConfirmation, MaintOrderConfirmation>
{

    private final Map<String, Object> values = Maps.newHashMap();

    /**
     * Creates a fluent helper object that will execute the <b>CancelMaintOrderConfirmation</b> OData function import
     * with the provided parameters. To perform execution, call the {@link #executeRequest executeRequest} method on the
     * fluent helper object.
     *
     * @param servicePath
     *            Service path to be used to call the functions against.
     * @param maintOrderConf
     *            Confirmation
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 10
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintOrderConf</b>
     *            </p>
     * @param maintOrderConfCntrValue
     *            Counter
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 8
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintOrderConfCntrValue</b>
     *            </p>
     */
    public CancelMaintOrderConfirmationFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String maintOrderConf,
        @Nonnull final String maintOrderConfCntrValue )
    {
        super(servicePath);
        values.put("MaintOrderConf", maintOrderConf);
        values.put("MaintOrderConfCntrValue", maintOrderConfCntrValue);
    }

    @Override
    @Nonnull
    protected Class<MaintOrderConfirmation> getEntityClass()
    {
        return MaintOrderConfirmation.class;
    }

    @Override
    @Nonnull
    protected String getFunctionName()
    {
        return "CancelMaintOrderConfirmation";
    }

    @Override
    @Nullable
    protected JsonElement refineJsonResponse( @Nullable JsonElement jsonElement )
    {
        if( (jsonElement instanceof JsonObject) && ((JsonObject) jsonElement).has(getFunctionName()) ) {
            jsonElement = ((JsonObject) jsonElement).get(getFunctionName());
        }
        return super.refineJsonResponse(jsonElement);
    }

    @Override
    @Nonnull
    protected Map<String, Object> getParameters()
    {
        return values;
    }

    @Override
    @Nonnull
    protected HttpUriRequest createRequest( @Nonnull final URI uri )
    {
        return new HttpPost(uri);
    }

    /**
     * Execute this function import.
     *
     */
    @Override
    @Nullable
    public MaintOrderConfirmation executeRequest( @Nonnull final HttpDestinationProperties destination )
    {
        return super.executeSingle(destination);
    }

}
