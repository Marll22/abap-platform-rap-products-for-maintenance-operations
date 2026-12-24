/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan;

import java.net.URI;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestinationProperties;
import com.sap.cloud.sdk.datamodel.odata.helper.SingleValuedFluentHelperFunction;

/**
 * Fluent helper for the <b>RestartMaintPlnSchedule</b> OData function import.
 *
 */
public class RestartMaintPlnScheduleFluentHelper
    extends
    SingleValuedFluentHelperFunction<RestartMaintPlnScheduleFluentHelper, MaintenancePlan, MaintenancePlan>
{

    private final Map<String, Object> values = Maps.newHashMap();

    /**
     * Creates a fluent helper object that will execute the <b>RestartMaintPlnSchedule</b> OData function import with
     * the provided parameters. To perform execution, call the {@link #executeRequest executeRequest} method on the
     * fluent helper object.
     *
     * @param maintPlanSchedFutrCallsAreKept
     *            Boolean Variable (X = True, - = False, Space = Unknown)
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Nullable
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintPlanSchedFutrCallsAreKept</b>
     *            </p>
     * @param maintenancePlan
     *            Maintenance Plan
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Not nullable, Maximum length: 12
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintenancePlan</b>
     *            </p>
     * @param schedulingStartDate
     *            Start of cycle
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Nullable, Precision: 0
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>SchedulingStartDate</b>
     *            </p>
     * @param servicePath
     *            Service path to be used to call the functions against.
     * @param schedulingStartTime
     *            Start Time
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Nullable, Precision: 0
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>SchedulingStartTime</b>
     *            </p>
     * @param maintPlanStartCntrReadingValue
     *            StartCounterReading
     *            <p>
     *            </p>
     *            <p>
     *            Constraints: Nullable, Maximum length: 22
     *            </p>
     *            <p>
     *            Original parameter name from the Odata EDM: <b>MaintPlanStartCntrReadingValue</b>
     *            </p>
     */
    public RestartMaintPlnScheduleFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String maintenancePlan,
        @Nullable final LocalDateTime schedulingStartDate,
        @Nullable final LocalTime schedulingStartTime,
        @Nullable final String maintPlanStartCntrReadingValue,
        @Nullable final Boolean maintPlanSchedFutrCallsAreKept )
    {
        super(servicePath);
        values.put("MaintenancePlan", maintenancePlan);
        if( schedulingStartDate != null ) {
            values.put("SchedulingStartDate", schedulingStartDate);
        }
        if( schedulingStartTime != null ) {
            values.put("SchedulingStartTime", schedulingStartTime);
        }
        if( maintPlanStartCntrReadingValue != null ) {
            values.put("MaintPlanStartCntrReadingValue", maintPlanStartCntrReadingValue);
        }
        if( maintPlanSchedFutrCallsAreKept != null ) {
            values.put("MaintPlanSchedFutrCallsAreKept", maintPlanSchedFutrCallsAreKept);
        }
    }

    @Override
    @Nonnull
    protected Class<MaintenancePlan> getEntityClass()
    {
        return MaintenancePlan.class;
    }

    @Override
    @Nonnull
    protected String getFunctionName()
    {
        return "RestartMaintPlnSchedule";
    }

    @Override
    @Nullable
    protected JsonElement refineJsonResponse( @Nullable JsonElement jsonElement )
    {
        if( (jsonElement instanceof JsonObject) && ((JsonObject) jsonElement).has(getFunctionName()) ) {
            jsonElement = ((JsonObject) jsonElement).get(getFunctionName());
        }
        return super.refineJsonResponse(jsonElement);
    }

    @Override
    @Nonnull
    protected Map<String, Object> getParameters()
    {
        return values;
    }

    @Override
    @Nonnull
    protected HttpUriRequest createRequest( @Nonnull final URI uri )
    {
        return new HttpPost(uri);
    }

    /**
     * Execute this function import.
     *
     */
    @Override
    @Nullable
    public MaintenancePlan executeRequest( @Nonnull final HttpDestinationProperties destination )
    {
        return super.executeSingle(destination);
    }

}
