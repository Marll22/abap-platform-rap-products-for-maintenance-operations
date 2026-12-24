/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceitem;

import java.util.Map;

import javax.annotation.Nonnull;

import com.google.common.collect.Maps;
import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperByKey;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceitem.selectable.MaintenancePlanCallObjectSelectable;

/**
 * Fluent helper to fetch a single
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceitem.MaintenancePlanCallObject
 * MaintenancePlanCallObject} entity using key fields. This fluent helper allows methods which modify the underlying
 * query to be called before executing the query itself.
 *
 */
public class MaintenancePlanCallObjectByKeyFluentHelper
    extends
    FluentHelperByKey<MaintenancePlanCallObjectByKeyFluentHelper, MaintenancePlanCallObject, MaintenancePlanCallObjectSelectable>
{

    private final Map<String, Object> key = Maps.newHashMap();

    /**
     * Creates a fluent helper object that will fetch a single
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceitem.MaintenancePlanCallObject
     * MaintenancePlanCallObject} entity with the provided key field values. To perform execution, call the
     * {@link #executeRequest executeRequest} method on the fluent helper object.
     *
     * @param entityCollection
     *            Entity Collection to be used to fetch a single {@code MaintenancePlanCallObject}
     * @param maintenancePlanCallNumber
     *            Maintenance Plan Call Number
     *            <p>
     *            Constraints: Not nullable
     *            </p>
     * @param maintenancePlan
     *            Maintenance Plan
     *            <p>
     *            Constraints: Not nullable, Maximum length: 12
     *            </p>
     * @param servicePath
     *            Service path to be used to fetch a single {@code MaintenancePlanCallObject}
     * @param maintenanceItem
     *            Maintenance item
     *            <p>
     *            Constraints: Not nullable, Maximum length: 16
     *            </p>
     */
    public MaintenancePlanCallObjectByKeyFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String entityCollection,
        final String maintenancePlan,
        final Integer maintenancePlanCallNumber,
        final String maintenanceItem )
    {
        super(servicePath, entityCollection);
        this.key.put("MaintenancePlan", maintenancePlan);
        this.key.put("MaintenancePlanCallNumber", maintenancePlanCallNumber);
        this.key.put("MaintenanceItem", maintenanceItem);
    }

    @Override
    @Nonnull
    protected Class<MaintenancePlanCallObject> getEntityClass()
    {
        return MaintenancePlanCallObject.class;
    }

    @Override
    @Nonnull
    protected Map<String, Object> getKey()
    {
        return key;
    }

}
