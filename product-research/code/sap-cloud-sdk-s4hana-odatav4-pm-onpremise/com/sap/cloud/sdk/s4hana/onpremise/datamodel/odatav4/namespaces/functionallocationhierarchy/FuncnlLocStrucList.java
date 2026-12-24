/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.functionallocationhierarchy;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.annotations.JsonAdapter;
import com.sap.cloud.sdk.datamodel.odata.client.request.ODataEntityKey;
import com.sap.cloud.sdk.datamodel.odatav4.core.SimpleProperty;
import com.sap.cloud.sdk.datamodel.odatav4.core.VdmEntity;
import com.sap.cloud.sdk.datamodel.odatav4.core.VdmEntitySet;
import com.sap.cloud.sdk.result.ElementName;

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
 * Functional Location Structure List
 * <p>
 * </p>
 * <p>
 * Original entity name from the Odata EDM: <b>FuncnlLocStrucList_Type</b>
 * </p>
 *
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString( doNotUseGetters = true, callSuper = true )
@EqualsAndHashCode( doNotUseGetters = true, callSuper = true )
@JsonAdapter( com.sap.cloud.sdk.datamodel.odatav4.adapter.GsonVdmAdapterFactory.class )
@JsonSerialize( using = com.sap.cloud.sdk.datamodel.odatav4.adapter.JacksonVdmObjectSerializer.class )
@JsonDeserialize( using = com.sap.cloud.sdk.datamodel.odatav4.adapter.JacksonVdmObjectDeserializer.class )
public class FuncnlLocStrucList extends VdmEntity<FuncnlLocStrucList> implements VdmEntitySet
{

    @Getter
    private final java.lang.String odataType =
        "com.sap.gateway.srvd_a2x.api_funcnlloc_struclist.v0001.FuncnlLocStrucList_Type";
    /**
     * Selector for all available fields of FuncnlLocStrucList.
     *
     */
    public final static SimpleProperty<FuncnlLocStrucList> ALL_FIELDS = all();
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocation</b>
     * </p>
     *
     * @return Functional location
     */
    @Nullable
    @ElementName( "FunctionalLocation" )
    private java.lang.String functionalLocation;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCTIONAL_LOCATION =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocation");
    /**
     * Constraints: Nullable
     * <p>
     * Original property name from the Odata EDM: <b>ValidityStartDate</b>
     * </p>
     *
     * @return Valid-From Date
     */
    @Nullable
    @ElementName( "ValidityStartDate" )
    private LocalDate validityStartDate;
    public final static SimpleProperty.Date<FuncnlLocStrucList> VALIDITY_START_DATE =
        new SimpleProperty.Date<FuncnlLocStrucList>(FuncnlLocStrucList.class, "ValidityStartDate");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationName</b>
     * </p>
     *
     * @return Description of functional location
     */
    @Nullable
    @ElementName( "FunctionalLocationName" )
    private java.lang.String functionalLocationName;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCTIONAL_LOCATION_NAME =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocationName");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationLabelName</b>
     * </p>
     *
     * @return Functional Location Label
     */
    @Nullable
    @ElementName( "FunctionalLocationLabelName" )
    private java.lang.String functionalLocationLabelName;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCTIONAL_LOCATION_LABEL_NAME =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocationLabelName");
    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFunctionalLocation</b>
     * </p>
     *
     * @return Functional location
     */
    @Nullable
    @ElementName( "SuperiorFunctionalLocation" )
    private java.lang.String superiorFunctionalLocation;
    public final static SimpleProperty.String<FuncnlLocStrucList> SUPERIOR_FUNCTIONAL_LOCATION =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "SuperiorFunctionalLocation");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFunctionalLocationName</b>
     * </p>
     *
     * @return Description of functional location
     */
    @Nullable
    @ElementName( "SuperiorFunctionalLocationName" )
    private java.lang.String superiorFunctionalLocationName;
    public final static SimpleProperty.String<FuncnlLocStrucList> SUPERIOR_FUNCTIONAL_LOCATION_NAME =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "SuperiorFunctionalLocationName");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFuncnlLocLabelName</b>
     * </p>
     *
     * @return Functional Location Label
     */
    @Nullable
    @ElementName( "SuperiorFuncnlLocLabelName" )
    private java.lang.String superiorFuncnlLocLabelName;
    public final static SimpleProperty.String<FuncnlLocStrucList> SUPERIOR_FUNCNL_LOC_LABEL_NAME =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "SuperiorFuncnlLocLabelName");
    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationCategory</b>
     * </p>
     *
     * @return Functional location category
     */
    @Nullable
    @ElementName( "FunctionalLocationCategory" )
    private java.lang.String functionalLocationCategory;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCTIONAL_LOCATION_CATEGORY =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocationCategory");
    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationCategoryDesc</b>
     * </p>
     *
     * @return Description of functional location category
     */
    @Nullable
    @ElementName( "FunctionalLocationCategoryDesc" )
    private java.lang.String functionalLocationCategoryDesc;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCTIONAL_LOCATION_CATEGORY_DESC =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocationCategoryDesc");
    /**
     * Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>TechnicalObjectType</b>
     * </p>
     *
     * @return Type of Technical Object
     */
    @Nullable
    @ElementName( "TechnicalObjectType" )
    private java.lang.String technicalObjectType;
    public final static SimpleProperty.String<FuncnlLocStrucList> TECHNICAL_OBJECT_TYPE =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "TechnicalObjectType");
    /**
     * Constraints: Not nullable, Maximum length: 20
     * <p>
     * Original property name from the Odata EDM: <b>TechnicalObjectTypeDesc</b>
     * </p>
     *
     * @return Text for Object Type
     */
    @Nullable
    @ElementName( "TechnicalObjectTypeDesc" )
    private java.lang.String technicalObjectTypeDesc;
    public final static SimpleProperty.String<FuncnlLocStrucList> TECHNICAL_OBJECT_TYPE_DESC =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "TechnicalObjectTypeDesc");
    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocPosInSuperiorTechObj</b>
     * </p>
     *
     * @return Position in superior technical object
     */
    @Nullable
    @ElementName( "FuncnlLocPosInSuperiorTechObj" )
    private java.lang.String funcnlLocPosInSuperiorTechObj;
    public final static SimpleProperty.String<FuncnlLocStrucList> FUNCNL_LOC_POS_IN_SUPERIOR_TECH_OBJ =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FuncnlLocPosInSuperiorTechObj");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>ConstructionMaterial</b>
     * </p>
     *
     * @return Construction type material of the object
     */
    @Nullable
    @ElementName( "ConstructionMaterial" )
    private java.lang.String constructionMaterial;
    public final static SimpleProperty.String<FuncnlLocStrucList> CONSTRUCTION_MATERIAL =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "ConstructionMaterial");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsMarkedForDeletion</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "FuncnlLocIsMarkedForDeletion" )
    private java.lang.Boolean funcnlLocIsMarkedForDeletion;
    public final static SimpleProperty.Boolean<FuncnlLocStrucList> FUNCNL_LOC_IS_MARKED_FOR_DELETION =
        new SimpleProperty.Boolean<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FuncnlLocIsMarkedForDeletion");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsDeleted</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "FuncnlLocIsDeleted" )
    private java.lang.Boolean funcnlLocIsDeleted;
    public final static SimpleProperty.Boolean<FuncnlLocStrucList> FUNCNL_LOC_IS_DELETED =
        new SimpleProperty.Boolean<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FuncnlLocIsDeleted");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationIsActive</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "FunctionalLocationIsActive" )
    private java.lang.Boolean functionalLocationIsActive;
    public final static SimpleProperty.Boolean<FuncnlLocStrucList> FUNCTIONAL_LOCATION_IS_ACTIVE =
        new SimpleProperty.Boolean<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FunctionalLocationIsActive");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsDeactivated</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "FuncnlLocIsDeactivated" )
    private java.lang.Boolean funcnlLocIsDeactivated;
    public final static SimpleProperty.Boolean<FuncnlLocStrucList> FUNCNL_LOC_IS_DEACTIVATED =
        new SimpleProperty.Boolean<FuncnlLocStrucList>(FuncnlLocStrucList.class, "FuncnlLocIsDeactivated");
    /**
     * Constraints: Not nullable, Maximum length: 1333
     * <p>
     * Original property name from the Odata EDM: <b>HierarchyNode</b>
     * </p>
     *
     * @return The hierarchyNode contained in this {@link VdmEntity}.
     */
    @Nullable
    @ElementName( "HierarchyNode" )
    private java.lang.String hierarchyNode;
    public final static SimpleProperty.String<FuncnlLocStrucList> HIERARCHY_NODE =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "HierarchyNode");
    /**
     * Constraints: Not nullable, Maximum length: 1333
     * <p>
     * Original property name from the Odata EDM: <b>HierarchyParentNode</b>
     * </p>
     *
     * @return The hierarchyParentNode contained in this {@link VdmEntity}.
     */
    @Nullable
    @ElementName( "HierarchyParentNode" )
    private java.lang.String hierarchyParentNode;
    public final static SimpleProperty.String<FuncnlLocStrucList> HIERARCHY_PARENT_NODE =
        new SimpleProperty.String<FuncnlLocStrucList>(FuncnlLocStrucList.class, "HierarchyParentNode");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>TechObjHierarchyLevel</b>
     * </p>
     *
     * @return The techObjHierarchyLevel contained in this {@link VdmEntity}.
     */
    @Nullable
    @ElementName( "TechObjHierarchyLevel" )
    private Integer techObjHierarchyLevel;
    public final static SimpleProperty.NumericInteger<FuncnlLocStrucList> TECH_OBJ_HIERARCHY_LEVEL =
        new SimpleProperty.NumericInteger<FuncnlLocStrucList>(FuncnlLocStrucList.class, "TechObjHierarchyLevel");
    /**
     * Navigation property <b>_FuncnlLocEquipStrucList</b> for <b>FuncnlLocStrucList</b> to multiple
     * <b>FuncnlLocEquipStrucList</b>.
     *
     */
    @ElementName( "_FuncnlLocEquipStrucList" )
    @Getter( AccessLevel.NONE )
    @Setter( AccessLevel.NONE )
    private List<FuncnlLocEquipStrucList> to_FuncnlLocEquipStrucList;
    /**
     * Use with available request builders to apply the <b>_FuncnlLocEquipStrucList</b> navigation property to query
     * operations.
     *
     */
    public final static com.sap.cloud.sdk.datamodel.odatav4.core.NavigationProperty.Collection<FuncnlLocStrucList, FuncnlLocEquipStrucList> TO__FUNCNL_LOC_EQUIP_STRUC_LIST =
        new com.sap.cloud.sdk.datamodel.odatav4.core.NavigationProperty.Collection<FuncnlLocStrucList, FuncnlLocEquipStrucList>(
            FuncnlLocStrucList.class,
            "_FuncnlLocEquipStrucList",
            FuncnlLocEquipStrucList.class);

    @Nonnull
    @Override
    public Class<FuncnlLocStrucList> getType()
    {
        return FuncnlLocStrucList.class;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocation</b>
     * </p>
     *
     * @param functionalLocation
     *            Functional location
     */
    public void setFunctionalLocation( @Nullable final java.lang.String functionalLocation )
    {
        rememberChangedField("FunctionalLocation", this.functionalLocation);
        this.functionalLocation = functionalLocation;
    }

    /**
     * Constraints: Nullable
     * <p>
     * Original property name from the Odata EDM: <b>ValidityStartDate</b>
     * </p>
     *
     * @param validityStartDate
     *            Valid-From Date
     */
    public void setValidityStartDate( @Nullable final LocalDate validityStartDate )
    {
        rememberChangedField("ValidityStartDate", this.validityStartDate);
        this.validityStartDate = validityStartDate;
    }

    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationName</b>
     * </p>
     *
     * @param functionalLocationName
     *            Description of functional location
     */
    public void setFunctionalLocationName( @Nullable final java.lang.String functionalLocationName )
    {
        rememberChangedField("FunctionalLocationName", this.functionalLocationName);
        this.functionalLocationName = functionalLocationName;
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
    public void setFunctionalLocationLabelName( @Nullable final java.lang.String functionalLocationLabelName )
    {
        rememberChangedField("FunctionalLocationLabelName", this.functionalLocationLabelName);
        this.functionalLocationLabelName = functionalLocationLabelName;
    }

    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFunctionalLocation</b>
     * </p>
     *
     * @param superiorFunctionalLocation
     *            Functional location
     */
    public void setSuperiorFunctionalLocation( @Nullable final java.lang.String superiorFunctionalLocation )
    {
        rememberChangedField("SuperiorFunctionalLocation", this.superiorFunctionalLocation);
        this.superiorFunctionalLocation = superiorFunctionalLocation;
    }

    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFunctionalLocationName</b>
     * </p>
     *
     * @param superiorFunctionalLocationName
     *            Description of functional location
     */
    public void setSuperiorFunctionalLocationName( @Nullable final java.lang.String superiorFunctionalLocationName )
    {
        rememberChangedField("SuperiorFunctionalLocationName", this.superiorFunctionalLocationName);
        this.superiorFunctionalLocationName = superiorFunctionalLocationName;
    }

    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>SuperiorFuncnlLocLabelName</b>
     * </p>
     *
     * @param superiorFuncnlLocLabelName
     *            Functional Location Label
     */
    public void setSuperiorFuncnlLocLabelName( @Nullable final java.lang.String superiorFuncnlLocLabelName )
    {
        rememberChangedField("SuperiorFuncnlLocLabelName", this.superiorFuncnlLocLabelName);
        this.superiorFuncnlLocLabelName = superiorFuncnlLocLabelName;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationCategory</b>
     * </p>
     *
     * @param functionalLocationCategory
     *            Functional location category
     */
    public void setFunctionalLocationCategory( @Nullable final java.lang.String functionalLocationCategory )
    {
        rememberChangedField("FunctionalLocationCategory", this.functionalLocationCategory);
        this.functionalLocationCategory = functionalLocationCategory;
    }

    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationCategoryDesc</b>
     * </p>
     *
     * @param functionalLocationCategoryDesc
     *            Description of functional location category
     */
    public void setFunctionalLocationCategoryDesc( @Nullable final java.lang.String functionalLocationCategoryDesc )
    {
        rememberChangedField("FunctionalLocationCategoryDesc", this.functionalLocationCategoryDesc);
        this.functionalLocationCategoryDesc = functionalLocationCategoryDesc;
    }

    /**
     * Constraints: Not nullable, Maximum length: 10
     * <p>
     * Original property name from the Odata EDM: <b>TechnicalObjectType</b>
     * </p>
     *
     * @param technicalObjectType
     *            Type of Technical Object
     */
    public void setTechnicalObjectType( @Nullable final java.lang.String technicalObjectType )
    {
        rememberChangedField("TechnicalObjectType", this.technicalObjectType);
        this.technicalObjectType = technicalObjectType;
    }

    /**
     * Constraints: Not nullable, Maximum length: 20
     * <p>
     * Original property name from the Odata EDM: <b>TechnicalObjectTypeDesc</b>
     * </p>
     *
     * @param technicalObjectTypeDesc
     *            Text for Object Type
     */
    public void setTechnicalObjectTypeDesc( @Nullable final java.lang.String technicalObjectTypeDesc )
    {
        rememberChangedField("TechnicalObjectTypeDesc", this.technicalObjectTypeDesc);
        this.technicalObjectTypeDesc = technicalObjectTypeDesc;
    }

    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocPosInSuperiorTechObj</b>
     * </p>
     *
     * @param funcnlLocPosInSuperiorTechObj
     *            Position in superior technical object
     */
    public void setFuncnlLocPosInSuperiorTechObj( @Nullable final java.lang.String funcnlLocPosInSuperiorTechObj )
    {
        rememberChangedField("FuncnlLocPosInSuperiorTechObj", this.funcnlLocPosInSuperiorTechObj);
        this.funcnlLocPosInSuperiorTechObj = funcnlLocPosInSuperiorTechObj;
    }

    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>ConstructionMaterial</b>
     * </p>
     *
     * @param constructionMaterial
     *            Construction type material of the object
     */
    public void setConstructionMaterial( @Nullable final java.lang.String constructionMaterial )
    {
        rememberChangedField("ConstructionMaterial", this.constructionMaterial);
        this.constructionMaterial = constructionMaterial;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsMarkedForDeletion</b>
     * </p>
     *
     * @param funcnlLocIsMarkedForDeletion
     *            Checkbox
     */
    public void setFuncnlLocIsMarkedForDeletion( @Nullable final java.lang.Boolean funcnlLocIsMarkedForDeletion )
    {
        rememberChangedField("FuncnlLocIsMarkedForDeletion", this.funcnlLocIsMarkedForDeletion);
        this.funcnlLocIsMarkedForDeletion = funcnlLocIsMarkedForDeletion;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsDeleted</b>
     * </p>
     *
     * @param funcnlLocIsDeleted
     *            Checkbox
     */
    public void setFuncnlLocIsDeleted( @Nullable final java.lang.Boolean funcnlLocIsDeleted )
    {
        rememberChangedField("FuncnlLocIsDeleted", this.funcnlLocIsDeleted);
        this.funcnlLocIsDeleted = funcnlLocIsDeleted;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocationIsActive</b>
     * </p>
     *
     * @param functionalLocationIsActive
     *            Checkbox
     */
    public void setFunctionalLocationIsActive( @Nullable final java.lang.Boolean functionalLocationIsActive )
    {
        rememberChangedField("FunctionalLocationIsActive", this.functionalLocationIsActive);
        this.functionalLocationIsActive = functionalLocationIsActive;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>FuncnlLocIsDeactivated</b>
     * </p>
     *
     * @param funcnlLocIsDeactivated
     *            Checkbox
     */
    public void setFuncnlLocIsDeactivated( @Nullable final java.lang.Boolean funcnlLocIsDeactivated )
    {
        rememberChangedField("FuncnlLocIsDeactivated", this.funcnlLocIsDeactivated);
        this.funcnlLocIsDeactivated = funcnlLocIsDeactivated;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1333
     * <p>
     * Original property name from the Odata EDM: <b>HierarchyNode</b>
     * </p>
     *
     * @param hierarchyNode
     *            The hierarchyNode to set.
     */
    public void setHierarchyNode( @Nullable final java.lang.String hierarchyNode )
    {
        rememberChangedField("HierarchyNode", this.hierarchyNode);
        this.hierarchyNode = hierarchyNode;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1333
     * <p>
     * Original property name from the Odata EDM: <b>HierarchyParentNode</b>
     * </p>
     *
     * @param hierarchyParentNode
     *            The hierarchyParentNode to set.
     */
    public void setHierarchyParentNode( @Nullable final java.lang.String hierarchyParentNode )
    {
        rememberChangedField("HierarchyParentNode", this.hierarchyParentNode);
        this.hierarchyParentNode = hierarchyParentNode;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>TechObjHierarchyLevel</b>
     * </p>
     *
     * @param techObjHierarchyLevel
     *            The techObjHierarchyLevel to set.
     */
    public void setTechObjHierarchyLevel( @Nullable final Integer techObjHierarchyLevel )
    {
        rememberChangedField("TechObjHierarchyLevel", this.techObjHierarchyLevel);
        this.techObjHierarchyLevel = techObjHierarchyLevel;
    }

    @Override
    protected java.lang.String getEntityCollection()
    {
        return "FunctionalLocationStrucList";
    }

    @Nonnull
    @Override
    protected ODataEntityKey getKey()
    {
        final ODataEntityKey entityKey = super.getKey();
        entityKey.addKeyProperty("FunctionalLocation", getFunctionalLocation());
        return entityKey;
    }

    @Nonnull
    @Override
    protected Map<java.lang.String, Object> toMapOfFields()
    {
        final Map<java.lang.String, Object> values = super.toMapOfFields();
        values.put("FunctionalLocation", getFunctionalLocation());
        values.put("ValidityStartDate", getValidityStartDate());
        values.put("FunctionalLocationName", getFunctionalLocationName());
        values.put("FunctionalLocationLabelName", getFunctionalLocationLabelName());
        values.put("SuperiorFunctionalLocation", getSuperiorFunctionalLocation());
        values.put("SuperiorFunctionalLocationName", getSuperiorFunctionalLocationName());
        values.put("SuperiorFuncnlLocLabelName", getSuperiorFuncnlLocLabelName());
        values.put("FunctionalLocationCategory", getFunctionalLocationCategory());
        values.put("FunctionalLocationCategoryDesc", getFunctionalLocationCategoryDesc());
        values.put("TechnicalObjectType", getTechnicalObjectType());
        values.put("TechnicalObjectTypeDesc", getTechnicalObjectTypeDesc());
        values.put("FuncnlLocPosInSuperiorTechObj", getFuncnlLocPosInSuperiorTechObj());
        values.put("ConstructionMaterial", getConstructionMaterial());
        values.put("FuncnlLocIsMarkedForDeletion", getFuncnlLocIsMarkedForDeletion());
        values.put("FuncnlLocIsDeleted", getFuncnlLocIsDeleted());
        values.put("FunctionalLocationIsActive", getFunctionalLocationIsActive());
        values.put("FuncnlLocIsDeactivated", getFuncnlLocIsDeactivated());
        values.put("HierarchyNode", getHierarchyNode());
        values.put("HierarchyParentNode", getHierarchyParentNode());
        values.put("TechObjHierarchyLevel", getTechObjHierarchyLevel());
        return values;
    }

    @Override
    protected void fromMap( final Map<java.lang.String, Object> inputValues )
    {
        final Map<java.lang.String, Object> values = Maps.newHashMap(inputValues);
        // simple properties
        {
            if( values.containsKey("FunctionalLocation") ) {
                final Object value = values.remove("FunctionalLocation");
                if( (value == null) || (!value.equals(getFunctionalLocation())) ) {
                    setFunctionalLocation(((java.lang.String) value));
                }
            }
            if( values.containsKey("ValidityStartDate") ) {
                final Object value = values.remove("ValidityStartDate");
                if( (value == null) || (!value.equals(getValidityStartDate())) ) {
                    setValidityStartDate(((LocalDate) value));
                }
            }
            if( values.containsKey("FunctionalLocationName") ) {
                final Object value = values.remove("FunctionalLocationName");
                if( (value == null) || (!value.equals(getFunctionalLocationName())) ) {
                    setFunctionalLocationName(((java.lang.String) value));
                }
            }
            if( values.containsKey("FunctionalLocationLabelName") ) {
                final Object value = values.remove("FunctionalLocationLabelName");
                if( (value == null) || (!value.equals(getFunctionalLocationLabelName())) ) {
                    setFunctionalLocationLabelName(((java.lang.String) value));
                }
            }
            if( values.containsKey("SuperiorFunctionalLocation") ) {
                final Object value = values.remove("SuperiorFunctionalLocation");
                if( (value == null) || (!value.equals(getSuperiorFunctionalLocation())) ) {
                    setSuperiorFunctionalLocation(((java.lang.String) value));
                }
            }
            if( values.containsKey("SuperiorFunctionalLocationName") ) {
                final Object value = values.remove("SuperiorFunctionalLocationName");
                if( (value == null) || (!value.equals(getSuperiorFunctionalLocationName())) ) {
                    setSuperiorFunctionalLocationName(((java.lang.String) value));
                }
            }
            if( values.containsKey("SuperiorFuncnlLocLabelName") ) {
                final Object value = values.remove("SuperiorFuncnlLocLabelName");
                if( (value == null) || (!value.equals(getSuperiorFuncnlLocLabelName())) ) {
                    setSuperiorFuncnlLocLabelName(((java.lang.String) value));
                }
            }
            if( values.containsKey("FunctionalLocationCategory") ) {
                final Object value = values.remove("FunctionalLocationCategory");
                if( (value == null) || (!value.equals(getFunctionalLocationCategory())) ) {
                    setFunctionalLocationCategory(((java.lang.String) value));
                }
            }
            if( values.containsKey("FunctionalLocationCategoryDesc") ) {
                final Object value = values.remove("FunctionalLocationCategoryDesc");
                if( (value == null) || (!value.equals(getFunctionalLocationCategoryDesc())) ) {
                    setFunctionalLocationCategoryDesc(((java.lang.String) value));
                }
            }
            if( values.containsKey("TechnicalObjectType") ) {
                final Object value = values.remove("TechnicalObjectType");
                if( (value == null) || (!value.equals(getTechnicalObjectType())) ) {
                    setTechnicalObjectType(((java.lang.String) value));
                }
            }
            if( values.containsKey("TechnicalObjectTypeDesc") ) {
                final Object value = values.remove("TechnicalObjectTypeDesc");
                if( (value == null) || (!value.equals(getTechnicalObjectTypeDesc())) ) {
                    setTechnicalObjectTypeDesc(((java.lang.String) value));
                }
            }
            if( values.containsKey("FuncnlLocPosInSuperiorTechObj") ) {
                final Object value = values.remove("FuncnlLocPosInSuperiorTechObj");
                if( (value == null) || (!value.equals(getFuncnlLocPosInSuperiorTechObj())) ) {
                    setFuncnlLocPosInSuperiorTechObj(((java.lang.String) value));
                }
            }
            if( values.containsKey("ConstructionMaterial") ) {
                final Object value = values.remove("ConstructionMaterial");
                if( (value == null) || (!value.equals(getConstructionMaterial())) ) {
                    setConstructionMaterial(((java.lang.String) value));
                }
            }
            if( values.containsKey("FuncnlLocIsMarkedForDeletion") ) {
                final Object value = values.remove("FuncnlLocIsMarkedForDeletion");
                if( (value == null) || (!value.equals(getFuncnlLocIsMarkedForDeletion())) ) {
                    setFuncnlLocIsMarkedForDeletion(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("FuncnlLocIsDeleted") ) {
                final Object value = values.remove("FuncnlLocIsDeleted");
                if( (value == null) || (!value.equals(getFuncnlLocIsDeleted())) ) {
                    setFuncnlLocIsDeleted(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("FunctionalLocationIsActive") ) {
                final Object value = values.remove("FunctionalLocationIsActive");
                if( (value == null) || (!value.equals(getFunctionalLocationIsActive())) ) {
                    setFunctionalLocationIsActive(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("FuncnlLocIsDeactivated") ) {
                final Object value = values.remove("FuncnlLocIsDeactivated");
                if( (value == null) || (!value.equals(getFuncnlLocIsDeactivated())) ) {
                    setFuncnlLocIsDeactivated(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("HierarchyNode") ) {
                final Object value = values.remove("HierarchyNode");
                if( (value == null) || (!value.equals(getHierarchyNode())) ) {
                    setHierarchyNode(((java.lang.String) value));
                }
            }
            if( values.containsKey("HierarchyParentNode") ) {
                final Object value = values.remove("HierarchyParentNode");
                if( (value == null) || (!value.equals(getHierarchyParentNode())) ) {
                    setHierarchyParentNode(((java.lang.String) value));
                }
            }
            if( values.containsKey("TechObjHierarchyLevel") ) {
                final Object value = values.remove("TechObjHierarchyLevel");
                if( (value == null) || (!value.equals(getTechObjHierarchyLevel())) ) {
                    setTechObjHierarchyLevel(((Integer) value));
                }
            }
        }
        // structured properties
        {
        }
        // navigation properties
        {
            if( (values).containsKey("_FuncnlLocEquipStrucList") ) {
                final Object value = (values).remove("_FuncnlLocEquipStrucList");
                if( value instanceof Iterable ) {
                    if( to_FuncnlLocEquipStrucList == null ) {
                        to_FuncnlLocEquipStrucList = Lists.newArrayList();
                    } else {
                        to_FuncnlLocEquipStrucList = Lists.newArrayList(to_FuncnlLocEquipStrucList);
                    }
                    int i = 0;
                    for( Object item : ((Iterable<?>) value) ) {
                        if( !(item instanceof Map) ) {
                            continue;
                        }
                        FuncnlLocEquipStrucList entity;
                        if( to_FuncnlLocEquipStrucList.size() > i ) {
                            entity = to_FuncnlLocEquipStrucList.get(i);
                        } else {
                            entity = new FuncnlLocEquipStrucList();
                            to_FuncnlLocEquipStrucList.add(entity);
                        }
                        i = (i + 1);
                        @SuppressWarnings( "unchecked" )
                        final Map<java.lang.String, Object> inputMap = ((Map<java.lang.String, Object>) item);
                        entity.fromMap(inputMap);
                    }
                }
            }
        }
        super.fromMap(values);
    }

    @Override
    protected java.lang.String getDefaultServicePath()
    {
        @SuppressWarnings( "deprecation" )
        final String defaultServicePath =
            com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services.FunctionalLocationHierarchyService.DEFAULT_SERVICE_PATH;
        return defaultServicePath;
    }

    @Nonnull
    @Override
    protected Map<java.lang.String, Object> toMapOfNavigationProperties()
    {
        final Map<java.lang.String, Object> values = super.toMapOfNavigationProperties();
        if( to_FuncnlLocEquipStrucList != null ) {
            (values).put("_FuncnlLocEquipStrucList", to_FuncnlLocEquipStrucList);
        }
        return values;
    }

    /**
     * Retrieval of associated <b>FuncnlLocEquipStrucList</b> entities (one to many). This corresponds to the OData
     * navigation property <b>_FuncnlLocEquipStrucList</b>.
     * <p>
     * If the navigation property for an entity <b>FuncnlLocStrucList</b> has not been resolved yet, this method will
     * <b>not query</b> further information. Instead its <code>Option</code> result state will be <code>empty</code>.
     *
     * @return If the information for navigation property <b>_FuncnlLocEquipStrucList</b> is already loaded, the result
     *         will contain the <b>FuncnlLocEquipStrucList</b> entities. If not, an <code>Option</code> with result
     *         state <code>empty</code> is returned.
     */
    @Nonnull
    public Option<List<FuncnlLocEquipStrucList>> getFuncnlLocEquipStrucListIfPresent()
    {
        return Option.of(to_FuncnlLocEquipStrucList);
    }

    /**
     * Overwrites the list of associated <b>FuncnlLocEquipStrucList</b> entities for the loaded navigation property
     * <b>_FuncnlLocEquipStrucList</b>.
     * <p>
     * If the navigation property <b>_FuncnlLocEquipStrucList</b> of a queried <b>FuncnlLocStrucList</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @param value
     *            List of <b>FuncnlLocEquipStrucList</b> entities.
     */
    public void setFuncnlLocEquipStrucList( @Nonnull final List<FuncnlLocEquipStrucList> value )
    {
        if( to_FuncnlLocEquipStrucList == null ) {
            to_FuncnlLocEquipStrucList = Lists.newArrayList();
        }
        to_FuncnlLocEquipStrucList.clear();
        to_FuncnlLocEquipStrucList.addAll(value);
    }

    /**
     * Adds elements to the list of associated <b>FuncnlLocEquipStrucList</b> entities. This corresponds to the OData
     * navigation property <b>_FuncnlLocEquipStrucList</b>.
     * <p>
     * If the navigation property <b>_FuncnlLocEquipStrucList</b> of a queried <b>FuncnlLocStrucList</b> is operated
     * lazily, an <b>ODataException</b> can be thrown in case of an OData query error.
     * <p>
     * Please note: <i>Lazy</i> loading of OData entity associations is the process of asynchronous retrieval and
     * persisting of items from a navigation property. If a <i>lazy</i> property is requested by the application for the
     * first time and it has not yet been loaded, an OData query will be run in order to load the missing information
     * and its result will get cached for future invocations.
     *
     * @param entity
     *            Array of <b>FuncnlLocEquipStrucList</b> entities.
     */
    public void addFuncnlLocEquipStrucList( FuncnlLocEquipStrucList... entity )
    {
        if( to_FuncnlLocEquipStrucList == null ) {
            to_FuncnlLocEquipStrucList = Lists.newArrayList();
        }
        to_FuncnlLocEquipStrucList.addAll(Lists.newArrayList(entity));
    }

    /**
     * Helper class to allow for fluent creation of FuncnlLocStrucList instances.
     *
     */
    public final static class FuncnlLocStrucListBuilder
    {

        private List<FuncnlLocEquipStrucList> to_FuncnlLocEquipStrucList = Lists.newArrayList();

        private FuncnlLocStrucList.FuncnlLocStrucListBuilder to_FuncnlLocEquipStrucList(
            final List<FuncnlLocEquipStrucList> value )
        {
            to_FuncnlLocEquipStrucList.addAll(value);
            return this;
        }

        /**
         * Navigation property <b>_FuncnlLocEquipStrucList</b> for <b>FuncnlLocStrucList</b> to multiple
         * <b>FuncnlLocEquipStrucList</b>.
         *
         * @param value
         *            The FuncnlLocEquipStrucLists to build this FuncnlLocStrucList with.
         * @return This Builder to allow for a fluent interface.
         */
        @Nonnull
        public FuncnlLocStrucList.FuncnlLocStrucListBuilder funcnlLocEquipStrucList( FuncnlLocEquipStrucList... value )
        {
            return to_FuncnlLocEquipStrucList(Lists.newArrayList(value));
        }

    }

}
