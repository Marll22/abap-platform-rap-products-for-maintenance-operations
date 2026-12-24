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
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.equipmenthierarchy.EquipmentStrucList;

import lombok.Getter;

/**
 * <p>
 *
 * This service allows you to read the hierarchy of an equipment along with a list of subequipment that is installed on
 * the superior equipment.
 *
 * The request contains all the information that is necessary to read an equipment hierarchy. If the input in the
 * request is not as expected, the system displays appropriate error or warning messages in the response. .
 * </p>
 * <p>
 * <a href=
 * 'https://help.sap.com/http.svc/ahp2/SAP_S4HANA_ON-PREMISE/2022.002/EN/b1/a1968a323c48f0ac0e6be19cb85ea2/frameset.htm'>Business
 * Documentation</a>
 * </p>
 * <p>
 * Reference: <a href=
 * 'https://api.sap.com/shell/discover/contentpackage/SAPS4HANACloud/api/OP_API_EQUIPMENTSTRUCLIST?section=OVERVIEW'>SAP
 * Business Accelerator Hub</a>
 * </p>
 * <h3>Details:</h3>
 * <table summary='Details'>
 * <tr>
 * <td align='right'>OData Service:</td>
 * <td>OP_API_EQUIPMENTSTRUCLIST</td>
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
 * <td>API_EQUIPMENT_STRUCLIST</td>
 * </tr>
 * <tr>
 * <td align='right'>Business Object:</td>
 * <td>Equipment</td>
 * </tr>
 * </table>
 *
 * @deprecated The service and all its related classes are deprecated. Please use the odata generator to generate the
 *             VDM.
 */
@Named( "com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services.DefaultEquipmentHierarchyService" )
@Deprecated
public class DefaultEquipmentHierarchyService implements ServiceWithNavigableEntities, EquipmentHierarchyService
{

    @Nonnull
    @Getter
    private final String servicePath;

    /**
     * Creates a service using {@link EquipmentHierarchyService#DEFAULT_SERVICE_PATH} to send the requests.
     *
     */
    public DefaultEquipmentHierarchyService()
    {
        servicePath = EquipmentHierarchyService.DEFAULT_SERVICE_PATH;
    }

    /**
     * Creates a service using the provided service path to send the requests.
     * <p>
     * Used by the fluent {@link #withServicePath(String)} method.
     *
     */
    private DefaultEquipmentHierarchyService( @Nonnull final String servicePath )
    {
        this.servicePath = servicePath;
    }

    @Override
    @Nonnull
    public DefaultEquipmentHierarchyService withServicePath( @Nonnull final String servicePath )
    {
        return new DefaultEquipmentHierarchyService(servicePath);
    }

    @Override
    @Nonnull
    public BatchRequestBuilder batch()
    {
        return new BatchRequestBuilder(servicePath);
    }

    @Override
    @Nonnull
    public GetAllRequestBuilder<EquipmentStrucList> getAllEquipmentStrucList()
    {
        return new GetAllRequestBuilder<EquipmentStrucList>(
            servicePath,
            EquipmentStrucList.class,
            "EquipmentStructureList");
    }

    @Override
    @Nonnull
    public CountRequestBuilder<EquipmentStrucList> countEquipmentStrucList()
    {
        return new CountRequestBuilder<EquipmentStrucList>(
            servicePath,
            EquipmentStrucList.class,
            "EquipmentStructureList");
    }

    @Override
    @Nonnull
    public
        GetByKeyRequestBuilder<EquipmentStrucList>
        getEquipmentStrucListByKey( final String equipment, final LocalDate validityEndDate )
    {
        final Map<String, Object> key = new HashMap<String, Object>();
        key.put("Equipment", equipment);
        key.put("ValidityEndDate", validityEndDate);
        return new GetByKeyRequestBuilder<EquipmentStrucList>(
            servicePath,
            EquipmentStrucList.class,
            key,
            "EquipmentStructureList");
    }

}
