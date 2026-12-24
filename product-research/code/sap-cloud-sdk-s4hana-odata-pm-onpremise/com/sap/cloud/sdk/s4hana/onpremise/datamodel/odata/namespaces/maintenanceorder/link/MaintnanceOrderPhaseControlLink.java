/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.EntityLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintnanceOrderPhaseControl;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.selectable.MaintnanceOrderPhaseControlSelectable;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenanceorder.MaintnanceOrderPhaseControl
 * MaintnanceOrderPhaseControl} to other entities. Instances of this object are used in query modifier methods of the
 * entity fluent helpers. Contains methods to compare a field's value with a provided value.
 *
 * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying OData
 * field names, so use the constructor with caution.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class MaintnanceOrderPhaseControlLink<ObjectT extends VdmObject<?>>
    extends
    EntityLink<MaintnanceOrderPhaseControlLink<ObjectT>, MaintnanceOrderPhaseControl, ObjectT>
    implements
    MaintnanceOrderPhaseControlSelectable
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public MaintnanceOrderPhaseControlLink( final String fieldName )
    {
        super(fieldName);
    }

    private MaintnanceOrderPhaseControlLink(
        final EntityLink<MaintnanceOrderPhaseControlLink<ObjectT>, MaintnanceOrderPhaseControl, ObjectT> toClone )
    {
        super(toClone);
    }

    @Nonnull
    @Override
    protected MaintnanceOrderPhaseControlLink<ObjectT> translateLinkType(
        final EntityLink<MaintnanceOrderPhaseControlLink<ObjectT>, MaintnanceOrderPhaseControl, ObjectT> link )
    {
        return new MaintnanceOrderPhaseControlLink<ObjectT>(link);
    }

}
