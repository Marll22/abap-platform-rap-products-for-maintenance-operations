/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.sap.cloud.sdk.cloudplatform.connectivity.HttpDestinationProperties;
import com.sap.cloud.sdk.datamodel.odata.client.exception.ODataException;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmEntity;
import com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.ODataField;
import com.sap.cloud.sdk.s4hana.datamodel.odata.annotation.Key;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.field.FunctionalLocationClassField;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.link.FunctionalLocationClassLink;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.link.FunctionalLocationClassOneToOneLink;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.selectable.FunctionalLocationClassSelectable;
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
 * Functional Location Class
 * <p>
 * </p>
 * <p>
 * Original entity name from the Odata EDM: <b>FunctionalLocationClassType</b>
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
public class FunctionalLocationClass extends VdmEntity<FunctionalLocationClass>
{

    /**
     * Selector for all available fields of FunctionalLocationClass.
     *
     */
    public final static FunctionalLocationClassSelectable ALL_FIELDS = () -> "*";
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 90
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocation</b>
     * </p>
     *
     * @return Key of Object to be Classified
     */
    @Key
    @SerializedName( "FunctionalLocation" )
    @JsonProperty( "FunctionalLocation" )
    @Nullable
    @ODataField( odataName = "FunctionalLocation" )
    private String functionalLocation;
    /**
     * Use with available fluent helpers to apply the <b>FunctionalLocation</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> FUNCTIONAL_LOCATION =
        new FunctionalLocationClassField<String>("FunctionalLocation");
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>ClassInternalID</b>
     * </p>
     *
     * @return Internal Class Number
     */
    @Key
    @SerializedName( "ClassInternalID" )
    @JsonProperty( "ClassInternalID" )
    @Nullable
    @ODataField( odataName = "ClassInternalID" )
    private String classInternalID;
    /**
     * Use with available fluent helpers to apply the <b>ClassInternalID</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> CLASS_INTERNAL_ID =
        new FunctionalLocationClassField<String>("ClassInternalID");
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
    public final static FunctionalLocationClassField<String> CLASS_TYPE =
        new FunctionalLocationClassField<String>("ClassType");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationLabelName</b>
     * </p>
     *
     * @return Functional Location Label
     */
    @SerializedName( "FunctionalLocationLabelName" )
    @JsonProperty( "FunctionalLocationLabelName" )
    @Nullable
    @ODataField( odataName = "FunctionalLocationLabelName" )
    private String functionalLocationLabelName;
    /**
     * Use with available fluent helpers to apply the <b>FunctionalLocationLabelName</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> FUNCTIONAL_LOCATION_LABEL_NAME =
        new FunctionalLocationClassField<String>("FunctionalLocationLabelName");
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
    public final static FunctionalLocationClassField<LocalDateTime> KEY_DATE =
        new FunctionalLocationClassField<LocalDateTime>("KeyDate");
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
    public final static FunctionalLocationClassField<String> CLASS_PROPERTY =
        new FunctionalLocationClassField<String>("Class");
    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>ClfnStatus</b>
     * </p>
     *
     * @return Classification status
     */
    @SerializedName( "ClfnStatus" )
    @JsonProperty( "ClfnStatus" )
    @Nullable
    @ODataField( odataName = "ClfnStatus" )
    private String clfnStatus;
    /**
     * Use with available fluent helpers to apply the <b>ClfnStatus</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> CLFN_STATUS =
        new FunctionalLocationClassField<String>("ClfnStatus");
    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>ClassPositionNumber</b>
     * </p>
     *
     * @return Sort position
     */
    @SerializedName( "ClassPositionNumber" )
    @JsonProperty( "ClassPositionNumber" )
    @Nullable
    @ODataField( odataName = "ClassPositionNumber" )
    private Short classPositionNumber;
    /**
     * Use with available fluent helpers to apply the <b>ClassPositionNumber</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<Short> CLASS_POSITION_NUMBER =
        new FunctionalLocationClassField<Short>("ClassPositionNumber");
    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>ClassIsStandardClass</b>
     * </p>
     *
     * @return Indicator: Standard Class
     */
    @SerializedName( "ClassIsStandardClass" )
    @JsonProperty( "ClassIsStandardClass" )
    @Nullable
    @ODataField( odataName = "ClassIsStandardClass" )
    private String classIsStandardClass;
    /**
     * Use with available fluent helpers to apply the <b>ClassIsStandardClass</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> CLASS_IS_STANDARD_CLASS =
        new FunctionalLocationClassField<String>("ClassIsStandardClass");
    /**
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>ClfnObjectInternalID</b>
     * </p>
     *
     * @return Configuration (internal object number)
     */
    @SerializedName( "ClfnObjectInternalID" )
    @JsonProperty( "ClfnObjectInternalID" )
    @Nullable
    @ODataField( odataName = "ClfnObjectInternalID" )
    private String clfnObjectInternalID;
    /**
     * Use with available fluent helpers to apply the <b>ClfnObjectInternalID</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<String> CLFN_OBJECT_INTERNAL_ID =
        new FunctionalLocationClassField<String>("ClfnObjectInternalID");
    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>ValidityEndDate</b>
     * </p>
     *
     * @return Valid-to date
     */
    @SerializedName( "ValidityEndDate" )
    @JsonProperty( "ValidityEndDate" )
    @Nullable
    @JsonSerialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeSerializer.class )
    @JsonDeserialize( using = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.JacksonLocalDateTimeDeserializer.class )
    @JsonAdapter( com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeAdapter.class )
    @ODataField(
        odataName = "ValidityEndDate",
        converter = com.sap.cloud.sdk.s4hana.datamodel.odata.adapter.LocalDateTimeCalendarConverter.class )
    private LocalDateTime validityEndDate;
    /**
     * Use with available fluent helpers to apply the <b>ValidityEndDate</b> field to query operations.
     *
     */
    public final static FunctionalLocationClassField<LocalDateTime> VALIDITY_END_DATE =
        new FunctionalLocationClassField<LocalDateTime>("ValidityEndDate");
    /**
     * Navigation property <b>to_Characteristic</b> for <b>FunctionalLocationClass</b> to multiple
     * <b>Characteristic</b>.
     *
     */
    @SerializedName( "to_Characteristic" )
    @JsonProperty( "to_Characteristic" )
    @ODataField( odataName = "to_Characteristic" )
    @Getter( AccessLevel.NONE )
    @Setter( AccessLevel.NONE )
    private List<Characteristic> toCharacteristic;
    /**
     * Navigation property <b>to_FunctionalLocation</b> for <b>FunctionalLocationClass</b> to single
     * <b>FunctionalLocation</b>.
     *
     */
    @SerializedName( "to_FunctionalLocation" )
    @JsonProperty( "to_FunctionalLocation" )
    @ODataField( odataName = "to_FunctionalLocation" )
    @Nullable
    @Getter( AccessLevel.NONE )
    @Setter( AccessLevel.NONE )
    private FunctionalLocation toFunctionalLocation;
    /**
     * Use with available fluent helpers to apply the <b>to_Characteristic</b> navigation property to query operations.
     *
     */
    public final static FunctionalLocationClassLink<Characteristic> TO_CHARACTERISTIC =
        new FunctionalLocationClassLink<Characteristic>("to_Characteristic");
    /**
     * Use with available fluent helpers to apply the <b>to_FunctionalLocation</b> navigation property to query
     * operations.
     *
     */
    public final static FunctionalLocationClassOneToOneLink<FunctionalLocation> TO_FUNCTIONAL_LOCATION =
        new FunctionalLocationClassOneToOneLink<FunctionalLocation>("to_FunctionalLocation");

    @Nonnull
    @Override
    public Class<FunctionalLocationClass> getType()
    {
        return FunctionalLocationClass.class;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 90
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocation</b>
     * </p>
     *
     * @param functionalLocation
     *            Key of Object to be Classified
     */
    public void setFunctionalLocation( @Nullable final String functionalLocation )
    {
        rememberChangedField("FunctionalLocation", this.functionalLocation);
        this.functionalLocation = functionalLocation;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 10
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
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationLabelName</b>
     * </p>
     *
     * @param functionalLocationLabelName
     *            Functional Location Label
     */
    public void setFunctionalLocationLabelName( @Nullable final String functionalLocationLabelName )
    {
        rememberChangedField("FunctionalLocationLabelName", this.functionalLocationLabelName);
        this.functionalLocationLabelName = functionalLocationLabelName;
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
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>ClfnStatus</b>
     * </p>
     *
     * @param clfnStatus
     *            Classification status
     */
    public void setClfnStatus( @Nullable final String clfnStatus )
    {
        rememberChangedField("ClfnStatus", this.clfnStatus);
        this.clfnStatus = clfnStatus;
    }

    /**
     * Constraints: none
     * <p>
     * Original property name from the Odata EDM: <b>ClassPositionNumber</b>
     * </p>
     *
     * @param classPositionNumber
     *            Sort position
     */
    public void setClassPositionNumber( @Nullable final Short classPositionNumber )
    {
        rememberChangedField("ClassPositionNumber", this.classPositionNumber);
        this.classPositionNumber = classPositionNumber;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>ClassIsStandardClass</b>
     * </p>
     *
     * @param classIsStandardClass
     *            Indicator: Standard Class
     */
    public void setClassIsStandardClass( @Nullable final String classIsStandardClass )
    {
        rememberChangedField("ClassIsStandardClass", this.classIsStandardClass);
        this.classIsStandardClass = classIsStandardClass;
    }

    /**
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>ClfnObjectInternalID</b>
     * </p>
     *
     * @param clfnObjectInternalID
     *            Configuration (internal object number)
     */
    public void setClfnObjectInternalID( @Nullable final String clfnObjectInternalID )
    {
        rememberChangedField("ClfnObjectInternalID", this.clfnObjectInternalID);
        this.clfnObjectInternalID = clfnObjectInternalID;
    }

    /**
     * Constraints: Not nullable, Precision: 0
     * <p>
     * Original property name from the Odata EDM: <b>ValidityEndDate</b>
     * </p>
     *
     * @param validityEndDate
     *            Valid-to date
     */
    public void setValidityEndDate( @Nullable final LocalDateTime validityEndDate )
    {
        rememberChangedField("ValidityEndDate", this.validityEndDate);
        this.validityEndDate = validityEndDate;
    }

    @Override
    protected String getEntityCollection()
    {
        return "FunctionalLocationClass";
    }

    @Nonnull
    @Override
    protected Map<String, Object> getKey()
    {
        final Map<String, Object> result = Maps.newHashMap();
        result.put("FunctionalLocation", getFunctionalLocation());
        result.put("ClassInternalID", getClassInternalID());
        result.put("ClassType", getClassType());
        return result;
    }

    @Nonnull
    @Override
    protected Map<String, Object> toMapOfFields()
    {
        final Map<String, Object> values = super.toMapOfFields();
        values.put("FunctionalLocation", getFunctionalLocation());
        values.put("ClassInternalID", getClassInternalID());
        values.put("ClassType", getClassType());
        values.put("FunctionalLocationLabelName", getFunctionalLocationLabelName());
        values.put("KeyDate", getKeyDate());
        values.put("Class", getClassProperty());
        values.put("ClfnStatus", getClfnStatus());
        values.put("ClassPositionNumber", getClassPositionNumber());
        values.put("ClassIsStandardClass", getClassIsStandardClass());
        values.put("ClfnObjectInternalID", getClfnObjectInternalID());
        values.put("ValidityEndDate", getValidityEndDate());
        return values;
    }

    @Override
    protected void fromMap( final Map<String, Object> inputValues )
    {
        final Map<String, Object> values = Maps.newHashMap(inputValues);
        // simple properties
        {
            if( values.containsKey("FunctionalLocation") ) {
                final Object value = values.remove("FunctionalLocation");
                if( (value == null) || (!value.equals(getFunctionalLocation())) ) {
                    setFunctionalLocation(((String) value));
                }
            }
            if( values.containsKey("ClassInternalID") ) {
                final Object value = values.remove("ClassInternalID");
                if( (value == null) || (!value.equals(getClassInternalID())) ) {
                    setClassInternalID(((String) value));
                }
            }
            if( values.containsKey("ClassType") ) {
                final Object value = values.remove("ClassType");
                if( (value == null) || (!value.equals(getClassType())) ) {
                    setClassType(((String) value));
                }
            }
            if( values.containsKey("FunctionalLocationLabelName") ) {
                final Object value = values.remove("FunctionalLocationLabelName");
                if( (value == null) || (!value.equals(getFunctionalLocationLabelName())) ) {
                    setFunctionalLocationLabelName(((String) value));
                }
            }
            if( values.containsKey("KeyDate") ) {
                final Object value = values.remove("KeyDate");
                if( (value == null) || (!value.equals(getKeyDate())) ) {
                    setKeyDate(((LocalDateTime) value));
                }
            }
            if( values.containsKey("Class") ) {
                final Object value = values.remove("Class");
                if( (value == null) || (!value.equals(getClassProperty())) ) {
                    setClassProperty(((String) value));
                }
            }
            if( values.containsKey("ClfnStatus") ) {
                final Object value = values.remove("ClfnStatus");
                if( (value == null) || (!value.equals(getClfnStatus())) ) {
                    setClfnStatus(((String) value));
                }
            }
            if( values.containsKey("ClassPositionNumber") ) {
                final Object value = values.remove("ClassPositionNumber");
                if( (value == null) || (!value.equals(getClassPositionNumber())) ) {
                    setClassPositionNumber(((Short) value));
                }
            }
            if( values.containsKey("ClassIsStandardClass") ) {
                final Object value = values.remove("ClassIsStandardClass");
                if( (value == null) || (!value.equals(getClassIsStandardClass())) ) {
                    setClassIsStandardClass(((String) value));
                }
            }
            if( values.containsKey("ClfnObjectInternalID") ) {
                final Object value = values.remove("ClfnObjectInternalID");
                if( (value == null) || (!value.equals(getClfnObjectInternalID())) ) {
                    setClfnObjectInternalID(((String) value));
                }
            }
            if( values.containsKey("ValidityEndDate") ) {
                final Object value = values.remove("ValidityEndDate");
                if( (value == null) || (!value.equals(getValidityEndDate())) ) {
                    setValidityEndDate(((LocalDateTime) value));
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
                if( value instanceof Iterable ) {
                    if( toCharacteristic == null ) {
                        toCharacteristic = Lists.newArrayList();
                    } else {
                        toCharacteristic = Lists.newArrayList(toCharacteristic);
                    }
                    int i = 0;
                    for( Object item : ((Iterable<?>) value) ) {
                        if( !(item instanceof Map) ) {
                            continue;
                        }
                        Characteristic entity;
                        if( toCharacteristic.size() > i ) {
                            entity = toCharacteristic.get(i);
                        } else {
                            entity = new Characteristic();
                            toCharacteristic.add(entity);
                        }
                        i = (i + 1);
                        @SuppressWarnings( "unchecked" )
                        final Map<String, Object> inputMap = ((Map<String, Object>) item);
                        entity.fromMap(inputMap);
                    }
                }
            }
            if( (values).containsKey("to_FunctionalLocation") ) {
                final Object value = (values).remove("to_FunctionalLocation");
                if( value instanceof Map ) {
                    if( toFunctionalLocation == null ) {
                        toFunctionalLocation = new FunctionalLocation();
                    }
                    @SuppressWarnings( "unchecked" )
                    final Map<String, Object> inputMap = ((Map<String, Object>) value);
                    toFunctionalLocation.fromMap(inputMap);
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
        T> FunctionalLocationClassField<T> field( @Nonnull final String fieldName, @Nonnull final Class<T> fieldType )
    {
        return new FunctionalLocationClassField<T>(fieldName);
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
    public static <T, DomainT> FunctionalLocationClassField<T> field(
        @Nonnull final String fieldName,
        @Nonnull final TypeConverter<T, DomainT> typeConverter )
    {
        return new FunctionalLocationClassField<T>(fieldName, typeConverter);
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
        return (com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.services.FunctionalLocationService.DEFAULT_SERVICE_PATH);
    }

    @Nonnull
    @Override
    protected Map<String, Object> toMapOfNavigationProperties()
    {
        final Map<String, Object> values = super.toMapOfNavigationProperties();
        if( toCharacteristic != null ) {
            (values).put("to_Characteristic", toCharacteristic);
        }
        if( toFunctionalLocation != null ) {
            (values).put("to_FunctionalLocation", toFunctionalLocation);
        }
        return values;
    }

    /**
     * Fetches the <b>Characteristic</b> entities (one to many) associated with this entity. This corresponds to the
     * OData navigation property <b>to_Characteristic</b>.
     * <p>
     * Please note: This method will not cache or persist the query results.
     *
     * @return List containing one or more associated <b>Characteristic</b> entities. If no entities are associated then
     *         an empty list is returned.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nonnull
    public List<Characteristic> fetchCharacteristic()
    {
        return fetchFieldAsList("to_Characteristic", Characteristic.class);
    }

    /**
     * Retrieval of associated <b>Characteristic</b> entities (one to many). This corresponds to the OData navigation
     * property <b>to_Characteristic</b>.
     * <p>
     * If the navigation property <b>to_Characteristic</b> of a queried <b>FunctionalLocationClass</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @return List of associated <b>Characteristic</b> entities.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nonnull
    public List<Characteristic> getCharacteristicOrFetch()
    {
        if( toCharacteristic == null ) {
            toCharacteristic = fetchCharacteristic();
        }
        return toCharacteristic;
    }

    /**
     * Retrieval of associated <b>Characteristic</b> entities (one to many). This corresponds to the OData navigation
     * property <b>to_Characteristic</b>.
     * <p>
     * If the navigation property for an entity <b>FunctionalLocationClass</b> has not been resolved yet, this method
     * will <b>not query</b> further information. Instead its <code>Option</code> result state will be
     * <code>empty</code>.
     *
     * @return If the information for navigation property <b>to_Characteristic</b> is already loaded, the result will
     *         contain the <b>Characteristic</b> entities. If not, an <code>Option</code> with result state
     *         <code>empty</code> is returned.
     */
    @Nonnull
    public Option<List<Characteristic>> getCharacteristicIfPresent()
    {
        return Option.of(toCharacteristic);
    }

    /**
     * Overwrites the list of associated <b>Characteristic</b> entities for the loaded navigation property
     * <b>to_Characteristic</b>.
     * <p>
     * If the navigation property <b>to_Characteristic</b> of a queried <b>FunctionalLocationClass</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @param value
     *            List of <b>Characteristic</b> entities.
     */
    public void setCharacteristic( @Nonnull final List<Characteristic> value )
    {
        if( toCharacteristic == null ) {
            toCharacteristic = Lists.newArrayList();
        }
        toCharacteristic.clear();
        toCharacteristic.addAll(value);
    }

    /**
     * Adds elements to the list of associated <b>Characteristic</b> entities. This corresponds to the OData navigation
     * property <b>to_Characteristic</b>.
     * <p>
     * If the navigation property <b>to_Characteristic</b> of a queried <b>FunctionalLocationClass</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @param entity
     *            Array of <b>Characteristic</b> entities.
     */
    public void addCharacteristic( Characteristic... entity )
    {
        if( toCharacteristic == null ) {
            toCharacteristic = Lists.newArrayList();
        }
        toCharacteristic.addAll(Lists.newArrayList(entity));
    }

    /**
     * Fetches the <b>FunctionalLocation</b> entity (one to one) associated with this entity. This corresponds to the
     * OData navigation property <b>to_FunctionalLocation</b>.
     * <p>
     * Please note: This method will not cache or persist the query results.
     *
     * @return The single associated <b>FunctionalLocation</b> entity, or {@code null} if an entity is not associated.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public FunctionalLocation fetchFunctionalLocation()
    {
        return fetchFieldAsSingle("to_FunctionalLocation", FunctionalLocation.class);
    }

    /**
     * Retrieval of associated <b>FunctionalLocation</b> entity (one to one). This corresponds to the OData navigation
     * property <b>to_FunctionalLocation</b>.
     * <p>
     * If the navigation property <b>to_FunctionalLocation</b> of a queried <b>FunctionalLocationClass</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @return List of associated <b>FunctionalLocation</b> entity.
     * @throws ODataException
     *             If the entity is unmanaged, i.e. it has not been retrieved using the OData VDM's services and
     *             therefore has no ERP configuration context assigned. An entity is managed if it has been either
     *             retrieved using the VDM's services or returned from the VDM's services as the result of a CREATE or
     *             UPDATE call.
     */
    @Nullable
    public FunctionalLocation getFunctionalLocationOrFetch()
    {
        if( toFunctionalLocation == null ) {
            toFunctionalLocation = fetchFunctionalLocation();
        }
        return toFunctionalLocation;
    }

    /**
     * Retrieval of associated <b>FunctionalLocation</b> entity (one to one). This corresponds to the OData navigation
     * property <b>to_FunctionalLocation</b>.
     * <p>
     * If the navigation property for an entity <b>FunctionalLocationClass</b> has not been resolved yet, this method
     * will <b>not query</b> further information. Instead its <code>Option</code> result state will be
     * <code>empty</code>.
     *
     * @return If the information for navigation property <b>to_FunctionalLocation</b> is already loaded, the result
     *         will contain the <b>FunctionalLocation</b> entity. If not, an <code>Option</code> with result state
     *         <code>empty</code> is returned.
     */
    @Nonnull
    public Option<FunctionalLocation> getFunctionalLocationIfPresent()
    {
        return Option.of(toFunctionalLocation);
    }

    /**
     * Overwrites the associated <b>FunctionalLocation</b> entity for the loaded navigation property
     * <b>to_FunctionalLocation</b>.
     *
     * @param value
     *            New <b>FunctionalLocation</b> entity.
     */
    public void setFunctionalLocation( final FunctionalLocation value )
    {
        toFunctionalLocation = value;
    }

    /**
     * Helper class to allow for fluent creation of FunctionalLocationClass instances.
     *
     */
    public final static class FunctionalLocationClassBuilder
    {

        private List<Characteristic> toCharacteristic = Lists.newArrayList();
        private FunctionalLocation toFunctionalLocation;
        private String functionalLocation = null;

        private FunctionalLocationClass.FunctionalLocationClassBuilder toCharacteristic(
            final List<Characteristic> value )
        {
            toCharacteristic.addAll(value);
            return this;
        }

        /**
         * Navigation property <b>to_Characteristic</b> for <b>FunctionalLocationClass</b> to multiple
         * <b>Characteristic</b>.
         *
         * @param value
         *            The Characteristics to build this FunctionalLocationClass with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public FunctionalLocationClass.FunctionalLocationClassBuilder characteristic( Characteristic... value )
        {
            return toCharacteristic(Lists.newArrayList(value));
        }

        private FunctionalLocationClass.FunctionalLocationClassBuilder toFunctionalLocation(
            final FunctionalLocation value )
        {
            toFunctionalLocation = value;
            return this;
        }

        /**
         * Navigation property <b>to_FunctionalLocation</b> for <b>FunctionalLocationClass</b> to single
         * <b>FunctionalLocation</b>.
         *
         * @param value
         *            The FunctionalLocation to build this FunctionalLocationClass with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public FunctionalLocationClass.FunctionalLocationClassBuilder functionalLocation(
            final FunctionalLocation value )
        {
            return toFunctionalLocation(value);
        }

        /**
         * (Key Field) Constraints: Not nullable, Maximum length: 90
         * <p>
         * Original property name from the Odata EDM: <b>FunctionalLocation</b>
         * </p>
         *
         * @param value
         *            The functionalLocation to build this FunctionalLocationClass with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public FunctionalLocationClass.FunctionalLocationClassBuilder functionalLocation( final String value )
        {
            functionalLocation = value;
            return this;
        }

    }

}
