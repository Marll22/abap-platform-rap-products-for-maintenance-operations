# SAP EAM (S/4HANA Asset Management) — Implementation & Setup Guide

## 1. Implementation Phases (SAP Activate Methodology)
1. **Discover & Prepare:** Define Maintenance Planning Plants, Maintenance Plants, Work Centers, Planner Groups, Cost Centers, and Functional Location structure indicators.
2. **Explore (Fit-to-Standard):** Map standard SAP Best Practice scope items (Reactive Maintenance, Preventive Maintenance, Subcontracting, Refurbishment) and Fiori apps (see extracted 112-page S/4HANA 2025 Fiori Implementation Guide in `specs/sap-eam-fiori-impl-guide-extracted.txt`).
3. **Realize:** Configure Technical Object types, Order Types, Notification Types, Catalog Profiles, Fiori Launchpad roles/OData services, and OData API Communication Arrangements.
4. **Data Migration:** Load Functional Locations, Equipment, BOMs, Task Lists, Maintenance Plans, and Measuring Points via SAP S/4HANA Migration Cockpit.
5. **Deploy & Run:** Execute integration testing across PM-MM-FI/CO, cut over open orders, and monitor via Fiori KPI tiles.

## Collected Implementation Artifacts
- `specs/sap-eam-fiori-impl-guide-extracted.txt` — Full extracted text (165 KB, 112 pages) of the official 2025 S/4HANA Fiori EAM Implementation Guide.

## Verified Sources
- https://help.sap.com/doc/b68d603c0ed8476ca68997f88a6a7db0/MDG%20EAM_2025%20S_4HANA/en-US/UGI_EAM_2025_Fiori_ImplementationGuide.pdf