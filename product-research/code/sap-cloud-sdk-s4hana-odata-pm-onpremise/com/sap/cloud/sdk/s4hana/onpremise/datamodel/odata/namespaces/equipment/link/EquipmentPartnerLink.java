/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.EntityLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.EquipmentPartner;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.selectable.EquipmentPartnerSelectable;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.EquipmentPartner EquipmentPartner} to
 * other entities. Instances of this object are used in query modifier methods of the entity fluent helpers. Contains
 * methods to compare a field's value with a provided value.
 *
 * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying OData
 * field names, so use the constructor with caution.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class EquipmentPartnerLink<ObjectT extends VdmObject<?>>
    extends
    EntityLink<EquipmentPartnerLink<ObjectT>, EquipmentPartner, ObjectT>
    implements
    EquipmentPartnerSelectable
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public EquipmentPartnerLink( final String fieldName )
    {
        super(fieldName);
    }

    private EquipmentPartnerLink( final EntityLink<EquipmentPartnerLink<ObjectT>, EquipmentPartner, ObjectT> toClone )
    {
        super(toClone);
    }

    @Nonnull
    @Override
    protected EquipmentPartnerLink<ObjectT> translateLinkType(
        final EntityLink<EquipmentPartnerLink<ObjectT>, EquipmentPartner, ObjectT> link )
    {
        return new EquipmentPartnerLink<ObjectT>(link);
    }

}
