/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.batch;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.batch.BatchFluentHelperBasic;

/**
 * Default implementation of the {@link MaintenanceOrderOperationConfirmationServiceBatch} interface exposed in the
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService
 * MaintenanceOrderOperationConfirmationService}, allowing you to create multiple changesets and finally execute the
 * batch request.
 *
 */
public class DefaultMaintenanceOrderOperationConfirmationServiceBatch
    extends
    BatchFluentHelperBasic<MaintenanceOrderOperationConfirmationServiceBatch, MaintenanceOrderOperationConfirmationServiceBatchChangeSet>
    implements
    MaintenanceOrderOperationConfirmationServiceBatch
{

    @Nonnull
    @SuppressWarnings( "deprecation" )
    private final com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService service;
    @Nonnull
    private final String servicePath;

    /**
     * Creates a new instance of this DefaultMaintenanceOrderOperationConfirmationServiceBatch.
     *
     * @param service
     *            The service to execute all operations in this changeset on.
     */
    @SuppressWarnings( "deprecation" )
    public DefaultMaintenanceOrderOperationConfirmationServiceBatch(
        @Nonnull final com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService service )
    {
        this(
            service,
            com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService.DEFAULT_SERVICE_PATH);
    }

    /**
     * Creates a new instance of this DefaultMaintenanceOrderOperationConfirmationServiceBatch.
     *
     * @param service
     *            The service to execute all operations in this changeset on.
     * @param servicePath
     *            The custom service path to operate on.
     */
    @SuppressWarnings( "deprecation" )
    public DefaultMaintenanceOrderOperationConfirmationServiceBatch(
        @Nonnull final com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService service,
        @Nonnull final String servicePath )
    {
        this.service = service;
        this.servicePath = servicePath;
    }

    @Nonnull
    @Override
    protected String getServicePathForBatchRequest()
    {
        return servicePath;
    }

    @Nonnull
    @Override
    protected DefaultMaintenanceOrderOperationConfirmationServiceBatch getThis()
    {
        return this;
    }

    @Nonnull
    @Override
    public MaintenanceOrderOperationConfirmationServiceBatchChangeSet beginChangeSet()
    {
        return new DefaultMaintenanceOrderOperationConfirmationServiceBatchChangeSet(this, service);
    }

}
