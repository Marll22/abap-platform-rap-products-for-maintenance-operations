/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.batch;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.batch.FluentHelperBatchChangeSet;
import com.sap.cloud.sdk.datamodel.odata.helper.batch.FluentHelperBatchEndChangeSet;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.LongText;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.MaintOrderConfirmation;

/**
 * This interface enables you to combine multiple operations into one change set. For further information have a look
 * into the
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenanceOrderOperationConfirmationService
 * MaintenanceOrderOperationConfirmationService}.
 *
 */
public interface MaintenanceOrderOperationConfirmationServiceBatchChangeSet
    extends
    FluentHelperBatchChangeSet<MaintenanceOrderOperationConfirmationServiceBatchChangeSet>,
    FluentHelperBatchEndChangeSet<MaintenanceOrderOperationConfirmationServiceBatch>
{

    /**
     * Create a new
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.MaintOrderConfirmation
     * MaintOrderConfirmation} entity and save it to the S/4HANA system.
     *
     * @param maintOrderConfirmation
     *            {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.MaintOrderConfirmation
     *            MaintOrderConfirmation} entity object that will be created in the S/4HANA system.
     * @return This fluent helper to continue adding operations to the change set. To finalize the current change set
     *         call {@link #endChangeSet endChangeSet} on the returned fluent helper object.
     */
    @Nonnull
    MaintenanceOrderOperationConfirmationServiceBatchChangeSet
        createMaintOrderConfirmation( @Nonnull final MaintOrderConfirmation maintOrderConfirmation );

    /**
     * Create a new
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.LongText
     * LongText} entity and save it to the S/4HANA system.
     *
     * @param longText
     *            {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.LongText
     *            LongText} entity object that will be created in the S/4HANA system.
     * @return This fluent helper to continue adding operations to the change set. To finalize the current change set
     *         call {@link #endChangeSet endChangeSet} on the returned fluent helper object.
     */
    @Nonnull
    MaintenanceOrderOperationConfirmationServiceBatchChangeSet createLongText( @Nonnull final LongText longText );

}
