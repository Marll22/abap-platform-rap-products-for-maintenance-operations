/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.ExpressionFluentHelper;
import com.sap.cloud.sdk.datamodel.odata.helper.OneToOneLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.EquipmentWarranty;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.EquipmentWarranty EquipmentWarranty}
 * to other entities, where the cardinality of the related entity is at most 1. This class extends
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.link.EquipmentWarrantyLink
 * EquipmentWarrantyLink} and provides an additional filter function.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class EquipmentWarrantyOneToOneLink<ObjectT extends VdmObject<?>> extends EquipmentWarrantyLink<ObjectT>
    implements
    OneToOneLink<EquipmentWarranty, ObjectT>
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public EquipmentWarrantyOneToOneLink( final String fieldName )
    {
        super(fieldName);
    }

    /**
     * Query modifier to restrict the result set to entities for which this expression (formulated over a property of a
     * <b>related</b> entity) evaluates to true. Note that filtering on a related entity does not expand the selection
     * of the respective query to that entity.
     *
     * @param filterExpression
     *            A filter expression on the related entity.
     * @return A filter expression over a related entity, scoped to the parent entity.
     */
    @Nonnull
    @Override
    public ExpressionFluentHelper<EquipmentWarranty> filter(
        @Nonnull final ExpressionFluentHelper<ObjectT> filterExpression )
    {
        return super.filterOnOneToOneLink(filterExpression);
    }

}
