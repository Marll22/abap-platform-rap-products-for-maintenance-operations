/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.EntityLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.LongText;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.selectable.LongTextSelectable;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorderoperationconfirmation.LongText
 * LongText} to other entities. Instances of this object are used in query modifier methods of the entity fluent
 * helpers. Contains methods to compare a field's value with a provided value.
 *
 * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying OData
 * field names, so use the constructor with caution.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class LongTextLink<ObjectT extends VdmObject<?>> extends EntityLink<LongTextLink<ObjectT>, LongText, ObjectT>
    implements
    LongTextSelectable
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public LongTextLink( final String fieldName )
    {
        super(fieldName);
    }

    private LongTextLink( final EntityLink<LongTextLink<ObjectT>, LongText, ObjectT> toClone )
    {
        super(toClone);
    }

    @Nonnull
    @Override
    protected LongTextLink<ObjectT> translateLinkType( final EntityLink<LongTextLink<ObjectT>, LongText, ObjectT> link )
    {
        return new LongTextLink<ObjectT>(link);
    }

}
