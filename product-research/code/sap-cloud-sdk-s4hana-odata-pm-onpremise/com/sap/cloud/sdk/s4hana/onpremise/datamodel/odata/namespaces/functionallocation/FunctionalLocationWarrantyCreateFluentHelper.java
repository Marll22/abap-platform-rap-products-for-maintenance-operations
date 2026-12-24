/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperCreate;

/**
 * Fluent helper to create a new
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.FunctionalLocationWarranty
 * FunctionalLocationWarranty} entity and save it to the S/4HANA system.
 * <p>
 * To perform execution, call the {@link #executeRequest executeRequest} method on the fluent helper object.
 *
 */
public class FunctionalLocationWarrantyCreateFluentHelper
    extends
    FluentHelperCreate<FunctionalLocationWarrantyCreateFluentHelper, FunctionalLocationWarranty>
{

    /**
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.FunctionalLocationWarranty
     * FunctionalLocationWarranty} entity object that will be created in the S/4HANA system.
     *
     */
    private final FunctionalLocationWarranty entity;

    /**
     * Creates a fluent helper object that will create a
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.FunctionalLocationWarranty
     * FunctionalLocationWarranty} entity on the OData endpoint. To perform execution, call the {@link #executeRequest
     * executeRequest} method on the fluent helper object.
     *
     * @param entityCollection
     *            Entity Collection to direct the create requests to.
     * @param servicePath
     *            The service path to direct the create requests to.
     * @param entity
     *            The FunctionalLocationWarranty to create.
     */
    public FunctionalLocationWarrantyCreateFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final FunctionalLocationWarranty entity,
        @Nonnull final String entityCollection )
    {
        super(servicePath, entityCollection);
        this.entity = entity;
    }

    @Override
    @Nonnull
    protected FunctionalLocationWarranty getEntity()
    {
        return entity;
    }

}
