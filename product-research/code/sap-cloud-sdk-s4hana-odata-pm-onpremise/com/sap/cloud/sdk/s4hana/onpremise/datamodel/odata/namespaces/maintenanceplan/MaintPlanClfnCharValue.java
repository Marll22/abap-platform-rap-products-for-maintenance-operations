/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.Maps;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestinationProperties;
import com.sap.cloud.sdk.datamodel.odata.client.exception.ODataException;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmEntity;
import com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.ODataField;
import com.sap.cloud.sdk.s4hana.datamodel.odata.annotation.Key;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.field.MaintPlanClfnCharValueField;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.link.MaintPlanClfnCharValueOneToOneLink;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceplan.selectable.MaintPlanClfnCharValueSelectable;
import com.sap.cloud.sdk.typeconverter.TypeConverter;

import io.vavr.control.Option;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * Maintenance Plan Classification Class Characteristics Value
 * <p>
 * </p>
 * <p>
 * Original entity name from the Odata EDM: <b>MaintPlanClfnCharValueType</b>
 * </p>
 *
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString( doNotUseGetters = true, callSuper = true )
@EqualsAndHashCode( doNotUseGetters = true, callSuper = true )
@JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.ODataVdmEntityAdapterFactory.class )
public class MaintPlanClfnCharValue extends VdmEntity<MaintPlanClfnCharValue>
{

    /**
     * Selector for all available fields of MaintPlanClfnCharValue.
     *
     */
    public final static MaintPlanClfnCharValueSelectable ALL_FIELDS = () -> "*";
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 12
     * <p>
     * Original property name from the Odata EDM: <b>MaintenancePlan</b>
     * </p>
     *
     * @return Maintenance Plan
     */
    @Key
    @SerializedName( "MaintenancePlan" )
    @JsonProperty( "MaintenancePlan" )
    @Nullable
    @ODataField( odataName = "MaintenancePlan" )
    private String maintenancePlan;
    /**
     * Use with available fluent helpers to apply the <b>MaintenancePlan</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> MAINTENANCE_PLAN =
        new MaintPlanClfnCharValueField<String>("MaintenancePlan");
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassType</b>
     * </p>
     *
     * @return Class Type
     */
    @Key
    @SerializedName( "ClassType" )
    @JsonProperty( "ClassType" )
    @Nullable
    @ODataField( odataName = "ClassType" )
    private String classType;
    /**
     * Use with available fluent helpers to apply the <b>ClassType</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLASS_TYPE =
        new MaintPlanClfnCharValueField<String>("ClassType");
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClfnCharcValuePositionNumber</b>
     * </p>
     *
     * @return Characteristic value counter
     */
    @Key
    @SerializedName( "ClfnCharcValuePositionNumber" )
    @JsonProperty( "ClfnCharcValuePositionNumber" )
    @Nullable
    @ODataField( odataName = "ClfnCharcValuePositionNumber" )
    private String clfnCharcValuePositionNumber;
    /**
     * Use with available fluent helpers to apply the <b>ClfnCharcValuePositionNumber</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLFN_CHARC_VALUE_POSITION_NUMBER =
        new MaintPlanClfnCharValueField<String>("ClfnCharcValuePositionNumber");
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>CharcInternalID</b>
     * </p>
     *
     * @return Characteristic Internal ID
     */
    @Key
    @SerializedName( "CharcInternalID" )
    @JsonProperty( "CharcInternalID" )
    @Nullable
    @ODataField( odataName = "CharcInternalID" )
    private String charcInternalID;
    /**
     * Use with available fluent helpers to apply the <b>CharcInternalID</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_INTERNAL_ID =
        new MaintPlanClfnCharValueField<String>("CharcInternalID");
    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>Characteristic</b>
     * </p>
     *
     * @return Characteristic Name
     */
    @SerializedName( "Characteristic" )
    @JsonProperty( "Characteristic" )
    @Nullable
    @ODataField( odataName = "Characteristic" )
    private String characteristic;
    /**
     * Use with available fluent helpers to apply the <b>Characteristic</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARACTERISTIC =
        new MaintPlanClfnCharValueField<String>("Characteristic");
    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>CharcDataType</b>
     * </p>
     *
     * @return Data type of characteristic
     */
    @SerializedName( "CharcDataType" )
    @JsonProperty( "CharcDataType" )
    @Nullable
    @ODataField( odataName = "CharcDataType" )
    private String charcDataType;
    /**
     * Use with available fluent helpers to apply the <b>CharcDataType</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_DATA_TYPE =
        new MaintPlanClfnCharValueField<String>("CharcDataType");
    /**
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>Class</b>
     * </p>
     *
     * @return Class number
     */
    @SerializedName( "Class" )
    @JsonProperty( "Class" )
    @Nullable
    @ODataField( odataName = "Class" )
    private String classProperty;
    /**
     * Use with available fluent helpers to apply the <b>Class</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLASS_PROPERTY =
        new MaintPlanClfnCharValueField<String>("Class");
    /**
     * Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>ClassInternalID</b>
     * </p>
     *
     * @return Internal Class Number
     */
    @SerializedName( "ClassInternalID" )
    @JsonProperty( "ClassInternalID" )
    @Nullable
    @ODataField( odataName = "ClassInternalID" )
    private String classInternalID;
    /**
     * Use with available fluent helpers to apply the <b>ClassInternalID</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLASS_INTERNAL_ID =
        new MaintPlanClfnCharValueField<String>("ClassInternalID");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>KeyDate</b>
     * </p>
     *
     * @return The keyDate contained in this entity.
     */
    @SerializedName( "KeyDate" )
    @JsonProperty( "KeyDate" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeAdapter.class )
    @ODataField(
        odataName = "KeyDate",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeCalendarConverter.class )
    private LocalDateTime keyDate;
    /**
     * Use with available fluent helpers to apply the <b>KeyDate</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<LocalDateTime> KEY_DATE =
        new MaintPlanClfnCharValueField<LocalDateTime>("KeyDate");
    /**
     * Constraints: Not nullable, Maximum length: 12
     * <p>
     * Original property name from the Odata EDM: <b>ChangeNumber</b>
     * </p>
     *
     * @return Change Number
     */
    @SerializedName( "ChangeNumber" )
    @JsonProperty( "ChangeNumber" )
    @Nullable
    @ODataField( odataName = "ChangeNumber" )
    private String changeNumber;
    /**
     * Use with available fluent helpers to apply the <b>ChangeNumber</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHANGE_NUMBER =
        new MaintPlanClfnCharValueField<String>("ChangeNumber");
    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>CharcValueIntervalType</b>
     * </p>
     *
     * @return Code for value dependency
     */
    @SerializedName( "CharcValueIntervalType" )
    @JsonProperty( "CharcValueIntervalType" )
    @Nullable
    @ODataField( odataName = "CharcValueIntervalType" )
    private String charcValueIntervalType;
    /**
     * Use with available fluent helpers to apply the <b>CharcValueIntervalType</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_VALUE_INTERVAL_TYPE =
        new MaintPlanClfnCharValueField<String>("CharcValueIntervalType");
    /**
     * Constraints: Not nullable, Maximum length: 70
     * <p>
     * Original property name from the Odata EDM: <b>CharcValue</b>
     * </p>
     *
     * @return Characteristic Value
     */
    @SerializedName( "CharcValue" )
    @JsonProperty( "CharcValue" )
    @Nullable
    @ODataField( odataName = "CharcValue" )
    private String charcValue;
    /**
     * Use with available fluent helpers to apply the <b>CharcValue</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_VALUE =
        new MaintPlanClfnCharValueField<String>("CharcValue");
    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromNumericValue</b>
     * </p>
     *
     * @return Internal floating point from
     */
    @SerializedName( "CharcFromNumericValue" )
    @JsonProperty( "CharcFromNumericValue" )
    @Nullable
    @ODataField( odataName = "CharcFromNumericValue" )
    private Double charcFromNumericValue;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromNumericValue</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<Double> CHARC_FROM_NUMERIC_VALUE =
        new MaintPlanClfnCharValueField<Double>("CharcFromNumericValue");
    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromNumericValueUnit</b>
     * </p>
     *
     * @return Unit of Measurement
     */
    @SerializedName( "CharcFromNumericValueUnit" )
    @JsonProperty( "CharcFromNumericValueUnit" )
    @Nullable
    @ODataField( odataName = "CharcFromNumericValueUnit" )
    private String charcFromNumericValueUnit;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromNumericValueUnit</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_FROM_NUMERIC_VALUE_UNIT =
        new MaintPlanClfnCharValueField<String>("CharcFromNumericValueUnit");
    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>CharcToNumericValue</b>
     * </p>
     *
     * @return Internal floating point value to
     */
    @SerializedName( "CharcToNumericValue" )
    @JsonProperty( "CharcToNumericValue" )
    @Nullable
    @ODataField( odataName = "CharcToNumericValue" )
    private Double charcToNumericValue;
    /**
     * Use with available fluent helpers to apply the <b>CharcToNumericValue</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<Double> CHARC_TO_NUMERIC_VALUE =
        new MaintPlanClfnCharValueField<Double>("CharcToNumericValue");
    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcToNumericValueUnit</b>
     * </p>
     *
     * @return Unit of Measurement
     */
    @SerializedName( "CharcToNumericValueUnit" )
    @JsonProperty( "CharcToNumericValueUnit" )
    @Nullable
    @ODataField( odataName = "CharcToNumericValueUnit" )
    private String charcToNumericValueUnit;
    /**
     * Use with available fluent helpers to apply the <b>CharcToNumericValueUnit</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_TO_NUMERIC_VALUE_UNIT =
        new MaintPlanClfnCharValueField<String>("CharcToNumericValueUnit");
    /**
     * Constraints: Not nullable, Precision: 31, Scale: 14
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromDecimalValue</b>
     * </p>
     *
     * @return Lower Boundary for Numeric Field
     */
    @SerializedName( "CharcFromDecimalValue" )
    @JsonProperty( "CharcFromDecimalValue" )
    @Nullable
    @ODataField( odataName = "CharcFromDecimalValue" )
    private BigDecimal charcFromDecimalValue;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromDecimalValue</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<BigDecimal> CHARC_FROM_DECIMAL_VALUE =
        new MaintPlanClfnCharValueField<BigDecimal>("CharcFromDecimalValue");
    /**
     * Constraints: Not nullable, Precision: 31, Scale: 14
     * <p>
     * Original property name from the Odata EDM: <b>CharcToDecimalValue</b>
     * </p>
     *
     * @return Upper Boundary for Numeric Field
     */
    @SerializedName( "CharcToDecimalValue" )
    @JsonProperty( "CharcToDecimalValue" )
    @Nullable
    @ODataField( odataName = "CharcToDecimalValue" )
    private BigDecimal charcToDecimalValue;
    /**
     * Use with available fluent helpers to apply the <b>CharcToDecimalValue</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<BigDecimal> CHARC_TO_DECIMAL_VALUE =
        new MaintPlanClfnCharValueField<BigDecimal>("CharcToDecimalValue");
    /**
     * Constraints: Not nullable, Maximum length: 90
     * <p>
     * Original property name from the Odata EDM: <b>ClfnObjectID</b>
     * </p>
     *
     * @return Key of Object to be Classified
     */
    @SerializedName( "ClfnObjectID" )
    @JsonProperty( "ClfnObjectID" )
    @Nullable
    @ODataField( odataName = "ClfnObjectID" )
    private String clfnObjectID;
    /**
     * Use with available fluent helpers to apply the <b>ClfnObjectID</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLFN_OBJECT_ID =
        new MaintPlanClfnCharValueField<String>("ClfnObjectID");
    /**
     * Constraints: Not nullable, Precision: 23, Scale: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromAmount</b>
     * </p>
     *
     * @return Lower Boundary for Currency Field
     */
    @SerializedName( "CharcFromAmount" )
    @JsonProperty( "CharcFromAmount" )
    @Nullable
    @ODataField( odataName = "CharcFromAmount" )
    private BigDecimal charcFromAmount;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromAmount</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<BigDecimal> CHARC_FROM_AMOUNT =
        new MaintPlanClfnCharValueField<BigDecimal>("CharcFromAmount");
    /**
     * Constraints: Not nullable, Precision: 23, Scale: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcToAmount</b>
     * </p>
     *
     * @return Upper Boundary for Currency Field
     */
    @SerializedName( "CharcToAmount" )
    @JsonProperty( "CharcToAmount" )
    @Nullable
    @ODataField( odataName = "CharcToAmount" )
    private BigDecimal charcToAmount;
    /**
     * Use with available fluent helpers to apply the <b>CharcToAmount</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<BigDecimal> CHARC_TO_AMOUNT =
        new MaintPlanClfnCharValueField<BigDecimal>("CharcToAmount");
    /**
     * Constraints: Not nullable, Maximum length: 5
     * <p>
     * Original property name from the Odata EDM: <b>Currency</b>
     * </p>
     *
     * @return Currency Key
     */
    @SerializedName( "Currency" )
    @JsonProperty( "Currency" )
    @Nullable
    @ODataField( odataName = "Currency" )
    private String currency;
    /**
     * Use with available fluent helpers to apply the <b>Currency</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CURRENCY =
        new MaintPlanClfnCharValueField<String>("Currency");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromDate</b>
     * </p>
     *
     * @return Lower Boundary for Date-Interval
     */
    @SerializedName( "CharcFromDate" )
    @JsonProperty( "CharcFromDate" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeAdapter.class )
    @ODataField(
        odataName = "CharcFromDate",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeCalendarConverter.class )
    private LocalDateTime charcFromDate;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromDate</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<LocalDateTime> CHARC_FROM_DATE =
        new MaintPlanClfnCharValueField<LocalDateTime>("CharcFromDate");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcToDate</b>
     * </p>
     *
     * @return Upper Boundary for Date-Interval
     */
    @SerializedName( "CharcToDate" )
    @JsonProperty( "CharcToDate" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeAdapter.class )
    @ODataField(
        odataName = "CharcToDate",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeCalendarConverter.class )
    private LocalDateTime charcToDate;
    /**
     * Use with available fluent helpers to apply the <b>CharcToDate</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<LocalDateTime> CHARC_TO_DATE =
        new MaintPlanClfnCharValueField<LocalDateTime>("CharcToDate");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromTime</b>
     * </p>
     *
     * @return Lower Boundary for Time-Interval
     */
    @SerializedName( "CharcFromTime" )
    @JsonProperty( "CharcFromTime" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalTimeAdapter.class )
    @ODataField(
        odataName = "CharcFromTime",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalTimeCalendarConverter.class )
    private LocalTime charcFromTime;
    /**
     * Use with available fluent helpers to apply the <b>CharcFromTime</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<LocalTime> CHARC_FROM_TIME =
        new MaintPlanClfnCharValueField<LocalTime>("CharcFromTime");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcToTime</b>
     * </p>
     *
     * @return Upper Boundary for Time-Interval
     */
    @SerializedName( "CharcToTime" )
    @JsonProperty( "CharcToTime" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalTimeAdapter.class )
    @ODataField(
        odataName = "CharcToTime",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalTimeCalendarConverter.class )
    private LocalTime charcToTime;
    /**
     * Use with available fluent helpers to apply the <b>CharcToTime</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<LocalTime> CHARC_TO_TIME =
        new MaintPlanClfnCharValueField<LocalTime>("CharcToTime");
    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcMaintAuthGrp</b>
     * </p>
     *
     * @return Authorization Group for Characteristics Maintenance
     */
    @SerializedName( "CharcMaintAuthGrp" )
    @JsonProperty( "CharcMaintAuthGrp" )
    @Nullable
    @ODataField( odataName = "CharcMaintAuthGrp" )
    private String charcMaintAuthGrp;
    /**
     * Use with available fluent helpers to apply the <b>CharcMaintAuthGrp</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CHARC_MAINT_AUTH_GRP =
        new MaintPlanClfnCharValueField<String>("CharcMaintAuthGrp");
    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassMaintAuthGrp</b>
     * </p>
     *
     * @return Class maintenance authorization group
     */
    @SerializedName( "ClassMaintAuthGrp" )
    @JsonProperty( "ClassMaintAuthGrp" )
    @Nullable
    @ODataField( odataName = "ClassMaintAuthGrp" )
    private String classMaintAuthGrp;
    /**
     * Use with available fluent helpers to apply the <b>ClassMaintAuthGrp</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLASS_MAINT_AUTH_GRP =
        new MaintPlanClfnCharValueField<String>("ClassMaintAuthGrp");
    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassClassfctnAuthGrp</b>
     * </p>
     *
     * @return Classification authorization group
     */
    @SerializedName( "ClassClassfctnAuthGrp" )
    @JsonProperty( "ClassClassfctnAuthGrp" )
    @Nullable
    @ODataField( odataName = "ClassClassfctnAuthGrp" )
    private String classClassfctnAuthGrp;
    /**
     * Use with available fluent helpers to apply the <b>ClassClassfctnAuthGrp</b> field to query operations.
     *
     */
    public final static MaintPlanClfnCharValueField<String> CLASS_CLASSFCTN_AUTH_GRP =
        new MaintPlanClfnCharValueField<String>("ClassClassfctnAuthGrp");
    /**
     * Navigation property <b>to_Characteristic</b> for <b>MaintPlanClfnCharValue</b> to single
     * <b>MaintPlanClfnClassChar</b>.
     *
     */
    @SerializedName( "to_Characteristic" )
    @JsonProperty( "to_Characteristic" )
    @ODataField( odataName = "to_Characteristic" )
    @Nullable
    @Getter( AccessLevel.NONE )
    @Setter( AccessLevel.NONE )
    private MaintPlanClfnClassChar toCharacteristic;
    /**
     * Navigation property <b>to_MaintPlanClass</b> for <b>MaintPlanClfnCharValue</b> to single
     * <b>MaintPlanClfnClass</b>.
     *
     */
    @SerializedName( "to_MaintPlanClass" )
    @JsonProperty( "to_MaintPlanClass" )
    @ODataField( odataName = "to_MaintPlanClass" )
    @Nullable
    @Getter( AccessLevel.NONE )
    @Setter( AccessLevel.NONE )
    private MaintPlanClfnClass toMaintPlanClass;
    /**
     * Use with available fluent helpers to apply the <b>to_Characteristic</b> navigation property to query operations.
     *
     */
    public final static MaintPlanClfnCharValueOneToOneLink<MaintPlanClfnClassChar> TO_CHARACTERISTIC =
        new MaintPlanClfnCharValueOneToOneLink<MaintPlanClfnClassChar>("to_Characteristic");
    /**
     * Use with available fluent helpers to apply the <b>to_MaintPlanClass</b> navigation property to query operations.
     *
     */
    public final static MaintPlanClfnCharValueOneToOneLink<MaintPlanClfnClass> TO_MAINT_PLAN_CLASS =
        new MaintPlanClfnCharValueOneToOneLink<MaintPlanClfnClass>("to_MaintPlanClass");

    @Nonnull
    @Override
    public Class<MaintPlanClfnCharValue> getType()
    {
        return MaintPlanClfnCharValue.class;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 12
     * <p>
     * Original property name from the Odata EDM: <b>MaintenancePlan</b>
     * </p>
     *
     * @param maintenancePlan
     *            Maintenance Plan
     */
    public void setMaintenancePlan( @Nullable final String maintenancePlan )
    {
        rememberChangedField("MaintenancePlan", this.maintenancePlan);
        this.maintenancePlan = maintenancePlan;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassType</b>
     * </p>
     *
     * @param classType
     *            Class Type
     */
    public void setClassType( @Nullable final String classType )
    {
        rememberChangedField("ClassType", this.classType);
        this.classType = classType;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClfnCharcValuePositionNumber</b>
     * </p>
     *
     * @param clfnCharcValuePositionNumber
     *            Characteristic value counter
     */
    public void setClfnCharcValuePositionNumber( @Nullable final String clfnCharcValuePositionNumber )
    {
        rememberChangedField("ClfnCharcValuePositionNumber", this.clfnCharcValuePositionNumber);
        this.clfnCharcValuePositionNumber = clfnCharcValuePositionNumber;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>CharcInternalID</b>
     * </p>
     *
     * @param charcInternalID
     *            Characteristic Internal ID
     */
    public void setCharcInternalID( @Nullable final String charcInternalID )
    {
        rememberChangedField("CharcInternalID", this.charcInternalID);
        this.charcInternalID = charcInternalID;
    }

    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>Characteristic</b>
     * </p>
     *
     * @param characteristic
     *            Characteristic Name
     */
    public void setCharacteristic( @Nullable final String characteristic )
    {
        rememberChangedField("Characteristic", this.characteristic);
        this.characteristic = characteristic;
    }

    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>CharcDataType</b>
     * </p>
     *
     * @param charcDataType
     *            Data type of characteristic
     */
    public void setCharcDataType( @Nullable final String charcDataType )
    {
        rememberChangedField("CharcDataType", this.charcDataType);
        this.charcDataType = charcDataType;
    }

    /**
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>Class</b>
     * </p>
     *
     * @param classProperty
     *            Class number
     */
    public void setClassProperty( @Nullable final String classProperty )
    {
        rememberChangedField("Class", this.classProperty);
        this.classProperty = classProperty;
    }

    /**
     * Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>ClassInternalID</b>
     * </p>
     *
     * @param classInternalID
     *            Internal Class Number
     */
    public void setClassInternalID( @Nullable final String classInternalID )
    {
        rememberChangedField("ClassInternalID", this.classInternalID);
        this.classInternalID = classInternalID;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>KeyDate</b>
     * </p>
     *
     * @param keyDate
     *            The keyDate to set.
     */
    public void setKeyDate( @Nullable final LocalDateTime keyDate )
    {
        rememberChangedField("KeyDate", this.keyDate);
        this.keyDate = keyDate;
    }

    /**
     * Constraints: Not nullable, Maximum length: 12
     * <p>
     * Original property name from the Odata EDM: <b>ChangeNumber</b>
     * </p>
     *
     * @param changeNumber
     *            Change Number
     */
    public void setChangeNumber( @Nullable final String changeNumber )
    {
        rememberChangedField("ChangeNumber", this.changeNumber);
        this.changeNumber = changeNumber;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>CharcValueIntervalType</b>
     * </p>
     *
     * @param charcValueIntervalType
     *            Code for value dependency
     */
    public void setCharcValueIntervalType( @Nullable final String charcValueIntervalType )
    {
        rememberChangedField("CharcValueIntervalType", this.charcValueIntervalType);
        this.charcValueIntervalType = charcValueIntervalType;
    }

    /**
     * Constraints: Not nullable, Maximum length: 70
     * <p>
     * Original property name from the Odata EDM: <b>CharcValue</b>
     * </p>
     *
     * @param charcValue
     *            Characteristic Value
     */
    public void setCharcValue( @Nullable final String charcValue )
    {
        rememberChangedField("CharcValue", this.charcValue);
        this.charcValue = charcValue;
    }

    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromNumericValue</b>
     * </p>
     *
     * @param charcFromNumericValue
     *            Internal floating point from
     */
    public void setCharcFromNumericValue( @Nullable final Double charcFromNumericValue )
    {
        rememberChangedField("CharcFromNumericValue", this.charcFromNumericValue);
        this.charcFromNumericValue = charcFromNumericValue;
    }

    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromNumericValueUnit</b>
     * </p>
     *
     * @param charcFromNumericValueUnit
     *            Unit of Measurement
     */
    public void setCharcFromNumericValueUnit( @Nullable final String charcFromNumericValueUnit )
    {
        rememberChangedField("CharcFromNumericValueUnit", this.charcFromNumericValueUnit);
        this.charcFromNumericValueUnit = charcFromNumericValueUnit;
    }

    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>CharcToNumericValue</b>
     * </p>
     *
     * @param charcToNumericValue
     *            Internal floating point value to
     */
    public void setCharcToNumericValue( @Nullable final Double charcToNumericValue )
    {
        rememberChangedField("CharcToNumericValue", this.charcToNumericValue);
        this.charcToNumericValue = charcToNumericValue;
    }

    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcToNumericValueUnit</b>
     * </p>
     *
     * @param charcToNumericValueUnit
     *            Unit of Measurement
     */
    public void setCharcToNumericValueUnit( @Nullable final String charcToNumericValueUnit )
    {
        rememberChangedField("CharcToNumericValueUnit", this.charcToNumericValueUnit);
        this.charcToNumericValueUnit = charcToNumericValueUnit;
    }

    /**
     * Constraints: Not nullable, Precision: 31, Scale: 14
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromDecimalValue</b>
     * </p>
     *
     * @param charcFromDecimalValue
     *            Lower Boundary for Numeric Field
     */
    public void setCharcFromDecimalValue( @Nullable final BigDecimal charcFromDecimalValue )
    {
        rememberChangedField("CharcFromDecimalValue", this.charcFromDecimalValue);
        this.charcFromDecimalValue = charcFromDecimalValue;
    }

    /**
     * Constraints: Not nullable, Precision: 31, Scale: 14
     * <p>
     * Original property name from the Odata EDM: <b>CharcToDecimalValue</b>
     * </p>
     *
     * @param charcToDecimalValue
     *            Upper Boundary for Numeric Field
     */
    public void setCharcToDecimalValue( @Nullable final BigDecimal charcToDecimalValue )
    {
        rememberChangedField("CharcToDecimalValue", this.charcToDecimalValue);
        this.charcToDecimalValue = charcToDecimalValue;
    }

    /**
     * Constraints: Not nullable, Maximum length: 90
     * <p>
     * Original property name from the Odata EDM: <b>ClfnObjectID</b>
     * </p>
     *
     * @param clfnObjectID
     *            Key of Object to be Classified
     */
    public void setClfnObjectID( @Nullable final String clfnObjectID )
    {
        rememberChangedField("ClfnObjectID", this.clfnObjectID);
        this.clfnObjectID = clfnObjectID;
    }

    /**
     * Constraints: Not nullable, Precision: 23, Scale: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromAmount</b>
     * </p>
     *
     * @param charcFromAmount
     *            Lower Boundary for Currency Field
     */
    public void setCharcFromAmount( @Nullable final BigDecimal charcFromAmount )
    {
        rememberChangedField("CharcFromAmount", this.charcFromAmount);
        this.charcFromAmount = charcFromAmount;
    }

    /**
     * Constraints: Not nullable, Precision: 23, Scale: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcToAmount</b>
     * </p>
     *
     * @param charcToAmount
     *            Upper Boundary for Currency Field
     */
    public void setCharcToAmount( @Nullable final BigDecimal charcToAmount )
    {
        rememberChangedField("CharcToAmount", this.charcToAmount);
        this.charcToAmount = charcToAmount;
    }

    /**
     * Constraints: Not nullable, Maximum length: 5
     * <p>
     * Original property name from the Odata EDM: <b>Currency</b>
     * </p>
     *
     * @param currency
     *            Currency Key
     */
    public void setCurrency( @Nullable final String currency )
    {
        rememberChangedField("Currency", this.currency);
        this.currency = currency;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromDate</b>
     * </p>
     *
     * @param charcFromDate
     *            Lower Boundary for Date-Interval
     */
    public void setCharcFromDate( @Nullable final LocalDateTime charcFromDate )
    {
        rememberChangedField("CharcFromDate", this.charcFromDate);
        this.charcFromDate = charcFromDate;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcToDate</b>
     * </p>
     *
     * @param charcToDate
     *            Upper Boundary for Date-Interval
     */
    public void setCharcToDate( @Nullable final LocalDateTime charcToDate )
    {
        rememberChangedField("CharcToDate", this.charcToDate);
        this.charcToDate = charcToDate;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcFromTime</b>
     * </p>
     *
     * @param charcFromTime
     *            Lower Boundary for Time-Interval
     */
    public void setCharcFromTime( @Nullable final LocalTime charcFromTime )
    {
        rememberChangedField("CharcFromTime", this.charcFromTime);
        this.charcFromTime = charcFromTime;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>CharcToTime</b>
     * </p>
     *
     * @param charcToTime
     *            Upper Boundary for Time-Interval
     */
    public void setCharcToTime( @Nullable final LocalTime charcToTime )
    {
        rememberChangedField("CharcToTime", this.charcToTime);
        this.charcToTime = charcToTime;
    }

    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>CharcMaintAuthGrp</b>
     * </p>
     *
     * @param charcMaintAuthGrp
     *            Authorization Group for Characteristics Maintenance
     */
    public void setCharcMaintAuthGrp( @Nullable final String charcMaintAuthGrp )
    {
        rememberChangedField("CharcMaintAuthGrp", this.charcMaintAuthGrp);
        this.charcMaintAuthGrp = charcMaintAuthGrp;
    }

    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassMaintAuthGrp</b>
     * </p>
     *
     * @param classMaintAuthGrp
     *            Class maintenance authorization group
     */
    public void setClassMaintAuthGrp( @Nullable final String classMaintAuthGrp )
    {
        rememberChangedField("ClassMaintAuthGrp", this.classMaintAuthGrp);
        this.classMaintAuthGrp = classMaintAuthGrp;
    }

    /**
     * Constraints: Not nullable, Maximum length: 3
     * <p>
     * Original property name from the Odata EDM: <b>ClassClassfctnAuthGrp</b>
     * </p>
     *
     * @param classClassfctnAuthGrp
     *            Classification authorization group
     */
    public void setClassClassfctnAuthGrp( @Nullable final String classClassfctnAuthGrp )
    {
        rememberChangedField("ClassClassfctnAuthGrp", this.classClassfctnAuthGrp);
        this.classClassfctnAuthGrp = classClassfctnAuthGrp;
    }

    @Override
    protected String getEntityCollection()
    {
        return "MaintPlanClfnCharValue";
    }

    @Nonnull
    @Override
    protected Map<String, Object> getKey()
    {
        final Map<String, Object> result = Maps.newHashMap();
        result.put("MaintenancePlan", getMaintenancePlan());
        result.put("ClassType", getClassType());
        result.put("ClfnCharcValuePositionNumber", getClfnCharcValuePositionNumber());
        result.put("CharcInternalID", getCharcInternalID());
        return result;
    }

    @Nonnull
    @Override
    protected Map<String, Object> toMapOfFields()
    {
        final Map<String, Object> values = super.toMapOfFields();
        values.put("MaintenancePlan", getMaintenancePlan());
        values.put("ClassType", getClassType());
        values.put("ClfnCharcValuePositionNumber", getClfnCharcValuePositionNumber());
        values.put("CharcInternalID", getCharcInternalID());
        values.put("Characteristic", getCharacteristic());
        values.put("CharcDataType", getCharcDataType());
        values.put("Class", getClassProperty());
        values.put("ClassInternalID", getClassInternalID());
        values.put("KeyDate", getKeyDate());
        values.put("ChangeNumber", getChangeNumber());
        values.put("CharcValueIntervalType", getCharcValueIntervalType());
        values.put("CharcValue", getCharcValue());
        values.put("CharcFromNumericValue", getCharcFromNumericValue());
        values.put("CharcFromNumericValueUnit", getCharcFromNumericValueUnit());
        values.put("CharcToNumericValue", getCharcToNumericValue());
        values.put("CharcToNumericValueUnit", getCharcToNumericValueUnit());
        values.put("CharcFromDecimalValue", getCharcFromDecimalValue());
        values.put("CharcToDecimalValue", getCharcToDecimalValue());
        values.put("ClfnObjectID", getClfnObjectID());
        values.put("CharcFromAmount", getCharcFromAmount());
        values.put("CharcToAmount", getCharcToAmount());
        values.put("Currency", getCurrency());
        values.put("CharcFromDate", getCharcFromDate());
        values.put("CharcToDate", getCharcToDate());
        values.put("CharcFromTime", getCharcFromTime());
        values.put("CharcToTime", getCharcToTime());
        values.put("CharcMaintAuthGrp", getCharcMaintAuthGrp());
        values.put("ClassMaintAuthGrp", getClassMaintAuthGrp());
        values.put("ClassClassfctnAuthGrp", getClassClassfctnAuthGrp());
        return values;
    }

    @Override
    protected void fromMap( final Map<String, Object> inputValues )
    {
        final Map<String, Object> values = Maps.newHashMap(inputValues);
        // simple properties
        {
            if( values.containsKey("MaintenancePlan") ) {
                final Object value = values.remove("MaintenancePlan");
                if( (value == null) || (!value.equals(getMaintenancePlan())) ) {
                    setMaintenancePlan(((String) value));
                }
            }
            if( values.containsKey("ClassType") ) {
                final Object value = values.remove("ClassType");
                if( (value == null) || (!value.equals(getClassType())) ) {
                    setClassType(((String) value));
                }
            }
            if( values.containsKey("ClfnCharcValuePositionNumber") ) {
                final Object value = values.remove("ClfnCharcValuePositionNumber");
                if( (value == null) || (!value.equals(getClfnCharcValuePositionNumber())) ) {
                    setClfnCharcValuePositionNumber(((String) value));
                }
            }
            if( values.containsKey("CharcInternalID") ) {
                final Object value = values.remove("CharcInternalID");
                if( (value == null) || (!value.equals(getCharcInternalID())) ) {
                    setCharcInternalID(((String) value));
                }
            }
            if( values.containsKey("Characteristic") ) {
                final Object value = values.remove("Characteristic");
                if( (value == null) || (!value.equals(getCharacteristic())) ) {
                    setCharacteristic(((String) value));
                }
            }
            if( values.containsKey("CharcDataType") ) {
                final Object value = values.remove("CharcDataType");
                if( (value == null) || (!value.equals(getCharcDataType())) ) {
                    setCharcDataType(((String) value));
                }
            }
            if( values.containsKey("Class") ) {
                final Object value = values.remove("Class");
                if( (value == null) || (!value.equals(getClassProperty())) ) {
                    setClassProperty(((String) value));
                }
            }
            if( values.containsKey("ClassInternalID") ) {
                final Object value = values.remove("ClassInternalID");
                if( (value == null) || (!value.equals(getClassInternalID())) ) {
                    setClassInternalID(((String) value));
                }
            }
            if( values.containsKey("KeyDate") ) {
                final Object value = values.remove("KeyDate");
                if( (value == null) || (!value.equals(getKeyDate())) ) {
                    setKeyDate(((LocalDateTime) value));
                }
            }
            if( values.containsKey("ChangeNumber") ) {
                final Object value = values.remove("ChangeNumber");
                if( (value == null) || (!value.equals(getChangeNumber())) ) {
                    setChangeNumber(((String) value));
                }
            }
            if( values.containsKey("CharcValueIntervalType") ) {
                final Object value = values.remove("CharcValueIntervalType");
                if( (value == null) || (!value.equals(getCharcValueIntervalType())) ) {
                    setCharcValueIntervalType(((String) value));
                }
            }
            if( values.containsKey("CharcValue") ) {
                final Object value = values.remove("CharcValue");
                if( (value == null) || (!value.equals(getCharcValue())) ) {
                    setCharcValue(((String) value));
                }
            }
            if( values.containsKey("CharcFromNumericValue") ) {
                final Object value = values.remove("CharcFromNumericValue");
                if( (value == null) || (!value.equals(getCharcFromNumericValue())) ) {
                    setCharcFromNumericValue(((Double) value));
                }
            }
            if( values.containsKey("CharcFromNumericValueUnit") ) {
                final Object value = values.remove("CharcFromNumericValueUnit");
                if( (value == null) || (!value.equals(getCharcFromNumericValueUnit())) ) {
                    setCharcFromNumericValueUnit(((String) value));
                }
            }
            if( values.containsKey("CharcToNumericValue") ) {
                final Object value = values.remove("CharcToNumericValue");
                if( (value == null) || (!value.equals(getCharcToNumericValue())) ) {
                    setCharcToNumericValue(((Double) value));
                }
            }
            if( values.containsKey("CharcToNumericValueUnit") ) {
                final Object value = values.remove("CharcToNumericValueUnit");
                if( (value == null) || (!value.equals(getCharcToNumericValueUnit())) ) {
                    setCharcToNumericValueUnit(((String) value));
                }
            }
            if( values.containsKey("CharcFromDecimalValue") ) {
                final Object value = values.remove("CharcFromDecimalValue");
                if( (value == null) || (!value.equals(getCharcFromDecimalValue())) ) {
                    setCharcFromDecimalValue(((BigDecimal) value));
                }
            }
            if( values.containsKey("CharcToDecimalValue") ) {
                final Object value = values.remove("CharcToDecimalValue");
                if( (value == null) || (!value.equals(getCharcToDecimalValue())) ) {
                    setCharcToDecimalValue(((BigDecimal) value));
                }
            }
            if( values.containsKey("ClfnObjectID") ) {
                final Object value = values.remove("ClfnObjectID");
                if( (value == null) || (!value.equals(getClfnObjectID())) ) {
                    setClfnObjectID(((String) value));
                }
            }
            if( values.containsKey("CharcFromAmount") ) {
                final Object value = values.remove("CharcFromAmount");
                if( (value == null) || (!value.equals(getCharcFromAmount())) ) {
                    setCharcFromAmount(((BigDecimal) value));
                }
            }
            if( values.containsKey("CharcToAmount") ) {
                final Object value = values.remove("CharcToAmount");
                if( (value == null) || (!value.equals(getCharcToAmount())) ) {
                    setCharcToAmount(((BigDecimal) value));
                }
            }
            if( values.containsKey("Currency") ) {
                final Object value = values.remove("Currency");
                if( (value == null) || (!value.equals(getCurrency())) ) {
                    setCurrency(((String) value));
                }
            }
            if( values.containsKey("CharcFromDate") ) {
                final Object value = values.remove("CharcFromDate");
                if( (value == null) || (!value.equals(getCharcFromDate())) ) {
                    setCharcFromDate(((LocalDateTime) value));
                }
            }
            if( values.containsKey("CharcToDate") ) {
                final Object value = values.remove("CharcToDate");
                if( (value == null) || (!value.equals(getCharcToDate())) ) {
                    setCharcToDate(((LocalDateTime) value));
                }
            }
            if( values.containsKey("CharcFromTime") ) {
                final Object value = values.remove("CharcFromTime");
                if( (value == null) || (!value.equals(getCharcFromTime())) ) {
                    setCharcFromTime(((LocalTime) value));
                }
            }
            if( values.containsKey("CharcToTime") ) {
                final Object value = values.remove("CharcToTime");
                if( (value == null) || (!value.equals(getCharcToTime())) ) {
                    setCharcToTime(((LocalTime) value));
                }
            }
            if( values.containsKey("CharcMaintAuthGrp") ) {
                final Object value = values.remove("CharcMaintAuthGrp");
                if( (value == null) || (!value.equals(getCharcMaintAuthGrp())) ) {
                    setCharcMaintAuthGrp(((String) value));
                }
            }
            if( values.containsKey("ClassMaintAuthGrp") ) {
                final Object value = values.remove("ClassMaintAuthGrp");
                if( (value == null) || (!value.equals(getClassMaintAuthGrp())) ) {
                    setClassMaintAuthGrp(((String) value));
                }
            }
            if( values.containsKey("ClassClassfctnAuthGrp") ) {
                final Object value = values.remove("ClassClassfctnAuthGrp");
                if( (value == null) || (!value.equals(getClassClassfctnAuthGrp())) ) {
                    setClassClassfctnAuthGrp(((String) value));
                }
            }
        }
        // structured properties
        {
        }
        // navigation properties
        {
            if( (values).containsKey("to_Characteristic") ) {
                final Object value = (values).remove("to_Characteristic");
                if( value instanceof Map ) {
                    if( toCharacteristic == null ) {
                        toCharacteristic = new MaintPlanClfnClassChar();
                    }
                    @SuppressWarnings( "unchecked" )
                    final Map<String, Object> inputMap = ((Map<String, Object>) value);
                    toCharacteristic.fromMap(inputMap);
                }
            }
            if( (values).containsKey("to_MaintPlanClass") ) {
                final Object value = (values).remove("to_MaintPlanClass");
                if( value instanceof Map ) {
                    if( toMaintPlanClass == null ) {
                        toMaintPlanClass = new MaintPlanClfnClass();
                    }
                    @SuppressWarnings( "unchecked" )
                    final Map<String, Object> inputMap = ((Map<String, Object>) value);
                    toMaintPlanClass.fromMap(inputMap);
                }
            }
        }
        super.fromMap(values);
    }

    /**
     * Use with available fluent helpers to apply an extension field to query operations.
     *
     * @param fieldName
     *            The name of the extension field as returned by the OData service.
     * @param <T>
     *            The type of the extension field when performing value comparisons.
     * @param fieldType
     *            The Java type to use for the extension field when performing value comparisons.
     * @return A representation of an extension field from this entity.
     */
    @Nonnull
    public static <
        T> MaintPlanClfnCharValueField<T> field( @Nonnull final String fieldName, @Nonnull final Class<T> fieldType )
    {
        return new MaintPlanClfnCharValueField<T>(fieldName);
    }

    /**
     * Use with available fluent helpers to apply an extension field to query operations.
     *
     * @param typeConverter
     *            A TypeConverter<T, DomainT> instance whose first generic type matches the Java type of the field
     * @param fieldName
     *            The name of the extension field as returned by the OData service.
     * @param <T>
     *            The type of the extension field when performing value comparisons.
     * @param <DomainT>
     *            The type of the extension field as returned by the OData service.
     * @return A representation of an extension field from this entity, holding a reference to the given TypeConverter.
     */
    @Nonnull
    public static <T, DomainT> MaintPlanClfnCharValueField<T> field(
        @Nonnull final String fieldName,
        @Nonnull final TypeConverter<T, DomainT> typeConverter )
    {
        return new MaintPlanClfnCharValueField<T>(fieldName, typeConverter);
    }

    @Override
    @Nullable
    public HttpDestinationProperties getDestinationForFetch()
    {
        return super.getDestinationForFetch();
    }

    @Override
    protected void setServicePathForFetch( @Nullable final String servicePathForFetch )
    {
        super.setServicePathForFetch(servicePathForFetch);
    }

    @Override
    public
        void
        attachToService( @Nullable final String servicePath, @Nonnull final HttpDestinationProperties destination )
    {
        super.attachToService(servicePath, destination);
    }

    @Override
    @SuppressWarnings( "deprecation" )
    protected String getDefaultServicePath()
    {
        return (com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.MaintenancePlanService.DEFAULT_SERVICE_PATH);
    }

    @Nonnull
    @Override
    protected Map<String, Object> toMapOfNavigationProperties()
    {
        final Map<String, Object> values = super.toMapOfNavigationProperties();
        if( toCharacteristic != null ) {
            (values).put("to_Characteristic", toCharacteristic);
        }
        if( toMaintPlanClass != null ) {
            (values).put("to_MaintPlanClass", toMaintPlanClass);
        }
        return values;
    }

    /**
     * Fetches the <b>MaintPlanClfnClassChar</b> entity (one to one) associated with this entity. This corresponds to
     * the OData navigation property <b>to_Characteristic</b>.
     * <p>
     * Please note: This method will not cache or persist the query results.
     *
     * @return The single associated <b>MaintPlanClfnClassChar</b> entity, or {@code null} if an entity is not
     *         associated.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public MaintPlanClfnClassChar fetchCharacteristic()
    {
        return fetchFieldAsSingle("to_Characteristic", MaintPlanClfnClassChar.class);
    }

    /**
     * Retrieval of associated <b>MaintPlanClfnClassChar</b> entity (one to one). This corresponds to the OData
     * navigation property <b>to_Characteristic</b>.
     * <p>
     * If the navigation property <b>to_Characteristic</b> of a queried <b>MaintPlanClfnCharValue</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @return List of associated <b>MaintPlanClfnClassChar</b> entity.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public MaintPlanClfnClassChar getCharacteristicOrFetch()
    {
        if( toCharacteristic == null ) {
            toCharacteristic = fetchCharacteristic();
        }
        return toCharacteristic;
    }

    /**
     * Retrieval of associated <b>MaintPlanClfnClassChar</b> entity (one to one). This corresponds to the OData
     * navigation property <b>to_Characteristic</b>.
     * <p>
     * If the navigation property for an entity <b>MaintPlanClfnCharValue</b> has not been resolved yet, this method
     * will <b>not query</b> further information. Instead its <code>Option</code> result state will be
     * <code>empty</code>.
     *
     * @return If the information for navigation property <b>to_Characteristic</b> is already loaded, the result will
     *         contain the <b>MaintPlanClfnClassChar</b> entity. If not, an <code>Option</code> with result state
     *         <code>empty</code> is returned.
     */
    @Nonnull
    public Option<MaintPlanClfnClassChar> getCharacteristicIfPresent()
    {
        return Option.of(toCharacteristic);
    }

    /**
     * Overwrites the associated <b>MaintPlanClfnClassChar</b> entity for the loaded navigation property
     * <b>to_Characteristic</b>.
     *
     * @param value
     *            New <b>MaintPlanClfnClassChar</b> entity.
     */
    public void setCharacteristic( final MaintPlanClfnClassChar value )
    {
        toCharacteristic = value;
    }

    /**
     * Fetches the <b>MaintPlanClfnClass</b> entity (one to one) associated with this entity. This corresponds to the
     * OData navigation property <b>to_MaintPlanClass</b>.
     * <p>
     * Please note: This method will not cache or persist the query results.
     *
     * @return The single associated <b>MaintPlanClfnClass</b> entity, or {@code null} if an entity is not associated.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public MaintPlanClfnClass fetchMaintPlanClass()
    {
        return fetchFieldAsSingle("to_MaintPlanClass", MaintPlanClfnClass.class);
    }

    /**
     * Retrieval of associated <b>MaintPlanClfnClass</b> entity (one to one). This corresponds to the OData navigation
     * property <b>to_MaintPlanClass</b>.
     * <p>
     * If the navigation property <b>to_MaintPlanClass</b> of a queried <b>MaintPlanClfnCharValue</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @return List of associated <b>MaintPlanClfnClass</b> entity.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public MaintPlanClfnClass getMaintPlanClassOrFetch()
    {
        if( toMaintPlanClass == null ) {
            toMaintPlanClass = fetchMaintPlanClass();
        }
        return toMaintPlanClass;
    }

    /**
     * Retrieval of associated <b>MaintPlanClfnClass</b> entity (one to one). This corresponds to the OData navigation
     * property <b>to_MaintPlanClass</b>.
     * <p>
     * If the navigation property for an entity <b>MaintPlanClfnCharValue</b> has not been resolved yet, this method
     * will <b>not query</b> further information. Instead its <code>Option</code> result state will be
     * <code>empty</code>.
     *
     * @return If the information for navigation property <b>to_MaintPlanClass</b> is already loaded, the result will
     *         contain the <b>MaintPlanClfnClass</b> entity. If not, an <code>Option</code> with result state
     *         <code>empty</code> is returned.
     */
    @Nonnull
    public Option<MaintPlanClfnClass> getMaintPlanClassIfPresent()
    {
        return Option.of(toMaintPlanClass);
    }

    /**
     * Overwrites the associated <b>MaintPlanClfnClass</b> entity for the loaded navigation property
     * <b>to_MaintPlanClass</b>.
     *
     * @param value
     *            New <b>MaintPlanClfnClass</b> entity.
     */
    public void setMaintPlanClass( final MaintPlanClfnClass value )
    {
        toMaintPlanClass = value;
    }

    /**
     * Helper class to allow for fluent creation of MaintPlanClfnCharValue instances.
     *
     */
    public final static class MaintPlanClfnCharValueBuilder
    {

        private MaintPlanClfnClassChar toCharacteristic;
        private String characteristic = null;
        private MaintPlanClfnClass toMaintPlanClass;

        private MaintPlanClfnCharValue.MaintPlanClfnCharValueBuilder toCharacteristic(
            final MaintPlanClfnClassChar value )
        {
            toCharacteristic = value;
            return this;
        }

        /**
         * Navigation property <b>to_Characteristic</b> for <b>MaintPlanClfnCharValue</b> to single
         * <b>MaintPlanClfnClassChar</b>.
         *
         * @param value
         *            The MaintPlanClfnClassChar to build this MaintPlanClfnCharValue with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public MaintPlanClfnCharValue.MaintPlanClfnCharValueBuilder characteristic( final MaintPlanClfnClassChar value )
        {
            return toCharacteristic(value);
        }

        /**
         * Constraints: Not nullable, Maximum length: 30
         * <p>
         * Original property name from the Odata EDM: <b>Characteristic</b>
         * </p>
         *
         * @param value
         *            The characteristic to build this MaintPlanClfnCharValue with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public MaintPlanClfnCharValue.MaintPlanClfnCharValueBuilder characteristic( final String value )
        {
            characteristic = value;
            return this;
        }

        private MaintPlanClfnCharValue.MaintPlanClfnCharValueBuilder toMaintPlanClass( final MaintPlanClfnClass value )
        {
            toMaintPlanClass = value;
            return this;
        }

        /**
         * Navigation property <b>to_MaintPlanClass</b> for <b>MaintPlanClfnCharValue</b> to single
         * <b>MaintPlanClfnClass</b>.
         *
         * @param value
         *            The MaintPlanClfnClass to build this MaintPlanClfnCharValue with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public MaintPlanClfnCharValue.MaintPlanClfnCharValueBuilder maintPlanClass( final MaintPlanClfnClass value )
        {
            return toMaintPlanClass(value);
        }

    }

}
