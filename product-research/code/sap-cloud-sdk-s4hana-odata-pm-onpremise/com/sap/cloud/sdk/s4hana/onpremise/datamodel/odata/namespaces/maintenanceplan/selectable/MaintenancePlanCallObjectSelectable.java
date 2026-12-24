/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.selectable;

import com.sap.cloud.sdk.datamodel.odata.helper.EntitySelectable;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject;

/**
 * Interface to enable OData entity selectors for
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject
 * MaintenancePlanCallObject}. This interface is used by
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.field.MaintenancePlanCallObjectField
 * MaintenancePlanCallObjectField} and
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.link.MaintenancePlanCallObjectLink
 * MaintenancePlanCallObjectLink}.
 *
 * <p>
 * Available instances:
 * <ul>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINTENANCE_PLAN
 * MAINTENANCE_PLAN}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINTENANCE_PLAN_CALL_NUMBER
 * MAINTENANCE_PLAN_CALL_NUMBER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINTENANCE_ITEM
 * MAINTENANCE_ITEM}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINTENANCE_ORDER
 * MAINTENANCE_ORDER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINTENANCE_NOTIFICATION
 * MAINTENANCE_NOTIFICATION}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#SERVICE_ORDER
 * SERVICE_ORDER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#MAINT_CALL_HORIZON_IS_NOT_REACHED
 * MAINT_CALL_HORIZON_IS_NOT_REACHED}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#SCHEDULING_STATUS
 * SCHEDULING_STATUS}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#PLANNED_START_DATE
 * PLANNED_START_DATE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.MaintenancePlanCallObject#RELEASED_BY_USER_NAME
 * RELEASED_BY_USER_NAME}</li>
 * </ul>
 *
 */
public interface MaintenancePlanCallObjectSelectable extends EntitySelectable<MaintenancePlanCallObject>
{

}
