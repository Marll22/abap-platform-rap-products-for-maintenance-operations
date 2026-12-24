# https://support.sap.com/content/dam/productfeatures/assets/00051/5D8924BC42191EEFB995CD469CE87517/presentations/Manage_Maintenance_Orders_1.pdf

- **Source URL:** https://support.sap.com/content/dam/productfeatures/assets/00051/5D8924BC42191EEFB995CD469CE87517/presentations/Manage_Maintenance_Orders_1.pdf
- **Source Type:** Official Vendor
- **Format:** PDF (extracted text)
- **Retrieved:** 2026-12-23

---

SAP S/4HANA Asset Management in SAP
S/4HANA 2023 OP FPS03
Simplified planning, improved visibility and easier scope
definition for maintenance orders with F5241
January 2025

PUBLIC

---

User experience for plant maintenance order

**

**
**

**

1972
R/2 Plant
Maintenance

1992
R/3 Plant
Maintenance
with SAPGUI

2002
R/3 Plant with
flexible Basic
View with
configurable
Screen layout

2006
Web based
screen with
SAP Portals

2008

2017

Web
application
with
NetWeaver
Web Dynpro
technology

Simplified
search view
with Fiori
technology

2025
New Fiori apps with RAP
oDATA V4 based framework
with huge simplification to
manage daily task of
maintenance planner.

** Most used user interface to manage maintenance orders
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

2

---

Objective

After completing this lesson, you will be able to understand how to use the new
Manage Maintenance Order App (F5241) for S/4HANA Asset Management in
SAP S/4HANA 2023 OP FPS03.
In particular the comprehensive list view with search and filter possibilities will be
shown and the implemented activities will be explained. Additionally the detailed
object page of the maintenance order will be introduced to be able to plan
operations and resources, checking their availability, scheduling the job, and
determining the costs.

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

3

---

Working with the Order List View
Searching and Filtering
Without
and
with
SAP NetWeaver Enterprise Search
You can adapt the Filters
that are displayed in the
filter bar and search and
insert values directly
during the filter adaption
similar to other list views.

You can type an
alphanumerical string in
the Order filter field to
search for one or more
individual maintenance
orders that you want to
display or change

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

If you want to
select multiple
maintenance
orders, open the
input help and
enter an
alphanumerical
string in
the Search field.

4

---

Working with the Order List View
Creating a Maintenance Order
You can create new maintenance orders of different order types and use existing maintenance orders as a template.

To create a new maintenance order and
copy details from an existing order, you
can select one order and choose Create
from Reference. In the popup, you
select the order type and specify which
data is to be copied from the reference
order.
The system creates the new maintenance
order as a copy of the reference order.
The new order is stored in the system
without establishing a relationship to the
order you used as a template.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

To create a
Reactive
Maintenance order,
you need to specify
the accepted
notification on which
the maintenance
order is to be based.
The system copies
all the relevant
reference data from
the notification into
the order.

Creating a Maintenance
Order of Another Order
Type, you need to
specify the order type
and the planning plant.
5

---

Working with the Order List View
Changing the System Status
In the Manage Maintenance Orders app (F5241), you can change the system status of an individual maintenance order or perform a system
status mass change for several maintenance orders.
For a mass change to
simultaneously update the
system statuses of several
maintenance orders you
select several maintenance
orders in the list and choose
the Chang Status
pushbutton.

If you have assigned notifications to a maintenance order and
select one of the following entries in the dropdown list of
the Change Status pushbutton, you can decide what you want
the system to do with the assigned notifications:
•
Complete (Technically)
•
Cancel Technical Completion
•
Complete (Business)
•
Do not execute

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

In the dropdown list, statuses
that must not be set for any
of the selected orders are
greyed out. The system
checks, for each of the
selected orders, whether this
status change is allowed and
only changes the status
where possible.

6

---

Working with the Order Object Page
Content and Navigation

Order Scope

Operations and Resources Costs

Status

History

Order Details
➢
Order Information
➢
Reference Object
➢
Responsibilities
Detailed Description
Dates, Priority and Scheduling
Notification and Objects
Location

Operations
Resources

Phase Control
System Status

Change History

Costs
Account Assignments
Organization
The Operations and Resources section
Settlement Rules
is the central planning page in the new

In the Change History all order
If you process phase-based
related changes are shown, by
maintenance orders with the new
date, time, user, edit type and field
Manage Maintenance Orders app, values.
Manage Maintenance Orders app. You
The Costs section groups all the
you can use Phase Control Codes
find all the answers regarding How you
cost related information at one
to control the movement of orders
the Maintenance Technician has to solve
screen. You can analyse costs that from one subphase to another
to issue.
have been calculated for the
subphase by activating a pre-conThe Operations describe the necessary maintenance order at different
figured control code. In this respect,
The Order Scope is the default landing tasks, planned work time, duration etc.
points in time. The Settlement rule phase control codes are similar to
page in the new Manage Maintenance
provides the receivers and rules
user statuses.
Orders app. You can find all the answers The Resources describes all necessary about when and how the costs are
Furthermore the active System
regarding the typical W-questions; Who, components, services and PRTs for the
to be distributed.
respective operation.
Status will be listed in this section.
What, When, Where and Why.

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

7

---

Working with the Order Object Page
Order Scope
The Order Scope serves as the default
landing page in the new Manage
Maintenance Orders app. Unlike other
order apps, it consolidates all relevant
problem-describing information into this
initial section, providing the Maintenance
Planner with a comprehensive overview,
including:
➢ Reference Object (What)
➢ Responsibilities (Who)
➢ Detailed Description (Why)
➢ Dates and Priority (When)
➢ Location (Where)

Additionally, all assigned Notifications
and Objects are now in this first section.
To maintain page readability, some fields
are hidden but can be toggled using the
Show More / Show Less function.
Moreover, the Manage Maintenance
Orders app is fully adaptable through In
App Extendibility, allowing Key Users to
customize the UI according to their
needs.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

8

---

Working with the Order Object Page
Operations

In the Operations and Resources section, tasks are
maintained as Operations and Suboperations. There are two
methods to manage these operations: the traditional tablebased interface, and a more detailed split-screen view. In
the split-screen view, the Operations table remains
accessible on the left, while a detailed Operations panel on
the right provides additional content. The size of these two
screen areas can be adjusted dynamically.
The following functions are available with FPS03:
➢ Assign and Unassign Technical Objects to Operations
➢ Add Predefined Content as Task List to the Order
➢ Add and Remove Operations and
➢ Maximize the table, for mass data editing

In addition to the table view, the split-screen layout
presents all operation-related fields grouped into
Operation Details, Internal Work, Dates, Resources,
and Status in a single, compact and scrollable panel.
This UI design ensures that users will never lose the
context between the Operation sequence and the
Operation Details and Resources.
Within the split-screen layout, an Operation header
displays all relevant operation information, such as
Dates, Reference Object, and Status, along with
operation-related Phase Control Codes.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

9

---

Working with the Order Object Page
Resources
Similar to Operations also Resources can by managed via table in
the Operations and Resources section below the operations and
via split-screen view where all resource-related content is
available.
Resources are always assigned to a specific order operation (or
suboperation). The value in the By Operation - Filter determines
which resources are displayed on the tab pages and to which
operation a new resource is added.
With FPS03 the following Resource types and functions are
available:
➢ Stock- and Non-Stock Components
▪

Add from Structure List allows you to select the
required spare parts from the structure list of the
reference object associated with the selected operation

▪

Add / Remove manually

➢ Lean Services Items
▪

Add / Remove Service Materials manually

➢ Production Resources/Tools
▪

Add / Remove Materials, Equipment's and
Miscellaneous manually

➢ Checklists can be viewed, if checklists have been created for the

selected order operation or suboperation
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

10

---

Working with the Order Object Page
Costs
Costs play an essential role in the optimized planning of your
maintenance and repair processes, therefore you can analyse
and evaluate the order related costs, differentiated in:
➢ Planned Costs are automatically calculated by the system

during order planning. The system updates the planned costs
whenever costing-relevant information has been changed in
the maintenance order.
➢ Baseline Costs are calculated by the system and document

the extent of the planned costs when the order is approved
or released, depending on the configuration. Baseline costs
cannot be adjusted subsequently, therefore they document
the status of the planned costs at this point in time.
➢ Actual Costs incur as a result of consumption or

confirmation postings, such as goods issues, goods receipts,
time confirmations or approved service entry sheets.
The costs are grouped by their spend category, they provides
an important way of grouping costs and analysing them. For
example, for labour costs or material costs, you can check how
much the planned costs deviate from the actual costs incurred.
The spend categories correspond to the cost element groups
and are predefined in the GL Account Hierarchy, which is
customizable according to the customer needs.

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

Additional to the detailed Cost tab page, the costs are always
displayed in a micro chart at order header section, where the
Actual Costs are evaluated and compared with the Planned
Costs shown in red if expenses exceed the planning.
11

---

Working with the Order Object Page
Costs
Additionally to the analysable order costs, also the order
related Account Assignment fields and the Organization
fields are located in the Costs tap page.
The Settlement Rule is an umbrella term that specifies the
settlement receivers and the rules about when and how the
costs are to be distributed. To create a default settlement rule
for the maintenance order, choose the pushbutton Create
Default Settlement Rule in the header area of the individual
maintenance order. If you have entered all the required data in
Customizing, the system automatically generates the
corresponding distribution rules for the same settlement
receiver.

In the History Ledgers table on the Costs tab page, you can
view which distribution rules for the actual costs have been
posted in which period of the year per ledger. This allows you
to gain an overview of how the actual order costs are
distributed to different settlement receivers. You can view which
percentage of costs have been attributed to specific ledgers.
Moreover, you can see the validity of the distribution rules. This
view is only relevant if you work with parallel ledgers in Asset
Accounting.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

12

---

Working with the Order Object Page
Status
Beside the Status tab page the Phase,
Subphase and Number of Active
Control Codes is always displayed in the
status group at the order header section.
If you process phase-based maintenance
orders with the Manage Maintenance
Orders app (F5241), you can use Phase
Control Codes to control the movement
of orders from one subphase to another
subphase. You can activate a Phase
Control Code for an order header or order
operation (in the operation detail page)
and thereby prevent the maintenance
order or operation from being transitioned
to the specified subphase.
You can filter relevant Phase Control
Codes by the provided filter button at the
top of the table. Relevant are only codes,
which still can be used in the maintenance
order lifecycle based on the actual order
phase, so the code A UTO would be
filtered out in the screen example as not
relevant anymore.
Additional to Phases, Subphases and the Phase Control Codes a list of all active System Status is provided at the bottom of the page.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

13

---

Working with the Order Object Page
Attachments and History
In the Manage Maintenance Orders app (F5241),
you can add attachments to provide the
maintenance technicians with all the information
they need to process their maintenance or repair
work.

You can provide drawings, additional descriptions,
images of the damage, manuals or Web links, for
example. If you have configured your system
accordingly, you can add and view attachments by
selecting the Attachments button on order header
level as well as on order operation or order
component level.
In the History tap page you can find all the
previous updates and modifications made to an
order. It contains a chronological record of all the
changes done, including the date and time of the
change, the person who made the change, and
the values of what exactly was changed.
This feature is important since it allows users to
track the evolution of the maintenance order and
maintain transparency and accountability. It can
be useful in case of discrepancies or conflicts, as it
provides a time-stamped history of all actions and
changes, serving as an audit trail.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

14

---

Working with the Order Object Page
Long Text
In the Manage Maintenance
Orders app (F5241), you can
create Long Texts at order,
operation, and component
level:
➢ You can specify a long text

for the maintenance order
to provide further
information that is relevant
for the repair or
maintenance work.
➢ You can specify a long text

for each order operation,
for example to explain the
work steps that need to be
carried out or to provide
safety-relevant information.
➢ You can specify a long text

for each component and
lean service.
Furthermore you can specify three additional long texts in the Note, Remark, and Comment fields of each
non-stock component, lean service, and external operation. You can determine in Customizing if and how
these long texts should be copied to a purchase requisition that is created for the relevant parts and services.
These texts will be updated accordingly until the purchase order is created.
© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

15

---

Test yourself now

➢

What are the varying methods of order creation currently supported by the
Manage Maintenance Orders app (F5241)?

➢

Can you explain the type of information consolidated on the default landing
page and how this page has been named?

➢

What is the new feature beside the traditional table-based interface for
maintaining Operations and Resources compared to other existing order apps?

➢

What are the different types of costs displayed in the cost section, and how do
they aid in cost analysis throughout the lifecycle of the order?

➢

For which objects can you now create Long Texts and Attachments?

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

16

---

Lesson Summary

You should now be able to explain how you can use the new Manage Maintenance
Order App for S/4HANA Asset Management in SAP S/4HANA 2023 OP FPS03 in
F5241.
SAP Help Portal (Link)
Roadmap item Q1/2025:
Simplified planning, improved visibility and easier scope definition for
maintenance orders (Link)

© 2025 SAP SE or an SAP affiliate company. All rights reserved. ǀ PUBLIC

17