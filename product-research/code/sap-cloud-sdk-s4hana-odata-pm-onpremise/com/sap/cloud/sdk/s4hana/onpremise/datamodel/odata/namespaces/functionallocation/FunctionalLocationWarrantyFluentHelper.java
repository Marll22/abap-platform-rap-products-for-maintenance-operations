/*
 * Copyright (c) 2024 SAP SE or an SAP affiliate company. All rights reserved.
 */

package com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation;

import javax.annotation.Nonnull;

import com.sap.cloud.sdk.datamodel.odata.helper.FluentHelperRead;
import com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.selectable.FunctionalLocationWarrantySelectable;

/**
 * Fluent helper to fetch multiple
 * {@link com.sap.cloud.sdk.s4hana.onpremise.datamodel.odata.namespaces.functionallocation.FunctionalLocationWarranty
 * FunctionalLocationWarranty} entities. This fluent helper allows methods which modify the underlying query to be
 * called before executing the query itself.
 *
 */
public class FunctionalLocationWarrantyFluentHelper
    extends
    FluentHelperRead<FunctionalLocationWarrantyFluentHelper, FunctionalLocationWarranty, FunctionalLocationWarrantySelectable>
{

    /**
     * Creates a fluent helper using the specified service path and entity collection to send the read requests.
     *
     * @param entityCollection
     *            The entity collection to direct the requests to.
     * @param servicePath
     *            The service path to direct the read requests to.
     */
    public FunctionalLocationWarrantyFluentHelper(
        @Nonnull final String servicePath,
        @Nonnull final String entityCollection )
    {
        super(servicePath, entityCollection);
    }

    @Override
    @Nonnull
    protected Class<FunctionalLocationWarranty> getEntityClass()
    {
        return FunctionalLocationWarranty.class;
    }

}
