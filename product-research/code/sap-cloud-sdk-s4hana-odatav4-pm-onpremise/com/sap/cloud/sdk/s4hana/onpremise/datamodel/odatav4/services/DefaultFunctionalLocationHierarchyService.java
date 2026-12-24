/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.inject.Named;

import com.sap.cloud.sdk.datamodel.odatav4.core.BatchRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.CountRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetAllRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetByKeyRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.ServiceWithNavigableEntities;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList;

import lombok.Getter;

/**
 * <p>
 *
 * This service allows you to read the hierarchy of a functional location along with the equipment installed on the
 * functional location.
 *
 * The request contains all the information that is necessary to read a functional location hierarchy. If the input in
 * the request is not as expected, the system displays appropriate error or warning messages in the response. .
 * </p>
 * <p>
 * <a href=
 * 'https://help.sap.com/http.svc/ahp2/SAP_S4HANA_ON-PREMISE/2022.002/EN/bf/a6e74bc346463b805eae48d39bb613/frameset.htm'>Business
 * Documentation</a>
 * </p>
 * <p>
 * Reference: <a href=
 * 'https://api.sap.com/shell/discover/contentpackage/SAPS4HANACloud/api/OP_API_FUNCNLLOCSTRUCLIST?section=OVERVIEW'>SAP
 * Business Accelerator Hub</a>
 * </p>
 * <h3>Details:</h3>
 * <table summary='Details'>
 * <tr>
 * <td align='right'>OData Service:</td>
 * <td>OP_API_FUNCNLLOCSTRUCLIST</td>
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
 * <td>API_FUNCNLLOC_STRUCLIST</td>
 * </tr>
 * <tr>
 * <td align='right'>Business Object:</td>
 * <td>Functional Location</td>
 * </tr>
 * </table>
 *
 * @deprecated The service and all its related classes are deprecated. Please use the odata generator to generate the
 *             VDM.
 */
@Named( "com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services.DefaultFunctionalLocationHierarchyService" )
@Deprecated
public class DefaultFunctionalLocationHierarchyService
    implements
    ServiceWithNavigableEntities,
    FunctionalLocationHierarchyService
{

    @Nonnull
    @Getter
    private final String servicePath;

    /**
     * Creates a service using {@link FunctionalLocationHierarchyService#DEFAULT_SERVICE_PATH} to send the requests.
     *
     */
    public DefaultFunctionalLocationHierarchyService()
    {
        servicePath = FunctionalLocationHierarchyService.DEFAULT_SERVICE_PATH;
    }

    /**
     * Creates a service using the provided service path to send the requests.
     * <p>
     * Used by the fluent {@link #withServicePath(String)} method.
     *
     */
    private DefaultFunctionalLocationHierarchyService( @Nonnull final String servicePath )
    {
        this.servicePath = servicePath;
    }

    @Override
    @Nonnull
    public DefaultFunctionalLocationHierarchyService withServicePath( @Nonnull final String servicePath )
    {
        return new DefaultFunctionalLocationHierarchyService(servicePath);
    }

    @Override
    @Nonnull
    public BatchRequestBuilder batch()
    {
        return new BatchRequestBuilder(servicePath);
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<FuncnlLocEquipStrucList> getAllFuncnlLocEquipStrucList()
    {
        return new GetAllRequestBuilder<FuncnlLocEquipStrucList>(
            servicePath,
            FuncnlLocEquipStrucList.class,
            "FuncnlLocEquipStrucList");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<FuncnlLocEquipStrucList> countFuncnlLocEquipStrucList()
    {
        return new CountRequestBuilder<FuncnlLocEquipStrucList>(
            servicePath,
            FuncnlLocEquipStrucList.class,
            "FuncnlLocEquipStrucList");
    }

    @Override
    @Nonnull
    public
        GetByKeyRequestBuilder<FuncnlLocEquipStrucList>
        getFuncnlLocEquipStrucListByKey( final String equipment, final LocalDate validityEndDate )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("Equipment", equipment);
        key.put("ValidityEndDate", validityEndDate);
        return new GetByKeyRequestBuilder<FuncnlLocEquipStrucList>(
            servicePath,
            FuncnlLocEquipStrucList.class,
            key,
            "FuncnlLocEquipStrucList");
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<FuncnlLocStrucList> getAllFuncnlLocStrucList()
    {
        return new GetAllRequestBuilder<FuncnlLocStrucList>(
            servicePath,
            FuncnlLocStrucList.class,
            "FunctionalLocationStrucList");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<FuncnlLocStrucList> countFuncnlLocStrucList()
    {
        return new CountRequestBuilder<FuncnlLocStrucList>(
            servicePath,
            FuncnlLocStrucList.class,
            "FunctionalLocationStrucList");
    }

    @Override
    @Nonnull
    public GetByKeyRequestBuilder<FuncnlLocStrucList> getFuncnlLocStrucListByKey( final String functionalLocation )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("FunctionalLocation", functionalLocation);
        return new GetByKeyRequestBuilder<FuncnlLocStrucList>(
            servicePath,
            FuncnlLocStrucList.class,
            key,
            "FunctionalLocationStrucList");
    }

}
