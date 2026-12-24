/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder;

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
 * Fluent helper for the <b>DactvtMaintOrderOpPhaseControl</b> OData function import.
 *
 */
public class DactvtMaintOrderOpPhaseControlFluentHelper
    extends
    SingleValuedFluentHelperFunction<DactvtMaintOrderOpPhaseControlFluentHelper, DummyFunctionImportResult, DummyFunctionImportResult>
{

    private final Map<String, Object> values = Maps.newHashMap();

    /**
     * Creates a fluent helper object that will execute the <b>DactvtMaintOrderOpPhaseControl</b> OData function import
     * with the provided parameters. To perform execution, call the {@link #executeRequest executeRequest} method on the
     * fluent helper object.
     *
     * @param maintenanceOrder
     *            Order
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 12
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintenanceOrder</b>
     *            </p>
     * @param maintenanceOrderOperation
     *            Constraints: Not nullable, Maximum length: 4
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintenanceOrderOperation</b>
     *            </p>
     * @param maintenanceOrderSubOperation
     *            Suboperation
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 4
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintenanceOrderSubOperation</b>
     *            </p>
     * @param servicePath
     *            Service path to be used to call the functions against.
     * @param maintenancePhaseControl
     *            Phase Control
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 4
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintenancePhaseControl</b>
     *            </p>
     */
    public DactvtMaintOrderOpPhaseControlFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String maintenanceOrder,
        @Nonnull final String maintenanceOrderOperation,
        @Nonnull final String maintenanceOrderSubOperation,
        @Nonnull final String maintenancePhaseControl )
    {
        super(servicePath);
        values.put("MaintenanceOrder", maintenanceOrder);
        values.put("MaintenanceOrderOperation", maintenanceOrderOperation);
        values.put("MaintenanceOrderSubOperation", maintenanceOrderSubOperation);
        values.put("MaintenancePhaseControl", maintenancePhaseControl);
    }

    @Override
    @Nonnull
    protected Class<DummyFunctionImportResult> getEntityClass()
    {
        return DummyFunctionImportResult.class;
    }

    @Override
    @Nonnull
    protected String getFunctionName()
    {
        return "DactvtMaintOrderOpPhaseControl";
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
    public DummyFunctionImportResult executeRequest( @Nonnull final HttpDestinationProperties destination )
    {
        return super.executeSingle(destination);
    }

}
