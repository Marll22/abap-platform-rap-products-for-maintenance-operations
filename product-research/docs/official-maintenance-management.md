# Maintenance Management

- **Source URL:** https://help.sap.com/docs/SAP_S4HANA_ON-PREMISE/e72f747389b340229f7fa343975bfa57/edd8ec56b1f26038e10000000a44147b.html
- **Source Type:** Official Vendor
- **Format:** WebFetch (extracted Markdown)
- **Retrieved:** 2026-12-23

---

Page image: https://consent.trustarc.com/get?name=sapglow-close-icon.png

Process Maintenance Order | SAP Help Portal

# Maintenance Management

Version: 2025 FPS02 (Oct 2026)

##  Table of Contents

- Maintenance Management

- Overview of Maintenance Management

- Technical Objects

- Equipment
- Functional Locations
- Configuration Control
- Maintenance Bills of Material
- Additional Functions

- Measuring Points and Counters
- Warranties
- Approvals
- Preventive Maintenance

- Task Lists
- Maintenance Planning
- Do Not Release Immediately
- Maintenance Processing

- Maintenance Notifications
- Orders
- Capacity Planning in Plant Maintenance
- Completion Confirmations
- Maintenance History
- Maintenance Projects

- Project Structure (Plant Maintenance)
- Networks (Plant Maintenance)
- Project Management (Plant Maintenance)
- Classic Work Clearance Management
- Information System

- Reporting
- Planning
- Interface to Logistics Information Library
- Data Collection
- Early Warning System
- Additional Plant Maintenance Functions

- Refurbishment Orders (PM) in the MRO Process

- Stock Determination in PM/CS Orders
- Order Processing: Refurbishment of Rotables
- Settings for Refurbishment Orders (PM) in the MRO Process

- Additional Movement Types
- Field Settings for Movement Types
- Spare Parts Class Code in the Material Master
- Converting Planned Orders to Refurbishment Orders
- Notifications for Refurbishment Orders (PM)
- Additional Fields in Refurbishment Orders for the MRO Process
- Confirmation of Refurbishment Orders
- Subcontracting for MRO Processes

- MRO Subcontracting Process
- MRO Subcontracting in Maintenance Orders

- MRO Subcontracting in Refurbishment Orders

- Normal Repair - Complete Subcontracting with Refurbishment Orders
- Normal Repair - Partial Subcontracting at Operation Level with Refurbishment Orders
- Planned Modification
- Unplanned Modification
- Subcontracting for Refurbishment Order in Purchasing
- Goods Receipt for Subcontracting Purchase Order
- Transfer of Subcontracted Parts to Workshop
- Confirmation of Refurbishment Order (Goods Receipt)
- MRP Planning with Refurbishment Orders
- Outbound Delivery for Subcontracting with Refurbishment Order
- MRO Subcontracting in Purchasing

- Subcontract Purchase Requisitions and Purchase Orders
- Serial Number Management in Subcontract Purchase Orders and Purchase Requisitions
- Special Stock for Subcontracting for MRO Processes
- MRO Subcontracting in Outbound Deliveries
- MRO Subcontracting in Goods Movements

- Provision of Parts to Subcontractor
- Receipt of Repaired Parts from the Subcontractor (Goods Receipt)
- Cancellation of Goods Movements
- Subsequent Adjustments
- Subcontracting Monitor
- Material Provision Indicator
- Subcontracting Types
- Subcontracting Scenarios
- RMA Orders in Subcontracting
- Forward Exchange
- Creation of Refurbishment Orders or Purchase Requisitions from MRP Results

- Converting Planned Orders to Subcontracting Purchase Requisitions
- Converting Planned Orders to Refurbishment Orders
- Creation of Subcontracting Purchase Requisitions from MRP
- Stock Determination in PM/CS Orders
- Working with Lists
- Technical Objects

- Technical Objects
- Object Networking (CS-BD/PM-EQM-ON)

- Types of Object Link
- Object Link Master Record
- Creating an Object Link
- Changing an Object Link
- Displaying an Object Link
- Selection of Object Links
- Evaluation of Object Links

- Object Network Display with Network Breakdown and Branch Display
- Evaluation of Particular Types of Link
- Evaluation of Linked and Link Objects
- Maintenance Bills of Material

- Bill of Material (BOM) Categories in Plant Maintenance
- Bill of Material Header
- BOM item
- Creating Bills of Material
- Changes to the Bill of Material
- Changing Bills of Material
- Displaying Bills of Material and Variant BOMs
- Displaying Variant Bills of Material
- Displaying a BOM Using the Structural Display
- Evaluation of Bills of Material
- Allocating a Bill of Material to a Plant
- Measuring Points and Counters

- Measuring Point
- Counter
- Measurement Documents
- Counter-Based Maintenance
- Condition-Based Maintenance
- Entering Measurement and Counter Readings
- Basic Functions

- Creating Measuring Points and Counters

- Creating Measuring Points when Processing a Technical Object
- Creating a Measuring Point Directly
- Creating Counters When Processing a Technical Object
- Creating a Counter Directly
- Classifying a Measuring Point/Counter
- Defining a Measurement Range
- Processing Measuring Points and Counters
- Deactivating and Activating Several Measuring Points and Counters
- Creating Measurement Documents
- Editing Measurement Documents
- Additional Functions

- Transfer of Measurement and Counter Readings

- Defining Data for a Measurement/Counter Reading Transfer
- Repeating a Measurement or Counter Reading Transfer
- Defining a Measurement/Counter Reading Transfer for Copied Location Structures
- Displaying the Transfer Hierarchy for a Key Date
- Generation of Interval Documents
- Working With a Measurement Reading Entry List
- Setting the Total Counter Reading Externally
- Representing Counter Replacement
- Converting Units of Measurement
- Consumption-Relevant Counter-Reading Recording
- Graphics for Measurement Documents
- Reference Measuring Points

- Reference Measuring Point
- Working with Reference Measuring Points
- Processing Reference Measuring Points
- Setting and Displaying Functions in the Measuring Point
- Time Zone Support
- Approvals (CS-SE/PM-EQM-SF)
- Warranties

- Warranty
- Master Warranty
- Warranty Determination
- Defining a Warranty Counter
- Creating a Master Warranty
- Warranty Management
- Warranty Check
- Warranty Claim Processing (LO-WTY)

- Transactions
- Processes in Warranty Claim Processing

- Processing with Postcrediting/Precrediting
- Processing with Authorized Goodwill
- Processing with Recalls/Technical Campaigns
- Processing with Claim Split
- Processing with Parts to be Returned
- Warranty Check
- Posting in Accounting (FI/CO)
- Grouping of Credit Memos
- Warranty Claim: Header, Version/Category, Item/Item Type
- Processing Warranty Claims

- Warranty Claim: Standard Layout

- Available Screen Groups for Screen Layouts
- Creating Customer-Specific Fields
- Including Customer-Specific Screens in Header Area
- Including Customer-Specific Screens on Tab Pages
- Create Warranty Claim Manually
- Find Warranty Claim
- Archiving
- Mass Processing

- Mass Processing: Security Measures
- Mass Processing: Operations
- Defining and Executing Mass Processing Jobs
- Mass processing: Customer exits
- Mass Processing: Logging Messages
- Evaluation of Warranty Claim Data
- Master Data

- Warranty Objects
- Materials
- Partners
- Partner Profiles
- Master Warranties
- Reference Objects
- Catalogs
- Control

- Warranty Claim Types
- Pricing
- Message Determination
- Revenue Account Determination
- CO Account Determination
- Tax Determination
- Copying Control
- VSR Checks
- Action Controls

- Actions
- Program Flow when Calling Actions
- Creating and Including Customer-Specific Actions
- Business Add-Ins (BAdIs)
- PM-PCS Interface (PM-EQM-SF-MPC)

- Technical Objects
- Transfer, measurement and counter readings

- Master Data Call via User Interface
- Converting the Object Key
- Implementation
- Notes about the Function Modules

- Function Module MEASUREM_DOCUM_RFC_SINGLE_001
- Function Module MEASUREM_DOCUM_RFC_SINGLE_002
- Function Module MEASUREM_POINT_RFC_SINGLE_002
- Function Module FUNC_LOCATION_RFC_002
- Data Elements
- Preventive Maintenance

- Task Lists (CS-AG/PM-PRM-TL)
- Maintenance Planning (CS-AG/PM-PRM-MP)
- Inspection Rounds
- Maintenance Order Management

- Notifications (CS-CM-SN/PM-WOC-MN)
- Orders (CS-SE/PM-WOC-MO)
- Overview of the Inspection Checklist Process

- Inspection Checklists for Maintenance Orders
- Inspection Checklists for Maintenance Notifications
- Planning of the Inspection Checklist Process
- Master Data Simulation for Inspection Checklists
- Generating Object Lists
- Generating Inspection Checklists

- Identifying the Inspection Plan
- Generating Inspection Checklists for Maintenance Orders
- Generating Inspection Checklists for Material Components
- Generating Inspection Checklists for Refurbishment Orders
- Generating Inspection Checklists for Maintenance Notifications
- Inspection Checklist Results Recording
- Closing Inspection Checklists
- Capacity Requirements Planning in Customer Service and Plant Maintenance

- Capacity Requirements Planning in Customer Service (CS-SE)

- Process for Capacity Requirements Planning in Customer Service
- Reconciliation of Capacity and Scheduling

- Inclusion of External Operations in Scheduling
- Consideration of Shift Breaks When Planning
- Available Capacity Versions in the Work Center
- Consideration of Existing Capacity Loads
- Capacity Load Records for the Production Work Center
- Calling Up The Planning Table
- Creating Employee Requirements Records (Splits)

- Splitting and Scheduling an Individual Operation
- Creating Employee Requirements Records Automatically Using the System
- Changing Employee Requirements Records Created Automatically
- Deallocation of Requirements
- Change of the Order
- Display and Change of the Available Capacity
- Graphical Monitor
- Capacity Requirements Planning in Plant Maintenance (PM-WOC-CP)

- Process for Capacity Requirements Planning in Plant Maintenance
- Reconciliation of Capacity and Scheduling

- Inclusion of External Operations in Scheduling
- Consideration of Shift Breaks When Planning
- Available Capacity Versions in the Work Center
- Consideration of Existing Capacity Loads
- Capacity Load Records for the Production Work Center
- Calling Up The Planning Table
- Creating Employee Requirements Records (Splits)

- Splitting and Scheduling an Individual Operation
- Creating Employee Requirements Records Automatically Using the System
- Changing Employee Requirements Records Created Automatically
- Dispatching of Requirements
- Change of the Order
- Display and Change of the Available Capacity
- Graphical Monitor
- CS-SDL Interface (CS-SE-SD)

- External Scheduling

- External Scheduling in the Order
- External Scheduling in the Completion Confirmation
- External Scheduling in Maintenance Planning
- External Scheduling in the Graphical Monitor
- Notes on Function Modules

- Function Module PM_ORDER_EXTERN_SCHED_DIALOG
- Function Module PM_ORDER_EXTERN_SCHED_DEFAULT
- Function Module PM_ORDER_EXTERN_SCHED_APPOINT
- Function Module PM_ORDER_EXTERN_BOOK_DEFAULT
- Function Module READ_WORKLOAD
- Function Module PM_ORDER_EXTERN_MASTER_DATA
- Scheduling an Order Externally
- Completion Confirmations

- Completion Confirmation
- Entry of Completion Confirmations for Orders
- Entry Options

- Overall Completion Confirmation

- Using the Overall Completion Confirmation
- Individual Setting of Overall Completion Confirmation
- Data for the Operation
- Screen Areas for Confirmation Data
- Individual Time Confirmation

- Individual Time Confirmation Using Order/Operation Number
- Individual Time Confirmation Using Confirmation Number
- Individual Time Confirmation for a Standing Order
- Collective Entry of Measurement Documents for Order Confirmation
- Collective Time Confirmation
- Proposing Actual Data
- Time Sheet
- PDC Systems
- Time Completion Confirmation

- Confirming Time Data
- Entering a Completion Confirmation for Individual Capacities
- Entering General Data on Attendance and Absence
- List Entry of Time and Additional Data in Time Management
- Time collation
- Time Zone Support
- Confirmation of Material Used
- Confirmation of Measurement and Counter Readings
- Confirmation of Installation and Dismantling Information
- Goods Receipt for Refurbished Material
- Technical Completion Confirmation

- Entering Notification Data Valid for the Whole Order
- Entering Notification Data Valid for the Order
- Entering Notification Data for an Object in the Object List
- Assigning an Existing Notification and Confirming Data
- When are Notification Screens Ready for Input?
- Operation Notification or Header Notification?
- Confirmation of Services
- Confirmation of External Services or External Material
- Cancellation of a Time Completion Confirmation

- Cancelling a Completion Confirmation with Known Number
- Cancelling a Completion Confirmation with Unknown Number
- Mass Cancellation
- Display of Completion Confirmations
- Processing of Incorrect Completion Confirmations
- Cost Determination and Display of Actual Costs
- Decoupling of the Completion Confirmation Processes
- Process: Basic Maintenance Processing
- Compatible Unit Management

- Master Data
- Documents

- Construction Measure
- Compatible Unit Design
- Compatible Unit Work Order
- Compatible Unit Processing
- Technical Information

- Workflow to Create Technical Objects
- Business Add-Ins for Compatible Unit Management
- Transactions Relevant for Compatible Unit Management
- Data Archiving

- Archiving Compatible Unit Designs

- Checks
- Variant Settings for Preprocessing
- Variant Settings for Archiving
- Archiving Construction Measures

- Checks
- Variant Settings for Preprocessing
- Variant Settings for Archiving
- Archiving Compatible Units

- Checks
- Variant Settings for Preprocessing
- Variant Settings for Archiving
- Spatial Asset Management

- Linear Asset Management

- Linear Assets
- Linear Data in Maintenance Documents
- View Dynamic Segments of Linear Data
- Linear Data in Reports
- Mass Changes to Linear Data
- Working with Object Networks

- Object Network Modeling
- Assigning Network Attributes
- List Reports for Object Networks
- Archiving Object Link Data and Object Network Data
- Geographical Enablement Framework

- How to Set Up Go to Map
- Configuration Guide
- Launch Spatial Editor app from Change Equipment or Change Functional Location Transactions
- Manage Geometries: Overview
- Work Clearance Management

- Permit to Work

- General Information

- Work Permit
- Isolation Certificate
- Safety Certificate
- Processing Status Overview
- Work Permit Management Process
- Authorization Objects and Business Roles
- App Extensibility in Permit to Work
- Working with Permit to Work

- Customizing Settings
- Using the Permit to Work Overview
- Working with Work Permits

- Processing Status of Work Permit
- Creating New Work Permit

- Creating Work Permit Independently
- Creating Work Permit with Reference

- Creating with Reference to Maintenance Order and Operation
- Creating with Reference to Work Permit Template
- Creating with Reference to Existing Work Permit
- Creating with Reference to Maintenance Order and Work Permit or Template
- Preparing Work Permit for Approval

- Assigning Maintenance Orders to Work Permit
- Assigning Safety Certificates to Work Permit
- Assigning Isolation Certificates to Work Permit
- Submitting Work Permit for Approval
- Revoking Submission of Work Permit
- Extending Validity of Work Permit
- Testing Work Permit
- Preparing Work Permit for Printing
- Printing Work Permit
- Handing out Work Permit
- Closing Work Permit
- Deactivating Work Permit
- Cancelling Work Permit
- Marking Work Permit for Deletion
- Working with Work Permit Templates

- Creating New Work Permit Template
- Assigning Safety Certificate Templates to Work Permit Template
- Assigning Isolation Certificates Templates to Work Permit Template
- Submitting Work Permit Templates for Approval
- Revoking Submission of Work Permit Template
- Using Work Permit Template as a Reference
- Processing Status Changes in Work Permit Templates
- Working with Safety Certificates

- Processing Status of Safety Certificate
- Creating New Safety Certificate
- Assigning Work Permits to Safety Certificate
- Submitting Safety Certificate for Approval
- Revoking Submission of Safety Certificate
- Printing Safety Certificate
- Processing Status Changes in Safety Certificates
- Working with Safety Certificate Templates

- Creating New Safety Certificate Templates
- Submitting Safety Certificate Templates for Approval
- Revoking Submission of Safety Certificate Template
- Assigning Work Permit Templates to Safety Certificate Template
- Using Safety Certificate Template as a Reference
- Processing Status Changes in Safety Certificate Templates
- Working with Isolation Certificates

- Processing Status of Isolation Certificate
- Creating New Isolation Certificate
- Working with Isolation Items

- Operational Cycle of an Item
- Processing Status of an Item
- Conflict Checks

- Rules-Based Conflicts
- Operational Phase-Based Conflicts
- Adjust Untagging Condition
- Work Permit Related Checks

- Isolation Certificate Processing Check
- Permit Testing Needed for Isolation Test Cycle
- Permit Closure Needed for De‑isolation
- Object Reference Check
- Printing Tags

- Printing Tags for Selected Isolation Items
- Printing All Tags for an Isolation Certificate
- Reprinting Tags
- Sharing of Operational Tag Numbers
- Assigning Work Permits to Isolation Certificate
- Submitting Isolation Certificate for Processing
- Approvals in Isolation Certificate
- Revoking Submission of Isolation Certificate
- Printing Isolation Certificate
- Output Management for Isolation Certificate
- Processing Status Changes in Isolation Certificates
- Working with Isolation Certificate Templates

- Creating New Isolation Certificate Template
- Submitting Isolation Certificate Templates for Processing
- Revoking Submission of Isolation Certificate Template
- Assigning Work Permit Templates to Isolation Certificate Template
- Using Isolation Certificate Template as a Reference
- Processing Status Changes in Isolation Certificate Templates
- Mass Generation of Permit to Work Objects
- Application Logs
- Classic Work Clearance Management

- Architecture
- Order
- WCM Object

- Work Approval
- Application
- Work Clearance Document
- Lineup
- Lockout/Tagout

- Operational Cycle
- Check/Simulation

- Check: Tagged or Untagged
- Check: Completeness and Correctness
- Check: Test Cycle
- Check: Untagging
- Check: Time Frame
- Check: Reference Object
- Check: Conflict
- Operational Protection
- Adjust Untagging
- Clipboard
- List Comparison
- Graphic WCM Planning
- Mobile Processing
- Data Flow
- Mode-Dependent Tagging
- Stepwise Tagging
- Current Operational Condition/Type
- Assignments
- Approvals
- Partner
- Document
- Catalog
- Reference Object and Object List
- Object Services
- Authorizations
- Electronic Signature
- Printing

- Printing the Work Permit
- Printing Operational Lists
- Printing Operational Tags
- User-Specific Settings
- View Profiles for WCM Objects
- List Processing Using Selection Variants
- Order Processing with Work Clearance Management

- Activation of Work Clearance Management for Orders
- Valuation
- Order Processing Without Valuation
- Order Processing with Valuation
- Order Processing with Approval Groups
- Automatic Generation of WCM Objects
- Information System

- Components of the Logistics Information System (LIS)
- Updating of Cost and Quantity Key Figures (PM-IS)

- Example: Cost Distribution on Time Axis and in PMIS/SMIS
- Defining Data Elements
- Extending the Communication Structure
- Definition of Field Catalogs and Info. Structures
- Definition of Update Rules
- Workflow Scenarios
- Workflow: Deactivation of Technical Objects

- Setting up the Workflow in Customizing and BRF plus

- Configuring the Workflow in Customizing
- Configuring the Workflow in the Business Rule Framework plus (BRFplus)
- Configuring Automated and Manual Workflow Steps
- Use Cases for the Workflow: Maintenance Items and Plans
- SAP ArchiveLink - Storage Scenarios PM

- Storage of Outgoing Documents
- Storage of Incoming Documents
- Storage of Incoming Documents
- Storage of Outgoing Documents
- Storage of Incoming Documents
- Storage of Outgoing Documents
- Data Management in Maintenance Management

- Data Archiving in Maintenance Management

- Data Archiving in Plant Maintenance and Customer Service (PM/CS)
- Archiving of Equipment (CS-BD/PM-EQM-EQ)

- Application-Specific Features (CS-BD/PM-EQM-EQ)
- Checks (CS-BD/PM-EQM-EQ)
- Application Customizing (CS-BD/PM-EQM-EQ)
- Dependencies (CS-BD/PM-EQM-EQ)
- Residence Time (CS-BD/PM-EQM-EQ)
- Authorizations (CS-BD/PM-EQM-EQ)
- Calling Up Equipment Archiving (CS-BD/PM-EQM-EQ)
- Displaying Where-Used Lists for Equipment (CS-BD/PM-EQM-EQ)
- Displaying Archived Equipment (CS-BD/PM-EQM-EQ)
- Initial Run Log for Equipment (CS-BD/PM-EQM-EQ)
- Archiving Log for Equipment (CS-BD/PM-EQM-EQ)
- Deletion Program Log for Equipment (CS-BD/PM-EQM-EQ)
- Archiving of Functional Locations (CS-BD/PM-EQM-FL)

- Application-Specific Features (CS-BD/PM-EQM-FL)
- Checks (CS-BD/PM-EQM-FL)
- Dependencies (CS-BD/PM-EQM-FL)
- Residence Time (CS-BD/PM-EQM-FL)
- Application Customizing (CS-BD/PM-EQM-FL)
- Authorizations (CS-BD/PM-EQM-FL)
- Calling Up Functional Location Archiving (CS-BD/PM-EQM-FL)
- Displaying Where-Used Lists for Functional Locations (CS-BD/PM-EQM-FL)
- Performing Matchcode Setup - Functional Locations (CS-BD/PM-EQM-FL)
- Displaying Archived Functional Locations (CS-BD/PM-EQM-FL)
- Initial Run Log for Functional Locations (CS-BD/PM-EQM-FL)
- Archiving Log for Functional Locations (CS-BD/PM-EQM-FL)
- Deletion Program Log for Functional Locations (CS-BD/PM-EQM-FL)
- Archiving of Installed Bases (CS-IB)
- Archiving of Serial Number History (LO-MD-SN)

- Application-Specific Features (LO-MD-SN)
- Checks (LO-MD-SN)
- Application Customizing (LO-MD-SN)
- Dependencies (LO-MD-SN)
- Calling up Serial Number History Archiving (LO-MD-SN)
- Displaying Archived Serial Number Histories (LO-MD-SN)
- Archiving of Measurement Documents (CS-IB-MC/PM-EQM-SF-MPC)

- Application-Specific Features (CS-IB-MC/PM-EQM-SF-MPC)
- Application Customizing (CS-IB-MC/PM-EQM-SF-MPC)
- Dependencies (CS-BD/PM-EQM-SF-MPC)
- Variant Settings for the Initial Run (CS-IB-MC/PM-EQM-SF-MPC)
- Variant Settings for Archiving (CS-IB-MC/PM-EQM-SF-MPC)
- Authorizations (CS-IB-MC/PM-EQM-SF-MPC)
- Calling up Measurement Document Archiving (CS-IB-MC/PM-EQM-SF-MPC)
- Displaying Deletion Flags (CS-IB-MC/PM-EQM-SF-MPC)
- Displaying Archived Measurement Documents (CS-IB-MC/PM-EQM-SF-MPC)
- Initial Run Log for Measurement Documents (CS-IB-MC/PM-EQM-SF-MPC)
- Archiving Log for Measurement Documents (CS-IB-MC/PM-EQM-SF-MPC)
- Archiving Maintenance Notifications (PM-WOC-MN)

- Application-Specific Features (PM-WOC-MN)
- Presettings (PM-WOC-MN)
- Checks (PM-WOC-MN)
- Application Customizing (PM-WOC-MN)
- Dependencies (PM-WOC-MN)
- Residence Time (PM-WOC-MN)
- Authorizations (PM-WOC-MN)
- Calling Up Archiving for Maintenance Notifications (PM-WOC-MN)
- Initial Run Log for Maintenance Notifications (PM-WOC-MN)
- Archiving Log for Maintenance Notifications (PM-WOC-MN)
- Deletion Log for Maintenance Notifications (PM-WOC-MN)
- Archiving of Service Notifications (PM-SMA-SC)

- Application-Specific Features (PM-SMA-SC/PM-WOC-MO)
- Presettings (PM-SMA-SC)
- Checks (PM-SMA-SC)
- Application Customizing (PM-SMA-SC)
- Dependencies (PM-SMA-SC)
- Residence Time (PM-SMA-SC)
- Authorizations (PM-SMA-SC)
- Calling Up Archiving for Service Notifications (PM-SMA-SC)
- Initial Run Log for Service Notifications (PM-SMA-SC)
- Archiving Log for Service Notifications (PM-SMA-SC)
- Deletion Log for Service Notifications (PM-SMA-SC)
- Archiving Maintenance and Service Orders (PM-SMA-SC/PM-WOC-MO)

- Application-Specific Features (PM-SMA-SC/PM-WOC-MO)
- Dependencies (PM-SMA-SC/PM-WOC-MO)
- Technical Data (PM-SMA-SC/PM-WOC-MO)
- Application Customizing (PM-SMA-SC/PM-WOC-MO)
- Setting Deletion Flags/Indicators in the Background - Orders (PM-SMA-SC/PM-WOC-MO)
- Setting Deletion Flags Online - Orders (PM-SMA-SC/PM-WOC-MO)
- Checks (PM-SMA-SC/PM-WOC-MO)
- Authorizations (PM-SMA-SC/PM-WOC-MO)
- Calling up Order Archiving (PM-SMA-SC/PM-WOC-MO)
- Displaying Archived Orders (PM-SMA-SC/PM-WOC-MO)
- Deleting Historical Orders
- Archiving Task Lists (CS-AG/PM-PRM-TL)

- Application-Specific Features (CS-AG/PM-PRM-TL)
- Technical Data (CS-AG/PM-PRM-TL)
- Checks (CS-AG/PM-PRM-TL)
- Change Statuses of Task Lists (CS-AG/PM-PRM-TL)
- Task Lists with Several Change Statuses (CS-AG/PM-PRM-TL)
- Maintenance Task Lists from Previous SAP Releases (CS-AG/PM-PRM-TL)
- Dependencies (CS-AG/PM-PRM-TL)
- Authorizations (CS-AG/PM-PRM-TL)
- Calling Up Task List Archiving (CS-AG/PM-PRM-TL)
- Deleting Task Lists (CS-AG/PM-PRM-TL)
- Deleting Task Lists Without Archiving (CS-AG/PM-PRM-TL)
- Archiving Task List Hierarchies
- Archiving of Maintenance Plans (CS-AG/PM-PRM-MP)

- Application-Specific Features (CS-AG/PM-PRM-MP)
- Setting or Resetting a Deletion Flag
- Setting a Deletion Flag for Several Maint. Plans
- Variant Settings for the Initial Run (CS-AG/PM-PRM-MP)
- Dependencies (CS-AG/PM-PRM-MP)
- Authorizations (CS-AG/PM-PRM-MP)
- Calling up Maintenance Plan Archiving (CS-AG/PM-PRM-MP)
- Log (CS-AG/PM-PRM-MP)
- Displaying Archived Maintenance Plans (CS-AG/PM-PRM-MP)
- Archiving Work Approvals (PM-WCM)

- Application-Specific Features (PM-WCM)
- Application Customizing (PM-WCM)
- Authorizations (PM-WCM)
- Displaying Archived Work Clearance Management Objects (PM-WCM)
- Archiving Applications (PM-WCM)

- Application-Specific Features (PM-WCM)
- Application Customizing (PM-WCM)
- Authorizations (PM-WCM)
- Displaying Archived Work Clearance Management Objects (PM-WCM)
- Archiving Work Clearance Documents (PM-WCM)

- Application-Specific Features (PM-WCM)
- Application Customizing (PM-WCM)
- Authorizations (PM-WCM)
- Displaying Archived Work Clearance Management Objects (PM-WCM)
- Archiving Work Permits and Work Permit Templates Using WCM_PTW
- Archiving Safety Certificates and Safety Certificate Templates Using WCM_PTW_SC
- Archiving Maintenance Work Packs (PM-WOC-MO-PRI)

- Application-Specific Features (PM-WOC-MO-PRI)
- Application Customizing (PM-WOC-MO-PRI)
- Authorizations (PM-WOC-MO-PRI)
- Displaying Archived Maintenance Work Packs (PM-WOC-MO-PRI)
- Data Destruction in Maintenance Management
- End of Purpose
- Data Transfer
- Single Roles in Maintenance Management

- Plant Maintenance (PM)

- Processing of Work Centers
- Displaying of Work Centers
- Evaluation of Work Centers
- Data Transfer / Download Structures
- Technical Objects (PM-EQM)

- Processing of Functional Location
- Displaying of Functional Location
- Processing of Reference Location
- Processing of Equipment
- Displaying of Equipment
- Processing of Bill of Material
- Displaying of Bill of Material
- Processing of Production Resources/Tools
- Displaying of Production Resources/Tools
- Processing of Measuring Points
- Displaying of Measuring Points
- Processing of Measurement Reading Entry List
- Displaying of Measurement Reading Entry List
- Processing of Serial Numbers
- Displaying of Serial Numbers
- Processing of Permits
- Processing of Object Links
- Takeover of Technical Objects for SAP Business Client
- Maintenance Processing (PM-WOC)

- Creation of Notification
- Processing of Notification
- Displaying of Notification
- Processing of Order
- Displaying of Order
- Scheduling of Order
- Processing of Historical Orders
- Processing of Refurbishment Order
- Displaying of Historical Orders
- Processing and Canceling of Completion Confirmation
- Displaying of Completion Confirmation
- Postprocessing of Completion Confirmation
- Resource Planning
- Processing of Measurement Documents
- Displaying of Measurement Documents
- Issuing and Displaying of Permits
- Work Management in Plant Maintenance and Customer Service
- Preventive Maintenance (PM-PRM)

- Processing of Maintenance Plans and Revisions
- Scheduling of Maintenance Plans
- Displaying of Maintenance Plans
- Processing of Task Lists
- Displaying of Task Lists
- Information System (PM-IS)
- Work Clearance Management (PM-WCM)

- Work Clearance Requester
- Work Clearance Planner
- Information Functions for Work Clearance Management
- Safety Engineer
- Maintenance Worker 2
- Generic EAM Functions 2
- SAP Web User Interface for Plant Maintenance

- Personalizing the Web UI
- Quickviews
- Searching using the SAP NetWeaver Enterprise Search
- Selection of Technical Objects from the Structure List
- Technical Objects on the Web User Interface
- Preventive Maintenance on the Web User Interface

- Task List

- Document Assignments in the Task List
- Relationships on the Web UI
- Assigning Execution Stages
- Planning Components and Services Using Purchase Contracts
- Maintenance Plan
- Maintenance Processing on the Web User Interface

- Maintenance Notification

- Changing the Notification Type
- Working with Notification Codes
- Changing the User Status in the Notification
- Maintenance Order

- Maintenance Order Types
- Creating a Maintenance Order
- Working with Operation Data in the Order

- Copying Long Texts to Purchase Requisitions
- Assigning Execution Stages
- Adding Lean Services
- Approving Service Entry Sheets for Lean Services
- Lean Services in the Phase Model
- Allocating Production Resources and Tools
- Adding Components and Services from an External Catalog
- Planning Components and Services Using Purchase Contracts
- Working with the Object List
- Maintenance Order Costing and Reporting

- Costs in Maintenance Orders
- Analyzing Maintenance Order Costs
- Allocating Costs to Maintenance Orders
- Changing the System Status in the Order
- Changing the User Status in the Order
- Main Work in the Maintenance Order

- Has Open Main Work
- Main Work Completed
- Setting the Main Work Completed Date as Reference Date
- Document Assignments in Maintenance Orders
- Managing Bills of Material from the Maintenance Order
- Settle the Maintenance Order
- Relationships on the Web UI
- Notifications and Task Lists in Maintenance Orders
- Safety Plan
- Mass Changes for Maintenance Orders and Operations
- Inspection Checklists
- Maintenance Backlog Management

- System Setup for Planning Buckets
- Planning Bucket Scope
- Status Management for Planning Buckets
- Operational Planning Buckets

- Creating Operational Planning Buckets
- Changing Operational Planning Buckets
- Deleting Operational Planning Buckets
- Event-Based Planning Buckets

- Creating a Maintenance Event
- Assigning Execution Objects to a Maintenance Event
- Checking the Event Relevance of Execution Objects
- Changing a Maintenance Event
- Deleting Event-Based Planning Buckets
- Comparison: Maintenance Event and Revision
- Managing the Maintenance Backlog of a Planning Bucket
- Asset Viewer
- Phase-Based Maintenance Process

- Phase-Based Maintenance Order Types

- Reactive Maintenance

- Overview: Reactive Maintenance Process
- Creating a Reactive Maintenance Order
- Creating a Reactive Maintenance Order from Reference
- Proactive Maintenance
- Processing Contexts
- Maintenance Process Phases

- Initiation
- Screening
- Planning
- Approval
- Preparation
- Scheduling
- Execution
- Post Execution
- Completion
- Phase Control Codes
- Configuring Events to Adapt the Maintenance Process
- Representing Work in Maintenance Orders

- Organizing Internal Maintenance Work
- Organizing External Maintenance Work
- Organizing Internal and External Maintenance Work
- Control Keys in Phase-Enabled Maintenance Orders
- Situation Handling

- Situation Templates in Maintenance Management

- Maintenance Plan
- Maintenance Item
- Maintenance Task List
- Reference Structure Changed
- Maintenance Request Changed
- Artificial Intelligence for Maintenance Management
- Integration of Maintenance Orders and Extended Warehouse Management Solution
- Integration with SAP Asset Performance Management

- System Integration: SAP S/4HANA and SAP APM
- Integration with SAP APM Recommendations

- Prerequisites for Working with SAP APM Recommendations
- Get Recommended Task Lists
- Get Recommended Failure Effects and Failure Modes
- View Recommendation Details
- Integration with SAP APM Assessments
- Integration with SAP APM Indicators
- Integration of the SAP 3D Visual Enterprise Viewer

- Visualization of Technical Objects in the Master Data
- Spare Parts Selection
- Visual Instructions
- Logic for Finding Document Info Records with RH Files
- Settings for Thumbnails and for Converting Image Formats
- Apps for Maintenance Management

- Mass Schedule Maintenance Plans
- Technical Object Breakdowns
- Technical Object Damages
- Maintenance Planning Overview
- Procurement for Maintenance Planner (Purchase Requisition)
- Procurement for Maintenance Planner (Purchase Order)
- Manage Components and Services
- Display Serial Numbers
- Manage Material Serial Numbers
- Display Maintenance Notifications
- Create Maintenance Request

- App Implementation: Create Maintenance Request
- App Extensibility: Create Maintenance Request
- App Extensibility: How to Add Long Text Templates
- Failure Data
- Detection Methods
- How to Assign Priorities to Notification Types
- How to Use Notification Processing Context
- Final Due Date
- Feature Comparison - Request Maintenance and Create Maintenance Request
- FAQs - Maintenance Request
- My Maintenance Requests
- Screen Maintenance Requests
- Manage Maintenance Orders

- App Extensibility: Manage Maintenance Orders (Key User)
- Working with the Order List View
- Creating a Maintenance Order
- Managing Resources in the Maintenance Order
- Working with Task Lists
- Creating Long Texts in the Maintenance Order
- Working with Attachments
- Changing the System Status
- Activating Phase Control Codes
- Analyzing Costs and Settling the Order
- Managing Operation Relationships
- Converting an Order to a Billable Maintenance Order
- Collaborative Maintenance Order
- Manage Maintenance Order Relationships - Network Graph

- Accessing and Opening the Network Graph
- Working with the Graphical Relationship View
- Using the Operations and Graph Overview Panel
- Manage Maintenance Notifications and Orders
- Schedule Material Availability Check

- App Implementation: Schedule Material Availability Check
- Custom Logic for Schedule Material Availability Check App
- How to Perform an ATP Check for Stock Components
- Actual Cost Analysis
- Manage Teams and Responsibilities
- My Inbox
- Maintenance Order Costs
- Request Maintenance
- Manage Workflows for Maintenance Orders
- Report and Repair Malfunction

- App Implementation: Report and Repair Malfunction
- App Extensibility: Manage Malfunction Reports
- App Extensibility: Repair Malfunctions
- App Extensibility: Report Malfunction
- My Inbox - Maintenance Management
- Manage Inspection Checklists
- SAP Apps for Maintenance Master Data

- Display Technical Object
- Process Technical Object

- App Extensibility: Display Technical Object
- App Extensibility: Create Technical Object
- App Extensibility: Change Technical Object
- Process Object Network
- Display Measuring Point
- Process Measuring Point
- Process Measurement Document
- Process Linear Reference Pattern
- Manage Reference Designation Systems
- Manage Industrial Systems

- Import and Export Industrial Systems
- Visibility of the Product Occurrence and Product Individual Tabs
- Validation of Technical Object Hierarchy
- Reference Technical Object

- Manage Reference Equipment

- Define Number Ranges for Reference Equipment Categories
- Assign an Edit Field for a Reference Equipment
- Attachments for Reference Equipment
- Manage Reference Structures
- Manage Technical Object Structures
- SAP Apps for Maintenance Planning and Scheduling

- Display Maintenance Plan
- Process Maintenance Plan

- App Extensibility: Display Maintenance Plan (Key User)
- App Extensibility: Change Maintenance Plan (Key User)
- App Extensibility: Create Maintenance Plan (Key User)
- Manage Maintenance Plans
- Maintenance Plan Scheduling Overview
- Display Maintenance Item
- Manage Maintenance Items

- Compliance
- Mass Editing of Maintenance Items - Manage Maintenance Items
- Mass Editing of Maintenance Items - Find Maintenance Items
- App Extensibility: Manage Maintenance Items App (Key User)
- Display Task List
- Process Task List

- App Extensibility: Display Task List
- App Extensibility: Create Task List
- App Extensibility: Change Task List
- SAP Apps for Maintenance Backlog Management

- Manage Maintenance Planning Buckets (New Version)
- Manage Maintenance Planning Buckets - Old Version (Deprecated)
- Manage Maintenance Backlog
- Maintenance Backlog Overview
- SAP Apps for Maintenance Execution

- Perform Maintenance Jobs

- App Extensibility: Perform Maintenance Jobs (Key User)
- User Roles and Permissions
- Customizing Settings
- Plan and Assign Jobs
- View Job Details
- Post Goods Issues and Returns
- Record Measurements and Counter Replacements
- Record Malfunction Data
- Create Follow-On Notifications
- Record Time Confirmations
- Confirmation of Unplanned Work
- Confirmation Scenarios
- Process Maintenance Notification
- Display Maintenance Order
- Process Maintenance Order
- Create Time Confirmations
- SAP Apps for Finding Technical Objects and Maintenance Execution Data

- Find Technical Object

- App Extensibility: Find Technical Object
- Mass Editing of Technical Objects
- Copy Reference Data to Technical Objects
- View Reference Object and Comparison Fields in Technical Objects
- Find Maintenance Notification
- Find Maintenance Orders
- Find Maintenance Orders and Operations
- Find Maintenance Order Confirmation
- Find Maintenance Task List
- Find Maintenance Task List and Operation
- Find Maintenance Plans
- Find Maintenance Items
- SAP Apps for S/4HANA Output Management

- Manage Work Packs

- Output Management of Multiple Maintenance Orders using Work Pack
- Output Management for Maintenance Orders
- Form Templates for Output Management
- Create Work Pack
- Print Multiple Orders and Operations
- Automatic Attachments for Maintenance Notification/ Maintenance Order/Maintenance Job Packs
- How to Add Additional Email Recipients for Maintenance Job Package Using Custom Logic
- Schedule Output for Maintenance Job Packs
- Schedule Output for Maintenance Orders
- Schedule Output for Maintenance Notifications
- Business Rule Framework Plus (BRF+) to Derive Output
- SAP Apps for Permit to Work

- Create Work Permit Request
- Manage Work Permits
- Manage Work Permit Templates
- Manage Safety Certificates
- Manage Safety Certificate Templates
- Permit to Work Overview
- Manage Isolation Certificates
- Manage Isolation Certificate Templates
- Generate Permit to Work Objects
- APIs for Maintenance Management
- CDS Views for Maintenance Management
- Resource Scheduling

- Information for Key Users

- Business Roles and Catalogs
- Required Work Center Configuration
- When to Set Up Business Users
- Verifying Work Center Usage
- Basic Concepts

- Work Center
- Work Center Team
- Work Center Utilization
- Assigning Individuals to Operations
- Processing Status
- Display Time Period
- Dates in the Maintenance Order and in Resource Scheduling
- Handling of Date Constraints
- Assigning Work Centers to Yourself
- Creating and Managing Views
- Monitoring Key Figures for Your Work Centers
- Where to Check Work Center Utilization in Resource Scheduling
- Showing the Maintenance Orders and Order Operations in Your Work Centers
- Working With Billable Maintenance Orders in Scheduling
- Checking the Readiness Status for Orders and Operations
- Checking the Material Availability Status
- Managing Work Center Utilization

- Visualizing Work Center Utilization Based on Various Attributes
- Moving Order Operations to Another Date or Work Center
- Changing the Available Work Center Capacity
- Working with the Maintenance Scheduling Board

- Screen Layout of the Maintenance Scheduling Board
- Moving Orders and Operations
- Gantt Chart Settings
- Tips and Tricks
- Visualizing Work Center Utilization in a Gantt Chart
- Managing Relationships Between Order Operations

- Creating Relationships Between Order Operations
- Deleting Relationships Between Order Operations
- Working with Offsets for Relationships
- Best Practice: Scheduling Operations with Cross-Order Relationships
- Dispatching Order Operations
- Removing Constraints for Order Operations
- Canceling the Dispatch of Order Operations
- Planning Maintenance Work for Assets

- Finding Maintenance Orders Associated with an Asset
- Working with the Maintenance Schedule for Assets

- Using Views
- Gantt Chart Settings
- Tips and Tricks
- Finding and Using Maintenance Windows
- Scheduling Maintenance Order Operations

- About Schedules
- How Changes Can Affect the Scope of Your Schedule
- Manual and Automatic Scheduling - When to Use What
- Checking the Material Availability Status
- Setting Up a Schedule
- Generating Schedules Automatically with an Application Job
- Scheduling Order Operations Manually
- Scheduling Order Operations Automatically
- Accessing Your Schedules
- Finalizing a Schedule
- Collaborating on a Schedule

- Sharing a Schedule
- Reviewing a Schedule
- Keeping Track of Changes and Comments
- Tracking the Execution of a Schedule

- Key Information for Tracking Schedule Execution
- Schedule Attainment
- When Is an Order Operation Completed?
- Rescheduling With a Reason
- Scheduling Process: Example
- Assigning Operations to a Person Responsible
- Assigning Operations to People

- People Gantt Layout
- How to Assign Operations to People
- How to Unassign an Operation from Individuals
- How to Unassign an Operation from All People
- How to Process Overlapping People Assignments
- Using Filters to Find Missing Assignments or to Find Assigned People
- Setting Up Teams for Work Centers
- Apps for Resource Scheduling

- Resource Scheduling for Maintenance Planners
- Manage Work Center Utilization
- Maintenance Scheduling Board
- Manage Schedules
- Generate Recurring Schedules
- Assign Maintenance Order Operations
- Manage Maintenance Schedule for Assets
- Verify Usage Measurement
- Data Management in Resource Scheduling
- Resource Scheduling FAQ

- Configuration FAQ for Key Users
- General App Use FAQ
- Work Center Utilization FAQ
- Scheduling and Dispatching FAQs
- Relationship FAQ
- Help FAQ
- Status FAQ

# Process Maintenance Order

## Use 

Three apps are provided for processing a maintenance order: Create Maintenance Order, Change Maintenance Order, and Display Maintenance Order. As a maintenance planner, you can create and change orders when a malfunction is detected to define in detail the maintenance tasks that are to be performed on the technical object. You can create a maintenance order for a specific notification or create the maintenance order directly with or without reference to an existing order. When creating or changing a maintenance order, you can either assign existing task lists and notifications or create new ones for the order.

In the maintenance order, you provide all the information needed to plan and execute the maintenance work. This includes start and finish dates, location information, planned materials, and production resources/tools. The system supports you in finding the relevant technical object, choosing the required materials and checking their availability, scheduling the job, and determining the costs.

## Key Features 

If you have the business role Maintenance Planner, you can perform the following tasks:

- Create a maintenance order directly or for a specific notification.
- Create a maintenance order using a template (or reference order) and use checkboxes to specify which data you want to be copied from the reference order to the new order.
- Assign existing task lists and notifications to the order and open the task lists and notifications that are assigned to the order.

You can specify that the status of notifications should depend on the status of the orders to which they are assigned.
- Specify the technical object by using hierarchical structure lists that also provide you with information about assigned materials and components.
- Display, create, and assign documents at header level and operation level.
- Create and change order operations and suboperations and explain the work steps that need to be carried out by entering a short description. You can determine dates, capacity requirements, and costs of the maintenance work and choose the required materials using a catalog.
- Use the scheduling function to determine the actual execution dates, the capacity requirement needed to execute the order, and the date on which a particular material should be available.
- Determine costs and run cost simulations.
- Use system statuses and user statuses to document the progress of the repair work and specify which activities the system or users can carry out for an order or an operation.
- For inspection rounds, enter technical objects and assemblies at operation level and assign measuring points as production resources/tools to the technical objects.
- Print out the shop paper of the maintenance order physically or virtually on the job card and by doing so, transfer the order to the job list. For example, you can even allow shop papers to be printed for orders that have the status created or technically completed. 

Note

It is recommended to complete the SAP S/4HANA Output Control setup before performing any output related tasks. For more information about the setup, see the topic Setup of SAP S/4HANA Output Control.
- Manage print and email output details for output control of maintenance orders by specifying the required print queue for outputs to be printed and providing email details for outputs to be sent by email. The Preview column provides the option to preview the output only after a maintenance order is sent for output.
- Add document attachments and URLs to maintenance orders and provide attachment details such as document type, part, and version. You can also add a description for the attachment. For more information, see Document Assignments in Maintenance Orders.
- Assign documents to a material or service at component level.
- Open quick views to get relevant information about maintenance documents, technical objects, materials, and long texts without having to navigate away from the screen you are working in.
- View and edit the final due date of the maintenance order. If the final due date was changed, you can also view the previous final due date and the original final due date. For more information, see Final Due Date.
- Generate and process inspection checklists. For more information about the prerequisites that need to be fulfilled to use this feature, see Inspection Checklists.
- Create work permits with reference to the maintenance order and manage the work permits that are associated with the maintenance order. For more information, see Creating with Reference to Maintenance Order and Operation.
- Dispatch the order with all its operations, or dispatch individual operations and suboperations. You can also cancel the dispatch of order operations. For more information, see Dispatching and Canceling the Dispatch of Order Operations.
- With the authorization object Compatible Unit Design (/CUM/DSGN), you can decide who can assign a compatible unit design to a maintenance order in the Create Maintenance Order app and the Change Maintenance Order app (W0017). 
- Assign a compatible unit design to a maintenance order if the order type is enabled for Compatible Unit Management. This function is only available if the Compatible Unit (/CUM/MAIN) industry enhancement is active. For more information, see Assigning a Compatible Unit Design to a Maintenance Order.

## Supported Device Types 

- Desktop

EAM - Order (SAP_EAM_BC_ORD)