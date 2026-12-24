/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperUpdate;

/**
 * Fluent helper to update an existing
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.MaintenanceNotificationPartner
 * MaintenanceNotificationPartner} entity and save it to the S/4HANA system.
 * <p>
 * To perform execution, call the {@link #executeRequest executeRequest} method on the fluent helper object.
 *
 */
public class MaintenanceNotificationPartnerUpdateFluentHelper
    extends
    FluentHelperUpdate<MaintenanceNotificationPartnerUpdateFluentHelper, MaintenanceNotificationPartner>
{

    /**
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.MaintenanceNotificationPartner
     * MaintenanceNotificationPartner} entity object that will be updated in the S/4HANA system.
     *
     */
    private final MaintenanceNotificationPartner entity;

    /**
     * Creates a fluent helper object that will update a
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.MaintenanceNotificationPartner
     * MaintenanceNotificationPartner} entity on the OData endpoint. To perform execution, call the
     * {@link #executeRequest executeRequest} method on the fluent helper object.
     *
     * @param servicePath
     *            The service path to direct the update requests to.
     * @param entity
     *            The MaintenanceNotificationPartner to take the updated values from.
     */
    public MaintenanceNotificationPartnerUpdateFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final MaintenanceNotificationPartner entity,
        @Nonnull final String entityCollection )
    {
        super(servicePath, entityCollection);
        this.entity = entity;
    }

    @Override
    @Nonnull
    protected MaintenanceNotificationPartner getEntity()
    {
        return entity;
    }

}
