/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan;

import java.util.Map;

import javax.annotation.Nonnull;

import com.google.common.collect.Maps;
import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperByKey;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.selectable.MaintPlanClfnClassSelectable;

/**
 * Fluent helper to fetch a single
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintPlanClfnClass
 * MaintPlanClfnClass} entity using key fields. This fluent helper allows methods which modify the underlying query to
 * be called before executing the query itself.
 *
 */
public class MaintPlanClfnClassByKeyFluentHelper
    extends
    FluentHelperByKey<MaintPlanClfnClassByKeyFluentHelper, MaintPlanClfnClass, MaintPlanClfnClassSelectable>
{

    private final Map<String, Object> key = Maps.newHashMap();

    /**
     * Creates a fluent helper object that will fetch a single
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintPlanClfnClass
     * MaintPlanClfnClass} entity with the provided key field values. To perform execution, call the
     * {@link #executeRequest executeRequest} method on the fluent helper object.
     *
     * @param entityCollection
     *            Entity Collection to be used to fetch a single {@code MaintPlanClfnClass}
     * @param maintenancePlan
     *            Maintenance Plan
     *            <p>
     *            Constraints: Not nullable, Maximum length: 12
     *            </p>
     * @param classInternalID
     *            Internal Class Number
     *            <p>
     *            Constraints: Not nullable, Maximum length: 10
     *            </p>
     * @param servicePath
     *            Service path to be used to fetch a single {@code MaintPlanClfnClass}
     * @param classType
     *            Class Type
     *            <p>
     *            Constraints: Not nullable, Maximum length: 3
     *            </p>
     */
    public MaintPlanClfnClassByKeyFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String entityCollection,
        final String maintenancePlan,
        final String classInternalID,
        final String classType )
    {
        super(servicePath, entityCollection);
        this.key.put("MaintenancePlan", maintenancePlan);
        this.key.put("ClassInternalID", classInternalID);
        this.key.put("ClassType", classType);
    }

    @Override
    @Nonnull
    protected Class<MaintPlanClfnClass> getEntityClass()
    {
        return MaintPlanClfnClass.class;
    }

    @Override
    @Nonnull
    protected Map<String, Object> getKey()
    {
        return key;
    }

}
