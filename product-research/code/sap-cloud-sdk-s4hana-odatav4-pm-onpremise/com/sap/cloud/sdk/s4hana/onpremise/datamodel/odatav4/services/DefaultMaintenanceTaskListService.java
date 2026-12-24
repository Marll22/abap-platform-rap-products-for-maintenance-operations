/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.inject.Named;

import com.sap.cloud.sdk.datamodel.odatav4.core.BatchRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.CountRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.CreateRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetAllRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetByKeyRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.ServiceWithNavigableEntities;
import com.sap.cloud.sdk.datamodel.odatav4.core.UpdateRequestBuilder;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskList;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListLongText;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListOpLongText;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListOpMat;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListOpReltnshp;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListOperation;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListStrtgyPckg;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.maintenancetasklist.MaintenanceTaskListSubOp;

import lombok.Getter;

/**
 * <p>
 *
 * This service contains maintenance task list header details, operation, sub operation, operation material, operation
 * relationship and package. The API uses a JSON payload to maintain the maintenance task list. The long text of the
 * maintenance task list is included within the payload as a nested object. The request payload contains all the
 * information required to create or update a maintenance task list with appropriate checks for restricted values and
 * authorizations. If the input in the request is not as expected when you create or update maintenance task list, the
 * system displays appropriate error or warning messages in the response.
 *
 *
 *
 * .
 * </p>
 * <p>
 * <a href=
 * 'https://help.sap.com/http.svc/ahp2/SAP_S4HANA_ON-PREMISE/2022.002/EN/21/d658b2c6e7444f87d0cef5cdd40b7f/frameset.htm'>Business
 * Documentation</a>
 * </p>
 * <p>
 * Reference: <a href=
 * 'https://api.sap.com/shell/discover/contentpackage/SAPS4HANACloud/api/OP_API_MAINTENANCETASKLIST_0001?section=OVERVIEW'>SAP
 * Business Accelerator Hub</a>
 * </p>
 * <h3>Details:</h3>
 * <table summary='Details'>
 * <tr>
 * <td align='right'>OData Service:</td>
 * <td>OP_API_MAINTENANCETASKLIST_0001</td>
 * </tr>
 * <tr>
 * <td align='right'>API Version:</td>
 * <td>1.0.0</td>
 * </tr>
 * <tr>
 * <td align='right'>Minimum ERP Version:</td>
 * <td>2022</td>
 * </tr>
 * <tr>
 * <td align='right'>Service Group Name:</td>
 * <td>API_MAINTENANCETASKLIST</td>
 * </tr>
 * <tr>
 * <td align='right'>Business Object:</td>
 * <td>Maintenance Task List</td>
 * </tr>
 * </table>
 *
 * @deprecated The service and all its related classes are deprecated. Please use the odata generator to generate the
 *             VDM.
 */
@Named( "com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services.DefaultMaintenanceTaskListService" )
@Deprecated
public class DefaultMaintenanceTaskListService implements ServiceWithNavigableEntities, MaintenanceTaskListService
{

    @Nonnull
    @Getter
    private final String servicePath;

    /**
     * Creates a service using {@link MaintenanceTaskListService#DEFAULT_SERVICE_PATH} to send the requests.
     *
     */
    public DefaultMaintenanceTaskListService()
    {
        servicePath = MaintenanceTaskListService.DEFAULT_SERVICE_PATH;
    }

    /**
     * Creates a service using the provided service path to send the requests.
     * <p>
     * Used by the fluent {@link #withServicePath(String)} method.
     *
     */
    private DefaultMaintenanceTaskListService( @Nonnull final String servicePath )
    {
        this.servicePath = servicePath;
    }

    @Override
    @Nonnull
    public DefaultMaintenanceTaskListService withServicePath( @Nonnull final String servicePath )
    {
        return new DefaultMaintenanceTaskListService(servicePath);
    }

    @Override
    @Nonnull
    public BatchRequestBuilder batch()
    {
        return new BatchRequestBuilder(servicePath);
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskList> getAllMaintenanceTaskList()
    {
        return new GetAllRequestBuilder<MaintenanceTaskList>(
            servicePath,
            MaintenanceTaskList.class,
            "MaintenanceTaskList");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskList> countMaintenanceTaskList()
    {
        return new CountRequestBuilder<MaintenanceTaskList>(
            servicePath,
            MaintenanceTaskList.class,
            "MaintenanceTaskList");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskList> getMaintenanceTaskListByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListVersionCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListVersionCounter", taskListVersionCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskList>(
            servicePath,
            MaintenanceTaskList.class,
            key,
            "MaintenanceTaskList");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskList> createMaintenanceTaskList(
        @Nonnull final MaintenanceTaskList maintenanceTaskList )
    {
        return new CreateRequestBuilder<MaintenanceTaskList>(servicePath, maintenanceTaskList, "MaintenanceTaskList");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskList> updateMaintenanceTaskList(
        @Nonnull final MaintenanceTaskList maintenanceTaskList )
    {
        return new UpdateRequestBuilder<MaintenanceTaskList>(servicePath, maintenanceTaskList, "MaintenanceTaskList");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListLongText> getAllMaintenanceTaskListLongText()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListLongText>(
            servicePath,
            MaintenanceTaskListLongText.class,
            "MaintenanceTaskListLongText");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListLongText> countMaintenanceTaskListLongText()
    {
        return new CountRequestBuilder<MaintenanceTaskListLongText>(
            servicePath,
            MaintenanceTaskListLongText.class,
            "MaintenanceTaskListLongText");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListLongText> getMaintenanceTaskListLongTextByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListVersionCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListVersionCounter", taskListVersionCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListLongText>(
            servicePath,
            MaintenanceTaskListLongText.class,
            key,
            "MaintenanceTaskListLongText");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListLongText> createMaintenanceTaskListLongText(
        @Nonnull final MaintenanceTaskListLongText maintenanceTaskListLongText )
    {
        return new CreateRequestBuilder<MaintenanceTaskListLongText>(
            servicePath,
            maintenanceTaskListLongText,
            "MaintenanceTaskListLongText");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListLongText> updateMaintenanceTaskListLongText(
        @Nonnull final MaintenanceTaskListLongText maintenanceTaskListLongText )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListLongText>(
            servicePath,
            maintenanceTaskListLongText,
            "MaintenanceTaskListLongText");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListOperation> getAllMaintenanceTaskListOperation()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListOperation>(
            servicePath,
            MaintenanceTaskListOperation.class,
            "MaintenanceTaskListOperation");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListOperation> countMaintenanceTaskListOperation()
    {
        return new CountRequestBuilder<MaintenanceTaskListOperation>(
            servicePath,
            MaintenanceTaskListOperation.class,
            "MaintenanceTaskListOperation");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListOperation> getMaintenanceTaskListOperationByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String taskListOpBOMItmIntVersCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("TaskListOpBOMItmIntVersCounter", taskListOpBOMItmIntVersCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListOperation>(
            servicePath,
            MaintenanceTaskListOperation.class,
            key,
            "MaintenanceTaskListOperation");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListOperation> createMaintenanceTaskListOperation(
        @Nonnull final MaintenanceTaskListOperation maintenanceTaskListOperation )
    {
        return new CreateRequestBuilder<MaintenanceTaskListOperation>(
            servicePath,
            maintenanceTaskListOperation,
            "MaintenanceTaskListOperation");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListOperation> updateMaintenanceTaskListOperation(
        @Nonnull final MaintenanceTaskListOperation maintenanceTaskListOperation )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListOperation>(
            servicePath,
            maintenanceTaskListOperation,
            "MaintenanceTaskListOperation");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListOpLongText> getAllMaintenanceTaskListOpLongText()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListOpLongText>(
            servicePath,
            MaintenanceTaskListOpLongText.class,
            "MaintenanceTaskListOpLongText");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListOpLongText> countMaintenanceTaskListOpLongText()
    {
        return new CountRequestBuilder<MaintenanceTaskListOpLongText>(
            servicePath,
            MaintenanceTaskListOpLongText.class,
            "MaintenanceTaskListOpLongText");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListOpLongText> getMaintenanceTaskListOpLongTextByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String taskListOpBOMItmIntVersCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("TaskListOpBOMItmIntVersCounter", taskListOpBOMItmIntVersCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListOpLongText>(
            servicePath,
            MaintenanceTaskListOpLongText.class,
            key,
            "MaintenanceTaskListOpLongText");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListOpLongText> createMaintenanceTaskListOpLongText(
        @Nonnull final MaintenanceTaskListOpLongText maintenanceTaskListOpLongText )
    {
        return new CreateRequestBuilder<MaintenanceTaskListOpLongText>(
            servicePath,
            maintenanceTaskListOpLongText,
            "MaintenanceTaskListOpLongText");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListOpLongText> updateMaintenanceTaskListOpLongText(
        @Nonnull final MaintenanceTaskListOpLongText maintenanceTaskListOpLongText )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListOpLongText>(
            servicePath,
            maintenanceTaskListOpLongText,
            "MaintenanceTaskListOpLongText");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListOpMat> getAllMaintenanceTaskListOpMat()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListOpMat>(
            servicePath,
            MaintenanceTaskListOpMat.class,
            "MaintenanceTaskListOpMat");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListOpMat> countMaintenanceTaskListOpMat()
    {
        return new CountRequestBuilder<MaintenanceTaskListOpMat>(
            servicePath,
            MaintenanceTaskListOpMat.class,
            "MaintenanceTaskListOpMat");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListOpMat> getMaintenanceTaskListOpMatByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String taskListOpBOMItmInternalID,
        final String taskListOpBOMItmIntVersCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("TaskListOpBOMItmInternalID", taskListOpBOMItmInternalID);
        key.put("TaskListOpBOMItmIntVersCounter", taskListOpBOMItmIntVersCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListOpMat>(
            servicePath,
            MaintenanceTaskListOpMat.class,
            key,
            "MaintenanceTaskListOpMat");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListOpMat> createMaintenanceTaskListOpMat(
        @Nonnull final MaintenanceTaskListOpMat maintenanceTaskListOpMat )
    {
        return new CreateRequestBuilder<MaintenanceTaskListOpMat>(
            servicePath,
            maintenanceTaskListOpMat,
            "MaintenanceTaskListOpMat");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListOpMat> updateMaintenanceTaskListOpMat(
        @Nonnull final MaintenanceTaskListOpMat maintenanceTaskListOpMat )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListOpMat>(
            servicePath,
            maintenanceTaskListOpMat,
            "MaintenanceTaskListOpMat");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListOpReltnshp> getAllMaintenanceTaskListOpReltnshp()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListOpReltnshp>(
            servicePath,
            MaintenanceTaskListOpReltnshp.class,
            "MaintenanceTaskListOpReltnshp");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListOpReltnshp> countMaintenanceTaskListOpReltnshp()
    {
        return new CountRequestBuilder<MaintenanceTaskListOpReltnshp>(
            servicePath,
            MaintenanceTaskListOpReltnshp.class,
            "MaintenanceTaskListOpReltnshp");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListOpReltnshp> getMaintenanceTaskListOpReltnshpByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String taskListOpBOMItmIntVersCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("TaskListOpBOMItmIntVersCounter", taskListOpBOMItmIntVersCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListOpReltnshp>(
            servicePath,
            MaintenanceTaskListOpReltnshp.class,
            key,
            "MaintenanceTaskListOpReltnshp");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListOpReltnshp> createMaintenanceTaskListOpReltnshp(
        @Nonnull final MaintenanceTaskListOpReltnshp maintenanceTaskListOpReltnshp )
    {
        return new CreateRequestBuilder<MaintenanceTaskListOpReltnshp>(
            servicePath,
            maintenanceTaskListOpReltnshp,
            "MaintenanceTaskListOpReltnshp");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListOpReltnshp> updateMaintenanceTaskListOpReltnshp(
        @Nonnull final MaintenanceTaskListOpReltnshp maintenanceTaskListOpReltnshp )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListOpReltnshp>(
            servicePath,
            maintenanceTaskListOpReltnshp,
            "MaintenanceTaskListOpReltnshp");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListStrtgyPckg> getAllMaintenanceTaskListStrtgyPckg()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListStrtgyPckg>(
            servicePath,
            MaintenanceTaskListStrtgyPckg.class,
            "MaintenanceTaskListStrtgyPckg");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListStrtgyPckg> countMaintenanceTaskListStrtgyPckg()
    {
        return new CountRequestBuilder<MaintenanceTaskListStrtgyPckg>(
            servicePath,
            MaintenanceTaskListStrtgyPckg.class,
            "MaintenanceTaskListStrtgyPckg");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListStrtgyPckg> getMaintenanceTaskListStrtgyPckgByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String maintenancePackage,
        final String maintPckgTskListOpAllocIntNmbr )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("MaintenancePackage", maintenancePackage);
        key.put("MaintPckgTskListOpAllocIntNmbr", maintPckgTskListOpAllocIntNmbr);
        return new GetByKeyRequestBuilder<MaintenanceTaskListStrtgyPckg>(
            servicePath,
            MaintenanceTaskListStrtgyPckg.class,
            key,
            "MaintenanceTaskListStrtgyPckg");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListStrtgyPckg> createMaintenanceTaskListStrtgyPckg(
        @Nonnull final MaintenanceTaskListStrtgyPckg maintenanceTaskListStrtgyPckg )
    {
        return new CreateRequestBuilder<MaintenanceTaskListStrtgyPckg>(
            servicePath,
            maintenanceTaskListStrtgyPckg,
            "MaintenanceTaskListStrtgyPckg");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListStrtgyPckg> updateMaintenanceTaskListStrtgyPckg(
        @Nonnull final MaintenanceTaskListStrtgyPckg maintenanceTaskListStrtgyPckg )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListStrtgyPckg>(
            servicePath,
            maintenanceTaskListStrtgyPckg,
            "MaintenanceTaskListStrtgyPckg");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<MaintenanceTaskListSubOp> getAllMaintenanceTaskListSubOp()
    {
        return new GetAllRequestBuilder<MaintenanceTaskListSubOp>(
            servicePath,
            MaintenanceTaskListSubOp.class,
            "MaintenanceTaskListSubOp");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<MaintenanceTaskListSubOp> countMaintenanceTaskListSubOp()
    {
        return new CountRequestBuilder<MaintenanceTaskListSubOp>(
            servicePath,
            MaintenanceTaskListSubOp.class,
            "MaintenanceTaskListSubOp");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<MaintenanceTaskListSubOp> getMaintenanceTaskListSubOpByKey(
        final String taskListType,
        final String taskListGroup,
        final String taskListGroupCounter,
        final String taskListSequence,
        final String taskListOperationInternalId,
        final String taskListOpBOMItmIntVersCounter )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("TaskListType", taskListType);
        key.put("TaskListGroup", taskListGroup);
        key.put("TaskListGroupCounter", taskListGroupCounter);
        key.put("TaskListSequence", taskListSequence);
        key.put("TaskListOperationInternalId", taskListOperationInternalId);
        key.put("TaskListOpBOMItmIntVersCounter", taskListOpBOMItmIntVersCounter);
        return new GetByKeyRequestBuilder<MaintenanceTaskListSubOp>(
            servicePath,
            MaintenanceTaskListSubOp.class,
            key,
            "MaintenanceTaskListSubOp");
    }

    @Override
    @Nonnull
    public CreateRequestBuilder<MaintenanceTaskListSubOp> createMaintenanceTaskListSubOp(
        @Nonnull final MaintenanceTaskListSubOp maintenanceTaskListSubOp )
    {
        return new CreateRequestBuilder<MaintenanceTaskListSubOp>(
            servicePath,
            maintenanceTaskListSubOp,
            "MaintenanceTaskListSubOp");
    }

    @Override
    @Nonnull
    public UpdateRequestBuilder<MaintenanceTaskListSubOp> updateMaintenanceTaskListSubOp(
        @Nonnull final MaintenanceTaskListSubOp maintenanceTaskListSubOp )
    {
        return new UpdateRequestBuilder<MaintenanceTaskListSubOp>(
            servicePath,
            maintenanceTaskListSubOp,
            "MaintenanceTaskListSubOp");
    }

}
