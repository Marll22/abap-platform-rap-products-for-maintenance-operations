/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services;

import java.time.LocalDate;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odatav4.core.BatchRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.CountRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetAllRequestBuilder;
import com.sap.cloud.sdk.datamodel.odatav4.core.GetByKeyRequestBuilder;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList;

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
@Deprecated
public interface FunctionalLocationHierarchyService
{

    /**
     * If no other path was provided via the {@link #withServicePath(String)} method, this is the default service path
     * used to access the endpoint.
     *
     */
    String DEFAULT_SERVICE_PATH = "/sap/opu/odata4/sap/api_funcnlloc_struclist/srvd_a2x/sap/funcnllocstruclist/0001";

    /**
     * Overrides the default service path and returns a new service instance with the specified service path. Also
     * adjusts the respective entity URLs.
     *
     * @param servicePath
     *            Service path that will override the default.
     * @return A new service instance with the specified service path.
     */
    @Nonnull
    FunctionalLocationHierarchyService withServicePath( @Nonnull final String servicePath );

    /**
     * Creates a batch request builder object.
     *
     * @return A request builder to handle batch operation on this service. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.BatchRequestBuilder#execute(HttpDestinationProperties)
     *         execute} method on the request builder object.
     */
    @Nonnull
    BatchRequestBuilder batch();

    /**
     * Fetch multiple
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     * FuncnlLocEquipStrucList} entities.
     *
     * @return A request builder to fetch multiple
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     *         FuncnlLocEquipStrucList} entities. This request builder allows methods which modify the underlying query
     *         to be called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.GetAllRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    GetAllRequestBuilder<FuncnlLocEquipStrucList> getAllFuncnlLocEquipStrucList();

    /**
     * Fetch the number of entries from the
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     * FuncnlLocEquipStrucList} entity collection matching the filter and search expressions.
     *
     * @return A request builder to fetch the count of
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     *         FuncnlLocEquipStrucList} entities. This request builder allows methods which modify the underlying query
     *         to be called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.CountRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    CountRequestBuilder<FuncnlLocEquipStrucList> countFuncnlLocEquipStrucList();

    /**
     * Fetch a single
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     * FuncnlLocEquipStrucList} entity using key fields.
     *
     * @param equipment
     *            Equipment Number
     *            <p>
     *            Constraints: Not nullable, Maximum length: 18
     *            </p>
     * @param validityEndDate
     *            Valid To Date
     *            <p>
     *            Constraints: Not nullable
     *            </p>
     * @return A request builder to fetch a single
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList
     *         FuncnlLocEquipStrucList} entity using key fields. This request builder allows methods which modify the
     *         underlying query to be called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.GetByKeyRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocEquipStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    GetByKeyRequestBuilder<FuncnlLocEquipStrucList>
        getFuncnlLocEquipStrucListByKey( final String equipment, final LocalDate validityEndDate );

    /**
     * Fetch multiple
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     * FuncnlLocStrucList} entities.
     *
     * @return A request builder to fetch multiple
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     *         FuncnlLocStrucList} entities. This request builder allows methods which modify the underlying query to be
     *         called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.GetAllRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    GetAllRequestBuilder<FuncnlLocStrucList> getAllFuncnlLocStrucList();

    /**
     * Fetch the number of entries from the
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     * FuncnlLocStrucList} entity collection matching the filter and search expressions.
     *
     * @return A request builder to fetch the count of
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     *         FuncnlLocStrucList} entities. This request builder allows methods which modify the underlying query to be
     *         called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.CountRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    CountRequestBuilder<FuncnlLocStrucList> countFuncnlLocStrucList();

    /**
     * Fetch a single
     * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     * FuncnlLocStrucList} entity using key fields.
     *
     * @param functionalLocation
     *            Functional location
     *            <p>
     *            Constraints: Not nullable, Maximum length: 30
     *            </p>
     * @return A request builder to fetch a single
     *         {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList
     *         FuncnlLocStrucList} entity using key fields. This request builder allows methods which modify the
     *         underlying query to be called before executing the query itself. To perform execution, call the
     *         {@link com.sap.cloud.sdk.datamodel.odatav4.core.GetByKeyRequestBuilder<com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy.FuncnlLocStrucList>#execute
     *         execute} method on the request builder object.
     */
    @Nonnull
    GetByKeyRequestBuilder<FuncnlLocStrucList> getFuncnlLocStrucListByKey( final String functionalLocation );

}
