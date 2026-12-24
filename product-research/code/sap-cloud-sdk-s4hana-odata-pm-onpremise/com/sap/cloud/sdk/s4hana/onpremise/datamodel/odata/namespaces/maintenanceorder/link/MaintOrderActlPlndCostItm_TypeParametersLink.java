/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.EntityLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderActlPlndCostItm_TypeParameters;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.selectable.MaintOrderActlPlndCostItm_TypeParametersSelectable;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintOrderActlPlndCostItm_TypeParameters
 * MaintOrderActlPlndCostItm_TypeParameters} to other entities. Instances of this object are used in query modifier
 * methods of the entity fluent helpers. Contains methods to compare a field's value with a provided value.
 *
 * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying OData
 * field names, so use the constructor with caution.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT extends VdmObject<?>>
    extends
    EntityLink<MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT>, MaintOrderActlPlndCostItm_TypeParameters, ObjectT>
    implements
    MaintOrderActlPlndCostItm_TypeParametersSelectable
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public MaintOrderActlPlndCostItm_TypeParametersLink( final String fieldName )
    {
        super(fieldName);
    }

    private MaintOrderActlPlndCostItm_TypeParametersLink(
        final EntityLink<MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT>, MaintOrderActlPlndCostItm_TypeParameters, ObjectT> toClone )
    {
        super(toClone);
    }

    @Nonnull
    @Override
    protected MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT> translateLinkType(
        final EntityLink<MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT>, MaintOrderActlPlndCostItm_TypeParameters, ObjectT> link )
    {
        return new MaintOrderActlPlndCostItm_TypeParametersLink<ObjectT>(link);
    }

}
