# Configure Plants

- **Source URL:** https://learning.sap.com/courses/customizing-in-sap-s-4hana-asset-management/configure-plants_b9e4cd51-7058-4a6a-ad39-a11acd6febd6
- **Source Type:** Official Vendor
- **Format:** HTML (extracted Markdown)
- **Retrieved:** 2026-12-23

---

- Exploring Architecture and Roles 1 hr 15 min
- Quiz
- Configure Plants 25 min
- Configure Work Centers 25 min
- Quiz
- Creating a new Notification Type 45 min
- Assigning Priorities and Object Information 30 min
- Assigning Catalogs and Catalog Profiles 36 min
- Configuring Fiori Apps 25 min
- Quiz
- Configuring an Order Type 2 hr 5 min
- Configuring Additional Order Functions 30 min
- Material 35 min
- Scheduling 40 min
- Output Control 40 min
- Printing 25 min
- Confirmation and Completion 20 min
- Quiz
- Costing 1 hr
- Settlement 25 min
- Quiz
- Exploring Architecture and Roles 1 hr 15 min
- Quiz
- Configure Plants 25 min
- Configure Work Centers 25 min
- Quiz
- Creating a new Notification Type 45 min
- Assigning Priorities and Object Information 30 min
- Assigning Catalogs and Catalog Profiles 36 min
- Configuring Fiori Apps 25 min
- Quiz
- Configuring an Order Type 2 hr 5 min
- Configuring Additional Order Functions 30 min
- Material 35 min
- Scheduling 40 min
- Output Control 40 min
- Printing 25 min
- Confirmation and Completion 20 min
- Quiz
- Costing 1 hr
- Settlement 25 min
- Quiz

# Configure Plants

Objective

## Plants

#### Business Scenario

You are going to implement SAP S/4HANA Asset Management and therefore you need to configure the already existing logistic plants from an Asset Management perspective.

Step 1: SAP S/4HANA Asset Management (application component: Plant Maintenance) is often only implemented after other components, such as Financial Accounting (FI), Controlling (CO), or Materials Management (MM) have been implemented. This means that the company structure is, for the most part, predefined in the system. Now, the existing structure must be analyzed from a Plant Maintenance perspective and extended to include the maintenance-specific parts.

Step 2: After an in-depth analysis, the organizational units relevant for Plant Maintenance are defined in the system. Maintenance plants (which usually already exist as logistical plants) and maintenance planning plants (planning plants for short) are defined in the company structure.

Step 3: In this step, the maintenance planner groups are assigned to planning plants, and maintenance work centers are assigned to maintenance plants.

### Plant Structure

The organizational levels are structured as follows:

#### Client:

The client is the highest-level element of all the organizational units. It corresponds to a corporate group with several subsidiaries. Within a client, the system always accesses the same database. The subsidiaries, with their own financial statements and balance sheets, are defined as company codes.

#### Controlling area:

From the Controlling perspective one or several company codes are assigned to a controlling area to have common Controlling/Management Accounting over several subsidiaries.

#### Company codes:

The subsidiaries, with their own financial statements and balance sheets, are defined as company codes.

#### Maintenance plant:

In Logistics, the plant is one of the most important organizational units. It usually represents a production unit of a company.

The plant at which the operational systems of a company are installed is called the maintenance plant.

#### Maintenance planning plant:

A maintenance planning plant is the organizational unit in which maintenance requirements are planned. These requirements can either come from your own plant or from another maintenance plant assigned to this maintenance planning plant.

If maintenance work is planned at this plant, the maintenance plant is also the maintenance planning plant (planning plant for short). Locations subdivide a maintenance plant according to location-based criteria, such as site, buildings, and coordinates. A maintenance plant can also be subdivided into plant sections based on responsibility for production. The person responsible for the plant section is the contact person who coordinates production and maintenance (the plant engineer).

#### Maintenance work centers:

The units of capacity in plant maintenance are managed as maintenance work centers. Maintenance work centers are assigned to the respective maintenance plant as workshops.

#### Maintenance planner groups:

The planners of a maintenance planning plant are defined as maintenance planner groups.

#### Organizational unit:

The organizational unit (org unit) is one of the building blocks in Human Resources (HR) to build up an organizational structure. An organizational unit can be assigned to a maintenance work center. This allows you to specify different teams both from a logistical and HR perspectives.

#### Personnel number:

The personnel number is the business object used in HR to describe an employee with all its different data.

#### Business partner:

The business partner in SAP S/4HANA is the mandatory approach to create master data such as persons, groups of persons, and organizations. Examples are customer, vendor, personnel number, and so on. Each personnel number has a mandatory business partner assigned.

#### SAP user:

To log on to an SAP system, every user needs an SAP user, which holds the different logon parameters, the roles combined with access rights, and so on. The SAP user is coupled with the personnel number (and the business partner). So, when a user logs on to an SAP S/4HANA system, all different perspectives and data views of this user are covered.

### Cross-Plant Maintenance

#### Plant-specific planning:

maintenance plant = maintenance planning plant

In most organizational structures, one finds the scenario in which the maintenance requirements are planned in the same plant where the maintenance requirements occur. Additionally, the workshops are assigned to the same plant where the work needs to be carried out. The warehouse is also assigned to the same plant (for example, plant 1010).

#### Cross-plant planning:

Multiple maintenance plants are assigned to a planning plant. For example, in a plant (for example, plant 1020) are needs for maintenance because a technical system there requires maintenance (maintenance plant). All further functions (maintenance planning, order execution, and spare parts storage) are, however, the responsibility of another plant (plant 1010).

#### Other options:

Other options are also conceivable. The planning of a plant's maintenance measures (for example, plant 1030) and the spare parts procurement take place in another plant (plant 1010). However, the tasks are performed by workshops that are available locally.

## How to Configure Plants

## Summarizing Customizing Settings - Plants

#### Access to Customizing

On the SAP Menu screen, choose

Tools → Customizing → IMG → Execute Project → Goto → SAP Reference IMG

#### Menu Paths for Organization Customizing Settings.

The following tables provide menu paths for Organization Customizing settings.

#### Plant Parameters

| Field Name or Data Type | Path |
| Define Plant (not done by PM Project Team) | Enterprise Structure → Definition → Logistics - General → Define, copy, delete, check plant |
(not done by PM Project Team)

| Define Planning Plant | Enterprise Structure → Definition → Plant Maintenance → Maintain maintenance planning plant |
| Assign Planning Plant | Enterprise Structure → Assignment → Plant Maintenance → Assign maintenance planning plant to maintenance plant |
| Define Planner Groups | Plant Maintenance and Customer Service → Master Data in Plant Maintenance and Customer Service → Technical Objects → General Data → Define Planner Groups |
| Storage Location (not done by PM Project Team) | Enterprise Structure → Definition → Logistics - General → Define Location |
(not done by PM Project Team)

| Purchasing Organization (not done by PM Project Team) | Enterprise Structure → Assignment → Materials Management → Assign purchasing organization to plant — / Assign standard purchasing organization to plant |
(not done by PM Project Team)

| Quantity and Value Update for Material Types (not done by PM Project Team) | Logistics - General → Material Master → Basic Settings → Material Types → Define Attributes of Material Types |
(not done by PM Project Team)

| Account Determination (not done by PM Project Team) | Materials Management → Valuation and Account Assignment → Account Determination → Account Determination Without Wizard → Group Together Valuation Areas |
(not done by PM Project Team)

| Inventory Management (not done by PM Project Team) | Materials Management → Inventory Management and Physical Inventory → Plant Parameters |
(not done by PM Project Team)

| Consumption-based Planning (not done by PM Project Team) | Materials Management → Consumption-Based Planning → Plant Parameters → Carry Out Overall Maintenance of Plant Parameters |
(not done by PM Project Team)

| Split Valuation (Refurbishment) | Materials Management → Valuation and Account Assignment → Split Valuation → Activate Split Valuation — / Configure Split Valuation |
| Valuation of Goods (Refurbishment) | Production → Shop Floor Control → Integration → Define Valuation of Goods Received |