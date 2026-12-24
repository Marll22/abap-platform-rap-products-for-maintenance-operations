/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.selectable;

import com.sap.cloud.sdk.datamodel.odata.helper.EntitySelectable;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule;

/**
 * Interface to enable OData entity selectors for
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule
 * MaintOrderSettlmtDistrRule}. This interface is used by
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.field.MaintOrderSettlmtDistrRuleField
 * MaintOrderSettlmtDistrRuleField} and
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.link.MaintOrderSettlmtDistrRuleLink
 * MaintOrderSettlmtDistrRuleLink}.
 *
 * <p>
 * Available instances:
 * <ul>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#MAINTENANCE_ORDER
 * MAINTENANCE_ORDER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLMT_DISTR_RULE_SEQUENCE
 * SETTLMT_DISTR_RULE_SEQUENCE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#LEDGER
 * LEDGER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_DISTRIBUTION_RULE_GRP
 * SETTLEMENT_DISTRIBUTION_RULE_GRP}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#LEDGER_GROUP
 * LEDGER_GROUP}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#CONTROLLING_OBJECT
 * CONTROLLING_OBJECT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_TYPE
 * SETTLEMENT_TYPE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_TYPE_DESC
 * SETTLEMENT_TYPE_DESC}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#ACCOUNT_ASSIGNMENT_TYPE
 * ACCOUNT_ASSIGNMENT_TYPE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#ACCOUNT_ASSIGNMENT_TYPE_DESC
 * ACCOUNT_ASSIGNMENT_TYPE_DESC}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#DISTRIBUTION_SOURCE_ASSIGNMENT
 * DISTRIBUTION_SOURCE_ASSIGNMENT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_PERCENTAGE_RATE
 * SETTLEMENT_PERCENTAGE_RATE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_EQUIVALENCE_FACTOR
 * SETTLEMENT_EQUIVALENCE_FACTOR}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_AMOUNT
 * SETTLEMENT_AMOUNT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SETTLEMENT_AMOUNT_CURRENCY
 * SETTLEMENT_AMOUNT_CURRENCY}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#CONTROLLING_AREA
 * CONTROLLING_AREA}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#BUSINESS_AREA
 * BUSINESS_AREA}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#COMPANY_CODE
 * COMPANY_CODE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#GL_ACCOUNT
 * GL_ACCOUNT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#PROFIT_CENTER
 * PROFIT_CENTER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#COST_CENTER
 * COST_CENTER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#ORDER_ID
 * ORDER_ID}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#WBS_ELEMENT_INTERNAL_ID
 * WBS_ELEMENT_INTERNAL_ID}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#MASTER_FIXED_ASSET
 * MASTER_FIXED_ASSET}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#FIXED_ASSET
 * FIXED_ASSET}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#NETWORK_NUMBER_FOR_ACCT_ASSGMT
 * NETWORK_NUMBER_FOR_ACCT_ASSGMT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SALES_ORDER
 * SALES_ORDER}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#SALES_ORDER_ITEM
 * SALES_ORDER_ITEM}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#COST_OBJECT
 * COST_OBJECT}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#BUSINESS_PROCESS
 * BUSINESS_PROCESS}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#ALTV_SETTLMT_DISTR_RULE_SEQUENCE
 * ALTV_SETTLMT_DISTR_RULE_SEQUENCE}</li>
 * <li>{@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderSettlmtDistrRule#TO_MAINTENANCE_ORDER
 * TO_MAINTENANCE_ORDER}</li>
 * </ul>
 *
 */
public interface MaintOrderSettlmtDistrRuleSelectable extends EntitySelectable<MaintOrderSettlmtDistrRule>
{

}
