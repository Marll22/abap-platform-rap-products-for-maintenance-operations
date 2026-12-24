# SAP EAM — API & Integration Reference

## 1. Protocol & Authentication
- **Protocol:** OData V2 and OData V4 REST APIs (published on SAP Business Accelerator Hub `api.sap.com`), plus SOAP/IDoc/RFC for legacy integrations.
- **Auth:** OAuth 2.0, X.509 Client Certificates, or Basic Auth via SAP S/4HANA Communication Arrangements; CSRF token (`X-CSRF-Token: Fetch`) required for write operations.
- **Batching:** OData `$batch` multipart requests supported across Equipment and Maintenance Order APIs.

## 2. Key S/4HANA Maintenance Management OData APIs
- **Equipment API (`API_EQUIPMENT`):** Read/Create/Update Equipment, Partner Functions, Warranties, Long Text, Class Characteristics, Characteristic Values, and Linear Asset Management Data.
- **Maintenance Order (Version 2) (`API_MAINTENANCEORDER`):** Full CRUD for Maintenance Orders, Operations, Components, Object Lists, Permits, and Custom Field Extensibility.
- **Functional Location, Maintenance Notification, Measuring Point & Measurement Document APIs.**

## 3. Public Code
- Forked in `@Marll22`: `Marll22/abap-platform-rap-products-for-maintenance-operations` (official SAP ABAP RAP sample codebase for Maintenance Operations).

## Verified Sources
- https://help.sap.com/docs/SAP_S4HANA_ON-PREMISE/9a02a02d849d4b38a7320d94a71d2a22/c1457e0e539740a29932fbdcf36fea3c.html
- https://help.sap.com/docs/SAP_S4HANA_ON-PREMISE/9a02a02d849d4b38a7320d94a71d2a22/221fe759ed294021a2a249ff04ddde83.html