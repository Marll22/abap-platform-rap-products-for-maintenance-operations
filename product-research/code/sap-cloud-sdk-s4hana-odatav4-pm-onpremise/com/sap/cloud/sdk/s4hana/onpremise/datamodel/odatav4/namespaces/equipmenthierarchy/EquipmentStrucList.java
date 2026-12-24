/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.namespaces.equipmenthierarchy;

import java.time.LocalDate;
import java.util.Map;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.Maps;
import com.google.gson.annotations.JsonAdapter;
import com.sap.cloud.sdk.datamodel.odata.client.request.ODataEntityKey;
import com.sap.cloud.sdk.datamodel.odatav4.core.SimpleProperty;
import com.sap.cloud.sdk.datamodel.odatav4.core.VdmEntity;
import com.sap.cloud.sdk.datamodel.odatav4.core.VdmEntitySet;
import com.sap.cloud.sdk.result.ElementName;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Equipment Structure List
 * <p>
 * </p>
 * <p>
 * Original entity name from the Odata EDM: <b>EquipmentStrucList_Type</b>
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
public class EquipmentStrucList extends VdmEntity<EquipmentStrucList> implements VdmEntitySet
{

    @Getter
    private final java.lang.String odataType =
        "com.sap.gateway.srvd_a2x.api_equipment_struclist.v0001.EquipmentStrucList_Type";
    /**
     * Selector for all available fields of EquipmentStrucList.
     *
     */
    public final static SimpleProperty<EquipmentStrucList> ALL_FIELDS = all();
    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>Equipment</b>
     * </p>
     *
     * @return Equipment Number
     */
    @Nullable
    @ElementName( "Equipment" )
    private java.lang.String equipment;
    public final static SimpleProperty.String<EquipmentStrucList> EQUIPMENT =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "Equipment");
    /**
     * (Key Field) Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>ValidityEndDate</b>
     * </p>
     *
     * @return Valid To Date
     */
    @Nullable
    @ElementName( "ValidityEndDate" )
    private LocalDate validityEndDate;
    public final static SimpleProperty.Date<EquipmentStrucList> VALIDITY_END_DATE =
        new SimpleProperty.Date<EquipmentStrucList>(EquipmentStrucList.class, "ValidityEndDate");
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
    public final static SimpleProperty.Date<EquipmentStrucList> VALIDITY_START_DATE =
        new SimpleProperty.Date<EquipmentStrucList>(EquipmentStrucList.class, "ValidityStartDate");
    /**
     * Constraints: Not nullable, Maximum length: 40
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentName</b>
     * </p>
     *
     * @return Description of technical object
     */
    @Nullable
    @ElementName( "EquipmentName" )
    private java.lang.String equipmentName;
    public final static SimpleProperty.String<EquipmentStrucList> EQUIPMENT_NAME =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentName");
    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentCategory</b>
     * </p>
     *
     * @return Equipment category
     */
    @Nullable
    @ElementName( "EquipmentCategory" )
    private java.lang.String equipmentCategory;
    public final static SimpleProperty.String<EquipmentStrucList> EQUIPMENT_CATEGORY =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentCategory");
    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentCategoryDesc</b>
     * </p>
     *
     * @return Equipment category description
     */
    @Nullable
    @ElementName( "EquipmentCategoryDesc" )
    private java.lang.String equipmentCategoryDesc;
    public final static SimpleProperty.String<EquipmentStrucList> EQUIPMENT_CATEGORY_DESC =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentCategoryDesc");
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
    public final static SimpleProperty.String<EquipmentStrucList> TECHNICAL_OBJECT_TYPE =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "TechnicalObjectType");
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
    public final static SimpleProperty.String<EquipmentStrucList> TECHNICAL_OBJECT_TYPE_DESC =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "TechnicalObjectTypeDesc");
    /**
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>SuperordinateEquipment</b>
     * </p>
     *
     * @return Superordinate Equipment
     */
    @Nullable
    @ElementName( "SuperordinateEquipment" )
    private java.lang.String superordinateEquipment;
    public final static SimpleProperty.String<EquipmentStrucList> SUPERORDINATE_EQUIPMENT =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "SuperordinateEquipment");
    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>EquipInstallationPositionNmbr</b>
     * </p>
     *
     * @return Equipment position at InstallLoc (Superior Equip./FunctLoc)
     */
    @Nullable
    @ElementName( "EquipInstallationPositionNmbr" )
    private java.lang.String equipInstallationPositionNmbr;
    public final static SimpleProperty.String<EquipmentStrucList> EQUIP_INSTALLATION_POSITION_NMBR =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "EquipInstallationPositionNmbr");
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
    public final static SimpleProperty.String<EquipmentStrucList> CONSTRUCTION_MATERIAL =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "ConstructionMaterial");
    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>FunctionalLocation</b>
     * </p>
     *
     * @return Functional location
     */
    @Nullable
    @ElementName( "FunctionalLocation" )
    private java.lang.String functionalLocation;
    public final static SimpleProperty.String<EquipmentStrucList> FUNCTIONAL_LOCATION =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "FunctionalLocation");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAtCustomer</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsAtCustomer" )
    private java.lang.Boolean equipmentIsAtCustomer;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_AT_CUSTOMER =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsAtCustomer");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAvailable</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsAvailable" )
    private java.lang.Boolean equipmentIsAvailable;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_AVAILABLE =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsAvailable");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInWarehouse</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsInWarehouse" )
    private java.lang.Boolean equipmentIsInWarehouse;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_IN_WAREHOUSE =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsInWarehouse");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAssignedToDelivery</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsAssignedToDelivery" )
    private java.lang.Boolean equipmentIsAssignedToDelivery;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_ASSIGNED_TO_DELIVERY =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsAssignedToDelivery");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsMarkedForDeletion</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsMarkedForDeletion" )
    private java.lang.Boolean equipmentIsMarkedForDeletion;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_MARKED_FOR_DELETION =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsMarkedForDeletion");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInstalled</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsInstalled" )
    private java.lang.Boolean equipmentIsInstalled;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_INSTALLED =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsInstalled");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipIsAllocToSuperiorEquip</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipIsAllocToSuperiorEquip" )
    private java.lang.Boolean equipIsAllocToSuperiorEquip;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIP_IS_ALLOC_TO_SUPERIOR_EQUIP =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipIsAllocToSuperiorEquip");
    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInactive</b>
     * </p>
     *
     * @return Checkbox
     */
    @Nullable
    @ElementName( "EquipmentIsInactive" )
    private java.lang.Boolean equipmentIsInactive;
    public final static SimpleProperty.Boolean<EquipmentStrucList> EQUIPMENT_IS_INACTIVE =
        new SimpleProperty.Boolean<EquipmentStrucList>(EquipmentStrucList.class, "EquipmentIsInactive");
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
    public final static SimpleProperty.NumericInteger<EquipmentStrucList> TECH_OBJ_HIERARCHY_LEVEL =
        new SimpleProperty.NumericInteger<EquipmentStrucList>(EquipmentStrucList.class, "TechObjHierarchyLevel");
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
    public final static SimpleProperty.String<EquipmentStrucList> HIERARCHY_NODE =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "HierarchyNode");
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
    public final static SimpleProperty.String<EquipmentStrucList> HIERARCHY_PARENT_NODE =
        new SimpleProperty.String<EquipmentStrucList>(EquipmentStrucList.class, "HierarchyParentNode");

    @Nonnull
    @Override
    public Class<EquipmentStrucList> getType()
    {
        return EquipmentStrucList.class;
    }

    /**
     * (Key Field) Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>Equipment</b>
     * </p>
     *
     * @param equipment
     *            Equipment Number
     */
    public void setEquipment( @Nullable final java.lang.String equipment )
    {
        rememberChangedField("Equipment", this.equipment);
        this.equipment = equipment;
    }

    /**
     * (Key Field) Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>ValidityEndDate</b>
     * </p>
     *
     * @param validityEndDate
     *            Valid To Date
     */
    public void setValidityEndDate( @Nullable final LocalDate validityEndDate )
    {
        rememberChangedField("ValidityEndDate", this.validityEndDate);
        this.validityEndDate = validityEndDate;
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
     * Original property name from the Odata EDM: <b>EquipmentName</b>
     * </p>
     *
     * @param equipmentName
     *            Description of technical object
     */
    public void setEquipmentName( @Nullable final java.lang.String equipmentName )
    {
        rememberChangedField("EquipmentName", this.equipmentName);
        this.equipmentName = equipmentName;
    }

    /**
     * Constraints: Not nullable, Maximum length: 1
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentCategory</b>
     * </p>
     *
     * @param equipmentCategory
     *            Equipment category
     */
    public void setEquipmentCategory( @Nullable final java.lang.String equipmentCategory )
    {
        rememberChangedField("EquipmentCategory", this.equipmentCategory);
        this.equipmentCategory = equipmentCategory;
    }

    /**
     * Constraints: Not nullable, Maximum length: 30
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentCategoryDesc</b>
     * </p>
     *
     * @param equipmentCategoryDesc
     *            Equipment category description
     */
    public void setEquipmentCategoryDesc( @Nullable final java.lang.String equipmentCategoryDesc )
    {
        rememberChangedField("EquipmentCategoryDesc", this.equipmentCategoryDesc);
        this.equipmentCategoryDesc = equipmentCategoryDesc;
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
     * Constraints: Not nullable, Maximum length: 18
     * <p>
     * Original property name from the Odata EDM: <b>SuperordinateEquipment</b>
     * </p>
     *
     * @param superordinateEquipment
     *            Superordinate Equipment
     */
    public void setSuperordinateEquipment( @Nullable final java.lang.String superordinateEquipment )
    {
        rememberChangedField("SuperordinateEquipment", this.superordinateEquipment);
        this.superordinateEquipment = superordinateEquipment;
    }

    /**
     * Constraints: Not nullable, Maximum length: 4
     * <p>
     * Original property name from the Odata EDM: <b>EquipInstallationPositionNmbr</b>
     * </p>
     *
     * @param equipInstallationPositionNmbr
     *            Equipment position at InstallLoc (Superior Equip./FunctLoc)
     */
    public void setEquipInstallationPositionNmbr( @Nullable final java.lang.String equipInstallationPositionNmbr )
    {
        rememberChangedField("EquipInstallationPositionNmbr", this.equipInstallationPositionNmbr);
        this.equipInstallationPositionNmbr = equipInstallationPositionNmbr;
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
     * Constraints: Not nullable, Maximum length: 30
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
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAtCustomer</b>
     * </p>
     *
     * @param equipmentIsAtCustomer
     *            Checkbox
     */
    public void setEquipmentIsAtCustomer( @Nullable final java.lang.Boolean equipmentIsAtCustomer )
    {
        rememberChangedField("EquipmentIsAtCustomer", this.equipmentIsAtCustomer);
        this.equipmentIsAtCustomer = equipmentIsAtCustomer;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAvailable</b>
     * </p>
     *
     * @param equipmentIsAvailable
     *            Checkbox
     */
    public void setEquipmentIsAvailable( @Nullable final java.lang.Boolean equipmentIsAvailable )
    {
        rememberChangedField("EquipmentIsAvailable", this.equipmentIsAvailable);
        this.equipmentIsAvailable = equipmentIsAvailable;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInWarehouse</b>
     * </p>
     *
     * @param equipmentIsInWarehouse
     *            Checkbox
     */
    public void setEquipmentIsInWarehouse( @Nullable final java.lang.Boolean equipmentIsInWarehouse )
    {
        rememberChangedField("EquipmentIsInWarehouse", this.equipmentIsInWarehouse);
        this.equipmentIsInWarehouse = equipmentIsInWarehouse;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsAssignedToDelivery</b>
     * </p>
     *
     * @param equipmentIsAssignedToDelivery
     *            Checkbox
     */
    public void setEquipmentIsAssignedToDelivery( @Nullable final java.lang.Boolean equipmentIsAssignedToDelivery )
    {
        rememberChangedField("EquipmentIsAssignedToDelivery", this.equipmentIsAssignedToDelivery);
        this.equipmentIsAssignedToDelivery = equipmentIsAssignedToDelivery;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsMarkedForDeletion</b>
     * </p>
     *
     * @param equipmentIsMarkedForDeletion
     *            Checkbox
     */
    public void setEquipmentIsMarkedForDeletion( @Nullable final java.lang.Boolean equipmentIsMarkedForDeletion )
    {
        rememberChangedField("EquipmentIsMarkedForDeletion", this.equipmentIsMarkedForDeletion);
        this.equipmentIsMarkedForDeletion = equipmentIsMarkedForDeletion;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInstalled</b>
     * </p>
     *
     * @param equipmentIsInstalled
     *            Checkbox
     */
    public void setEquipmentIsInstalled( @Nullable final java.lang.Boolean equipmentIsInstalled )
    {
        rememberChangedField("EquipmentIsInstalled", this.equipmentIsInstalled);
        this.equipmentIsInstalled = equipmentIsInstalled;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipIsAllocToSuperiorEquip</b>
     * </p>
     *
     * @param equipIsAllocToSuperiorEquip
     *            Checkbox
     */
    public void setEquipIsAllocToSuperiorEquip( @Nullable final java.lang.Boolean equipIsAllocToSuperiorEquip )
    {
        rememberChangedField("EquipIsAllocToSuperiorEquip", this.equipIsAllocToSuperiorEquip);
        this.equipIsAllocToSuperiorEquip = equipIsAllocToSuperiorEquip;
    }

    /**
     * Constraints: Not nullable
     * <p>
     * Original property name from the Odata EDM: <b>EquipmentIsInactive</b>
     * </p>
     *
     * @param equipmentIsInactive
     *            Checkbox
     */
    public void setEquipmentIsInactive( @Nullable final java.lang.Boolean equipmentIsInactive )
    {
        rememberChangedField("EquipmentIsInactive", this.equipmentIsInactive);
        this.equipmentIsInactive = equipmentIsInactive;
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

    @Override
    protected java.lang.String getEntityCollection()
    {
        return "EquipmentStructureList";
    }

    @Nonnull
    @Override
    protected ODataEntityKey getKey()
    {
        final ODataEntityKey entityKey = super.getKey();
        entityKey.addKeyProperty("Equipment", getEquipment());
        entityKey.addKeyProperty("ValidityEndDate", getValidityEndDate());
        return entityKey;
    }

    @Nonnull
    @Override
    protected Map<java.lang.String, Object> toMapOfFields()
    {
        final Map<java.lang.String, Object> values = super.toMapOfFields();
        values.put("Equipment", getEquipment());
        values.put("ValidityEndDate", getValidityEndDate());
        values.put("ValidityStartDate", getValidityStartDate());
        values.put("EquipmentName", getEquipmentName());
        values.put("EquipmentCategory", getEquipmentCategory());
        values.put("EquipmentCategoryDesc", getEquipmentCategoryDesc());
        values.put("TechnicalObjectType", getTechnicalObjectType());
        values.put("TechnicalObjectTypeDesc", getTechnicalObjectTypeDesc());
        values.put("SuperordinateEquipment", getSuperordinateEquipment());
        values.put("EquipInstallationPositionNmbr", getEquipInstallationPositionNmbr());
        values.put("ConstructionMaterial", getConstructionMaterial());
        values.put("FunctionalLocation", getFunctionalLocation());
        values.put("EquipmentIsAtCustomer", getEquipmentIsAtCustomer());
        values.put("EquipmentIsAvailable", getEquipmentIsAvailable());
        values.put("EquipmentIsInWarehouse", getEquipmentIsInWarehouse());
        values.put("EquipmentIsAssignedToDelivery", getEquipmentIsAssignedToDelivery());
        values.put("EquipmentIsMarkedForDeletion", getEquipmentIsMarkedForDeletion());
        values.put("EquipmentIsInstalled", getEquipmentIsInstalled());
        values.put("EquipIsAllocToSuperiorEquip", getEquipIsAllocToSuperiorEquip());
        values.put("EquipmentIsInactive", getEquipmentIsInactive());
        values.put("TechObjHierarchyLevel", getTechObjHierarchyLevel());
        values.put("HierarchyNode", getHierarchyNode());
        values.put("HierarchyParentNode", getHierarchyParentNode());
        return values;
    }

    @Override
    protected void fromMap( final Map<java.lang.String, Object> inputValues )
    {
        final Map<java.lang.String, Object> values = Maps.newHashMap(inputValues);
        // simple properties
        {
            if( values.containsKey("Equipment") ) {
                final Object value = values.remove("Equipment");
                if( (value == null) || (!value.equals(getEquipment())) ) {
                    setEquipment(((java.lang.String) value));
                }
            }
            if( values.containsKey("ValidityEndDate") ) {
                final Object value = values.remove("ValidityEndDate");
                if( (value == null) || (!value.equals(getValidityEndDate())) ) {
                    setValidityEndDate(((LocalDate) value));
                }
            }
            if( values.containsKey("ValidityStartDate") ) {
                final Object value = values.remove("ValidityStartDate");
                if( (value == null) || (!value.equals(getValidityStartDate())) ) {
                    setValidityStartDate(((LocalDate) value));
                }
            }
            if( values.containsKey("EquipmentName") ) {
                final Object value = values.remove("EquipmentName");
                if( (value == null) || (!value.equals(getEquipmentName())) ) {
                    setEquipmentName(((java.lang.String) value));
                }
            }
            if( values.containsKey("EquipmentCategory") ) {
                final Object value = values.remove("EquipmentCategory");
                if( (value == null) || (!value.equals(getEquipmentCategory())) ) {
                    setEquipmentCategory(((java.lang.String) value));
                }
            }
            if( values.containsKey("EquipmentCategoryDesc") ) {
                final Object value = values.remove("EquipmentCategoryDesc");
                if( (value == null) || (!value.equals(getEquipmentCategoryDesc())) ) {
                    setEquipmentCategoryDesc(((java.lang.String) value));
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
            if( values.containsKey("SuperordinateEquipment") ) {
                final Object value = values.remove("SuperordinateEquipment");
                if( (value == null) || (!value.equals(getSuperordinateEquipment())) ) {
                    setSuperordinateEquipment(((java.lang.String) value));
                }
            }
            if( values.containsKey("EquipInstallationPositionNmbr") ) {
                final Object value = values.remove("EquipInstallationPositionNmbr");
                if( (value == null) || (!value.equals(getEquipInstallationPositionNmbr())) ) {
                    setEquipInstallationPositionNmbr(((java.lang.String) value));
                }
            }
            if( values.containsKey("ConstructionMaterial") ) {
                final Object value = values.remove("ConstructionMaterial");
                if( (value == null) || (!value.equals(getConstructionMaterial())) ) {
                    setConstructionMaterial(((java.lang.String) value));
                }
            }
            if( values.containsKey("FunctionalLocation") ) {
                final Object value = values.remove("FunctionalLocation");
                if( (value == null) || (!value.equals(getFunctionalLocation())) ) {
                    setFunctionalLocation(((java.lang.String) value));
                }
            }
            if( values.containsKey("EquipmentIsAtCustomer") ) {
                final Object value = values.remove("EquipmentIsAtCustomer");
                if( (value == null) || (!value.equals(getEquipmentIsAtCustomer())) ) {
                    setEquipmentIsAtCustomer(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsAvailable") ) {
                final Object value = values.remove("EquipmentIsAvailable");
                if( (value == null) || (!value.equals(getEquipmentIsAvailable())) ) {
                    setEquipmentIsAvailable(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsInWarehouse") ) {
                final Object value = values.remove("EquipmentIsInWarehouse");
                if( (value == null) || (!value.equals(getEquipmentIsInWarehouse())) ) {
                    setEquipmentIsInWarehouse(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsAssignedToDelivery") ) {
                final Object value = values.remove("EquipmentIsAssignedToDelivery");
                if( (value == null) || (!value.equals(getEquipmentIsAssignedToDelivery())) ) {
                    setEquipmentIsAssignedToDelivery(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsMarkedForDeletion") ) {
                final Object value = values.remove("EquipmentIsMarkedForDeletion");
                if( (value == null) || (!value.equals(getEquipmentIsMarkedForDeletion())) ) {
                    setEquipmentIsMarkedForDeletion(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsInstalled") ) {
                final Object value = values.remove("EquipmentIsInstalled");
                if( (value == null) || (!value.equals(getEquipmentIsInstalled())) ) {
                    setEquipmentIsInstalled(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipIsAllocToSuperiorEquip") ) {
                final Object value = values.remove("EquipIsAllocToSuperiorEquip");
                if( (value == null) || (!value.equals(getEquipIsAllocToSuperiorEquip())) ) {
                    setEquipIsAllocToSuperiorEquip(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("EquipmentIsInactive") ) {
                final Object value = values.remove("EquipmentIsInactive");
                if( (value == null) || (!value.equals(getEquipmentIsInactive())) ) {
                    setEquipmentIsInactive(((java.lang.Boolean) value));
                }
            }
            if( values.containsKey("TechObjHierarchyLevel") ) {
                final Object value = values.remove("TechObjHierarchyLevel");
                if( (value == null) || (!value.equals(getTechObjHierarchyLevel())) ) {
                    setTechObjHierarchyLevel(((Integer) value));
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
        }
        // structured properties
        {
        }
        // navigation properties
        {
        }
        super.fromMap(values);
    }

    @Override
    protected java.lang.String getDefaultServicePath()
    {
        @SuppressWarnings( "deprecation" )
        final String defaultServicePath =
            com.sap.cloud.sdk.s4hana.onpremise.datamodel.odatav4.services.EquipmentHierarchyService.DEFAULT_SERVICE_PATH;
        return defaultServicePath;
    }

}
