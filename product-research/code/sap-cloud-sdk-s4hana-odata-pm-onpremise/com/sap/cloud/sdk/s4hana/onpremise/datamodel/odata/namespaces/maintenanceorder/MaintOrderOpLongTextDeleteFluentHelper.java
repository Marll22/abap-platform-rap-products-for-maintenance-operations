/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperDelete;

/**
 * Fluent helper to delete an existing
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderOpLongText
 * MaintOrderOpLongText} entity in the S/4HANA system.
 * <p>
 * To perform execution, call the {@link #executeRequest executeRequest} method on the fluent helper object.
 *
 */
public class MaintOrderOpLongTextDeleteFluentHelper
    extends
    FluentHelperDelete<MaintOrderOpLongTextDeleteFluentHelper, MaintOrderOpLongText>
{

    /**
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderOpLongText
     * MaintOrderOpLongText} entity object that will be deleted in the S/4HANA system.
     *
     */
    private final MaintOrderOpLongText entity;

    /**
     * Creates a fluent helper object that will delete a
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderOpLongText
     * MaintOrderOpLongText} entity on the OData endpoint. To perform execution, call the {@link #executeRequest
     * executeRequest} method on the fluent helper object.
     *
     * @param entityCollection
     *            The entity collection to direct the update requests to.
     * @param servicePath
     *            The service path to direct the update requests to.
     * @param entity
     *            The MaintOrderOpLongText to delete from the endpoint.
     */
    public MaintOrderOpLongTextDeleteFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final MaintOrderOpLongText entity,
        @Nonnull final String entityCollection )
    {
        super(servicePath, entityCollection);
        this.entity = entity;
    }

    @Override
    @Nonnull
    protected MaintOrderOpLongText getEntity()
    {
        return entity;
    }

}
