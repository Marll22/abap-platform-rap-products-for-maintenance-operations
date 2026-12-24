/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.link;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.EntityLink;
import com.sap.cloud.sdk.datamodel.odata.helper.VdmObject;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.MaintNotificationItemActivity;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.selectable.MaintNotificationItemActivitySelectable;

/**
 * Template class to represent entity navigation links of
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.maintenancenotification.MaintNotificationItemActivity
 * MaintNotificationItemActivity} to other entities. Instances of this object are used in query modifier methods of the
 * entity fluent helpers. Contains methods to compare a field's value with a provided value.
 *
 * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying OData
 * field names, so use the constructor with caution.
 *
 * @param <ObjectT>
 *            Entity type of subclasses from {@link com.sap.cloud.sdk.datamodel.odata.helper.VdmObject VdmObject}.
 *
 */
public class MaintNotificationItemActivityLink<ObjectT extends VdmObject<?>>
    extends
    EntityLink<MaintNotificationItemActivityLink<ObjectT>, MaintNotificationItemActivity, ObjectT>
    implements
    MaintNotificationItemActivitySelectable
{

    /**
     * Use the constants declared in each entity inner class. Instantiating directly requires knowing the underlying
     * OData field names, so use with caution.
     *
     * @param fieldName
     *            OData navigation field name. Must match the field returned by the underlying OData service.
     */
    public MaintNotificationItemActivityLink( final String fieldName )
    {
        super(fieldName);
    }

    private MaintNotificationItemActivityLink(
        final EntityLink<MaintNotificationItemActivityLink<ObjectT>, MaintNotificationItemActivity, ObjectT> toClone )
    {
        super(toClone);
    }

    @Nonnull
    @Override
    protected MaintNotificationItemActivityLink<ObjectT> translateLinkType(
        final EntityLink<MaintNotificationItemActivityLink<ObjectT>, MaintNotificationItemActivity, ObjectT> link )
    {
        return new MaintNotificationItemActivityLink<ObjectT>(link);
    }

}
