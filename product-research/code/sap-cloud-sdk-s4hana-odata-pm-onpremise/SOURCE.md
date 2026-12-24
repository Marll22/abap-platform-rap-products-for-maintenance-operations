# s4hana-api-odata-onpremise 4.32.0 — SAP EAM / Plant Maintenance subset

Extracted from the public Maven Central **sources JAR**:
https://repo1.maven.org/maven2/com/sap/cloud/sdk/s4hana/s4hana-api-odata-onpremise/4.32.0/s4hana-api-odata-onpremise-4.32.0-sources.jar

Only the Plant Maintenance / Asset Management OData namespaces and service classes were kept
(equipment, functional location, maintenance BOM, maintenance item, maintenance notification, maintenance order, maintenance order operation confirmation, maintenance plan). The full JAR also contains hundreds of unrelated S/4HANA service models.

These are SAP-generated Java Virtual Data Model (VDM) client classes: typed entity classes
(fields, navigation links, keys) and fluent service interfaces for the corresponding
SAP S/4HANA OData APIs. They document the exact entity/field model of the SAP EAM APIs.

License: SAP DEVELOPER LICENSE AGREEMENT (see LICENSE and pom.xml). Use for study/development
per SAP's terms.
