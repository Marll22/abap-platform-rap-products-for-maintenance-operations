/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.selectable;

import com.sap.cloud.sdk.datamodel.odata.helper.EntitySelectable;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText;

/**
 * Interface to enable OData entity selectors for
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText
 * MaintenancePlanText}. This interface is used by
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.field.MaintenancePlanTextField
 * MaintenancePlanTextField} and
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.link.MaintenancePlanTextLink
 * MaintenancePlanTextLink}.
 *
 * <p>
 * Available instances:
 * <ul>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText#MAINTENANCE_PLAN
 * MAINTENANCE_PLAN}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText#LANGUAGE
 * LANGUAGE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText#MAINTENANCE_PLAN_LONG_TEXT
 * MAINTENANCE_PLAN_LONG_TEXT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanText#TO_MAINTENANCE_PLAN
 * TO_MAINTENANCE_PLAN}</li>
 * </ul>
 *
 */
public interface MaintenancePlanTextSelectable extends EntitySelectable<MaintenancePlanText>
{

}
