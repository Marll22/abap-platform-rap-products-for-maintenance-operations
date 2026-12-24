/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperRead;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.selectable.EquipClassCharacteristicValueSelectable;

/**
 * Fluent helper to fetch multiple
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.equipment.EquipClassCharacteristicValue
 * EquipClassCharacteristicValue} entities. This fluent helper allows methods which modify the underlying query to be
 * called before executing the query itself.
 *
 */
public class EquipClassCharacteristicValueFluentHelper
    extends
    FluentHelperRead<EquipClassCharacteristicValueFluentHelper, EquipClassCharacteristicValue, EquipClassCharacteristicValueSelectable>
{

    /**
     * Creates a fluent helper using the specified service path and entity collection to send the read requests.
     *
     * @param entityCollection
     *            The entity collection to direct the requests to.
     * @param servicePath
     *            The service path to direct the read requests to.
     */
    public EquipClassCharacteristicValueFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String entityCollection )
    {
        super(servicePath, entityCollection);
    }

    @Override
    @Nonnull
    protected Class<EquipClassCharacteristicValue> getEntityClass()
    {
        return EquipClassCharacteristicValue.class;
    }

}
