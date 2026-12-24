# https://d3u7ubx0okog7j.cloudfront.net/documents/CIL-ERP-EndUserManual_PM_v2.1.pdf

- **Source URL:** https://d3u7ubx0okog7j.cloudfront.net/documents/CIL-ERP-EndUserManual_PM_v2.1.pdf
- **Source Type:** Third-Party (Partner/Community/Technical)
- **Format:** PDF (extracted text)
- **Retrieved:** 2026-12-23

---

Project Passion
End User Manual - Plant Maintenance

End User Manual
Plant Maintenance
Prepared for

---

Project Passion
End User Manual - PM
DOCUMENT MANAGEMENT
Revision History
Version

Date

Author

V1.0

23/08/2021

Adeit Behera/Kiran

V2.0

29/08/2022

Subhransu/Saumya

Tech Mahindra & Coal India Limited

Revision Description

Confidential

Page 2

---

Project Passion
End User Manual - PM

Table of Contents
Introduction ................................................................................................................................ 5
SAP PM Overview ..................................................................................................................... 5
Document Audience ................................................................................................................. 5
Navigation............................................................................................................................... 5
Icon List / Legends .................................................................................................................... 7
Terminology ............................................................................................................................ 8
End User Manual for SAP Plant Maintenance ................................................................................. 11
Capital Repair Maintenance Order ............................................................................................ 11
Create Maintenance Order .................................................................................................. 11
Purchase Requisition Release ............................................................................................... 16
ZPM5 Calibration Process .................................................................................................... 18
Procurement of Assets Under Construction though Material Management ................................. 19
Survey off Process .................................................................................................................. 49
External Refurbishment........................................................................................................... 63
Internal Refurbishment ........................................................................................................... 85
R-Format & ZPM_IE4N Process............................................................................................... 118
PM Notification Process ........................................................................................................ 121
Create Notification ........................................................................................................... 122
Scheduling Of Notification By Maintenance Planner .............................................................. 128
List view of Notification ..................................................................................................... 131
Refurbishment Process.................................................................... Error! Bookmark not defined.
Refurbishment Process in CWS ........................................................................................... 141
Hiring of Services against Rate Contract (Maintenance of Job Contract) ....................................... 146
Maintenance of Overhead Lines ......................................................................................... 146
Glass Fitting for Dumper .................................................................................................... 164
Hiring of Vehicles against Rate Contract................................................................................... 184
CBM Oil Analysis .................................................................................................................. 200

Tech Mahindra & Coal India Limited

Confidential

Page 3

---

Project Passion
End User Manual - PM

Preventive Maintenance………………………………………………………………………………………………………….212
Single Cycle…………………………………………………………………………………………………………………………212
Strategy Based…………………………………………………………………………………………………………………..225
Quality Inspection……………………………………………………………………………………………………………………236
Calibration Maintenance process…………………………………………………………………………………………….248
Power Consumption………………………………………………………………………………………………………………..266
Power Consumption Process………………………………………………………………………………………………266
Power Consumption Report………………………………………………………………………………………………. 268
Solar Power Process………………………………………………………………………………………………………………..269
Solar Power Report……………………………………………………………………………………………………………….…270
Working Hour Upload Process………………….……………………………………………………………………………..272
Diesel Consumption Process……………………………………………………………………………………………………273

Tech Mahindra & Coal India Limited

Confidential

Page 4

---

Project Passion
End User Manual - PM

Introduction
SAP PM Overview
SAP Plant Maintenance (PM) helps businesses support and maintain equipment and systems.
It integrates with other ECC components like Materials Management (MM), Production Planning
(PP), Sales and Distribution (SD), Finance (FI), Controlling (CO), and Human Resources (HR).
SAP PM is comprised of components for the three main activities:
• Inspection - establishes the actual condition of the systems or equipment
• Preventive maintenance - helps to maintain ideal conditions for the system or equipment
• Repair - restores the systems or equipment
SAP PM allows to manage maintenance requests and perform some repairs automatically.

Document Audience
The intended audiences of this document are:
• CIL ERP Core Team for Plant Maintenance
• Subsidiary Subject Matter Expert
• Business End User of Excavation, E & M Dept, at Mine, Regional workshop, Central
Workshop

Navigation
Enter your credentials to login.

You can see the SAP menu divisions of SAP modules, Office, Logistics, Accounting, Human
Resources, Information Systems and tools. Each of these modules are further divided into
sub-modules and most of the work that we will be doing during the course will be within
Accounting or the IMG (Implementation Guide).
The customization is done via IMG (Implementation Guide).

Tech Mahindra & Coal India Limited

Confidential

Page 5

---

Project Passion
End User Manual - PM
Navigation Path: SAP Mail Screen >>> Tools >>> Customizing >>> IMG

Click on the “SAP Reference IMG” button.

Tech Mahindra & Coal India Limited

Confidential

Page 6

---

Project Passion
End User Manual - PM

Icon List / Legends
Icons

Tech Mahindra & Coal India Limited

Description
Continue / Enter
Save
Back
Exit
Cancel
Date and preview period
Confidential

Page 7

---

Project Passion
End User Manual - PM
Go to
Create
Copy
Change
Display
Delimit infotype
Delete
Maintain overview
In descending order
In ascending order
One level up
Expand node
Collapse node
Display evaluation path
Column configurator
Display periods
Display <-> Change
Refresh
Unrelated objects
Icon list/Legend
Insert line
Delete line
Replace
Move
Change sequence

Terminology
The following terms have been used in the compilation of this document:
Term / Abbreviation

Legacy Term

Description

SAP ECC, EHP 8

Nil

EHP 8

Nil

Refer to the SAP core system with slight variances
in definition
Enhancement Packs. SAP releases enhancement
packs aimed at including extra functionality. Often
in HR, the added functionalities of these
enhancement packs are country specific. At time of
writing the current SAP EHP version was EHP8

Tech Mahindra & Coal India Limited

Confidential

Page 8

---

Project Passion
End User Manual - PM
Term / Abbreviation

Legacy Term

Description

Finance (FI)
Controlling (CO)
Material
Management (MM)
Production Planning

Accounting
Accounting
Purchasing
and inventory
Production
Planning
Master data

The financial accounting module in SAP
The management accounting module in SAP
The purchasing and inventory management
module in SAP
The Production Planning module in SAP

Personnel
Administration (PA)
Organizational
Management (OM)
Time Management
(TM)
Payroll (PY)

Org Structure
Time
Management
Payroll

Recruitment (Rec)

Recruitment

E-Separation(e-Sep)

Resignation/
Exit process
Employee selfservice of
CoalNet

Employee Self
Service/Manager
Self Service
(ESS/MSS)
Personnel
Development (PD)

Training &
Development

HR Submodule in which employee master data is
maintained
HR Submodule in which organizational structure
and reporting hierarchy is maintained.
HR Submodule in which employee time
management is done.
HR Submodule in which employee payroll
calculation is done.
HR Submodule in which recruitment activity is
done.
HR Submodule in which employee final exit process
related solution is given.
HR Submodule where employee self-service
activity is done.

HR Submodule
where Learning
service
Organization, Training and event management
activity is done.
LSO stands for Learning service organization, it’s
the higher version of Training and event module.

Learning Service
Organization (LSO)

Training &
Development

BPC

NA

CL-IN

NA

Business Planning and consolidation software for
manpower planning and budgeting.
HR Submodule of Payroll for Claims India Solution

BBP

NA

Business Blue Print

BPML

NA

Business Process Master List

FI-TV

NA

Finance Module: Travel & Expense Management

EIS

EIS

Coal India Executive Information System

HRMS

HRIS/HRMS

Coal India Human Resource Management System

Tech Mahindra & Coal India Limited

Confidential

Page 9

---

Project Passion
End User Manual - PM
Term / Abbreviation

Legacy Term

Description

VC/DC/SC

VC/DC/SC

EP

NA

Vigilance Clearance/ Departmental Clearance/
Safety Clearance
Enterprise Portal SAP

SPR

SPR

Special Performance Report

BADI

NA

‘Business Addins’ used for enhancement via ABAP

LSMW

NA

SAP Legacy System Migration workbench – A
solution for bulk upload of data in SAP.

Tech Mahindra & Coal India Limited

Confidential

Page 10

---

Project Passion
End User Manual - PM

End User Manual for SAP Plant Maintenance
1. Capital Repair Maintenance Order
Create Maintenance Order
I.
II.
III.
IV.
V.

Execute the transaction code IW31.
Enter the Order Type.
Select Priority from the dropdown list.
Enter the Equipment number.
Click the continue/enter button.

VI. Enter the Order description.
VII. Click the HeaderData tab.
VIII. Enter the PMActType.

Tech Mahindra & Coal India Limited

Confidential

Page 11

---

Project Passion
End User Manual - PM

IX.
X.
XI.
XII.

Click the Operations tab.
Select appropriate operation row from the list.
Enter the Operation short Text.
Click General option at the bottom.

Tech Mahindra & Coal India Limited

Confidential

Page 12

---

Project Passion
End User Manual - PM

XIII. Click

icon to define Settlement Rule.

Tech Mahindra & Coal India Limited

Confidential

Page 13

---

Project Passion
End User Manual - PM
XIV. Enter the following details:
•

Cat: Category

•

Settlement Receiver

•

%: Percentage

• Settlement Type
XV. Click the back button.

XVI. Go to Components tab
XVII. Enter the following details:
• Component
•

Reqmnt Qty

•

Batch.

XVIII. Click

button to determine costs.

XIX. Click Costs tab.
XX. Click the Overview tab.
XXI. Check the plan costs and material cost.
Tech Mahindra & Coal India Limited

Confidential

Page 14

---

Project Passion
End User Manual - PM

XXII. Click the Additional Data tab.
XXIII. Enter the following details:
•

WBS Element

• Project Definition
XXIV. Click the save button.

The message will be displayed at the bottom of the screen.
Tech Mahindra & Coal India Limited

Confidential

Page 15

---

Project Passion
End User Manual - PM

2. Purchase Requisition Release
I. Execute transaction code ME54N from SAP command field.
II. Click on Other Purchase Requisition button. A pop-up window appears.

III. Enter Purchase Requisition number.
IV. Click Purch. Requisition radio button.
V. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 16

---

Project Passion
End User Manual - PM
VI. Click on Release cell against appropriate row. A processing message is displayed at the
bottom of the screen.

If an Error occurs (Maintain initiating Plant code in Custom Header),
VII. Click Custom Header tab.
VIII. Click Initiating Plant code.
IX. Press enter.

Tech Mahindra & Coal India Limited

Confidential

Page 17

---

Project Passion
End User Manual - PM

X. Click the Release strategy tab.
XI. Click on the release icon against the code.

Tech Mahindra & Coal India Limited

Confidential

Page 18

---

Project Passion
End User Manual - PM

Procurement of Assets Under Construction though Material
Management
Create AUC Asset
I.
II.
III.
IV.

Execute transaction code AS01 in SAP command field.
Enter Asset Class number.
Enter Company Code.
Press Enter.

V.
VI.
VII.
VIII.

Enter asset description in the Description field under ‘General’ tab.
Enter material quantity in the Quantity field and unit next to it.
Click the Manage Historically option if you want to fetch the details for the future entries.
Click Time-dependent tab.

Tech Mahindra & Coal India Limited

Confidential

Page 19

---

Project Passion
End User Manual - PM

IX. Enter Business Area.
X. Enter Plant code.

Tech Mahindra & Coal India Limited

Confidential

Page 20

---

Project Passion
End User Manual - PM
XI. Click Deprec. Areas.
XII. Enter asset life in years in UseLife column.

XIII. Press Enter.
XIV. Click the save button.

The asset is created. A message is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 21

---

Project Passion
End User Manual - PM
Create Purchase Requisition
To procure the Asset through MM, it is mandatory to create Asset master.
Use following transaction codes as required:
Creation of Asset Master
Display of Asset Master

AS01
AS03

Change of Asset Master

AS02

Creation of PR (Purchase requisition)
Change of PR (Purchase requisition)

ME51N
ME52N

Display of PR (Purchase requisition)

ME53N

I. Execute transaction code ME51N in SAP command field to create PR.
II. Select ZGPR Standard PR option as a document type from the drop-down option on the top
bar.
III. On item level, enter the following details:
•

Select account assignment as ‘A’

•

Enter the short text

•

Total quantity and unit

• Material Group
• Plant / Stor. / PGr
IV. Click Account Assignment tab. Verify the auto-fetched details.

V. Click the Valuation tab.
VI. Enter Valuation Price and quantity next to it.
VII. Click the appropriate checkboxes under ‘Promotion’.

Tech Mahindra & Coal India Limited

Confidential

Page 22

---

Project Passion
End User Manual - PM

VIII. Click the Custom Header tab.
IX. Enter the following details:
•

Type of Procurement

•

Type of Indent

•

Initiating Plant code

•

Duration In Days (CMC/Civil/Other Service)

X. Click the save button to save the details.

Purchase requisition number is generated at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 23

---

Project Passion
End User Manual - PM

Create Purchase Order
I. Enter transaction code ME21N in SAP command field.
II. Change the document type to ZSTD Standard PO from the drop-down menu.
III. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 24

---

Project Passion
End User Manual - PM
IV. Click Org. Data tab.
V. Enter the following details:
•

Purch. Org.

•

Purch. Group

•

Company Code

VI. On item level, enter purchase requisition number that was generated in the previous step.
VII. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 25

---

Project Passion
End User Manual - PM
VIII. Click Customer Data tab.
IX. Enter the Vendor number.
X. Enter the following details:
•

Initiating Plant code

•

Section

•

Contract Status

XI. Click the save button.

Purchase order is created and PO number is displayed at the bottom.
Tech Mahindra & Coal India Limited

Confidential

Page 26

---

Project Passion
End User Manual - PM

Tech Mahindra & Coal India Limited

Confidential

Page 27

---

Project Passion
End User Manual - PM
Display Purchase Order
I. Execute transaction code ME23N SAP command field.
II. Click the Purchase Order menu from the top menu bar.

III. Click Other Purchase Order option.

Tech Mahindra & Coal India Limited

Confidential

Page 28

---

Project Passion
End User Manual - PM
IV. Enter purchase order number generated in the previous step in Pur. Order field.
V. Press Enter.

Purchase order data will be displayed.

In this example, notice that in PO there is not any purchase order history tab in display PO.
In such situation, execute transaction code MIGO; PO history tab will generate.

Tech Mahindra & Coal India Limited

Confidential

Page 29

---

Project Passion
End User Manual - PM

Goods Receipt
I.
II.
III.
IV.

Execute T-code MIGO in SAP command field.
Enter the purchase order number generated in the previous step.
Enter GR goods receipt number.
Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 30

---

Project Passion
End User Manual - PM
V. Click Item Ok checkbox.

VI. Click the Check button. The process completion message is displayed at the bottom of the
page.

Tech Mahindra & Coal India Limited

Confidential

Page 31

---

Project Passion
End User Manual - PM
VII. Click the Post button.

A message is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 32

---

Project Passion
End User Manual - PM
Display Goods Receipts
I. In the document type, select Display option from the drop-down menu.
II. Enter material document number.

III. Press enter.
IV. Click the Purchase Order Data tab to view purchase order history.

V. Double click on the purchase order number.

Tech Mahindra & Coal India Limited

Confidential

Page 33

---

Project Passion
End User Manual - PM

VI. Click the Purchase Order History tab. Purchase order history is displayed.

Invoice Processing
I. Execute transaction code MIRO in SAP command field.
II. Enter the Company Code.
III. Click ok/continue button.

IV. Enter the following details:
•

Invoice date

•

Bus.place/sectn

•

Tax Amount

•
•

Reference
Click the Calulate tax check box.

Tech Mahindra & Coal India Limited

Confidential

Page 34

---

Project Passion
End User Manual - PM
V. Under PO Reference tab, enter Purchase Order number.

VI. Press enter.
VII. Enter Baseline Date.

Tech Mahindra & Coal India Limited

Confidential

Page 35

---

Project Passion
End User Manual - PM
VIII. Click the Tax tab to view tax amount.

IX. Click the Basic Data tab.
X. Copy the Balance amount.

XI. Paste the copied balance amount in the Amount column under ‘PO Reference’ tab.
XII. Press Enter. A message is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 36

---

Project Passion
End User Manual - PM

XIII. Click the Withholding tax tab to enter TDS.

Tech Mahindra & Coal India Limited

Confidential

Page 37

---

Project Passion
End User Manual - PM
XIV. Click the save button to post transaction.

A message is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 38

---

Project Passion
End User Manual - PM
View Purchase Order History
I. Execute t-code MIRO from SAP command field.
II. Click Invoice Document menu on top menu bar.
III. Click the Display option.

IV. Enter Invoice Document No.
V. Enter Fiscal Year.
VI. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 39

---

Project Passion
End User Manual - PM
VII. On item level, double click on the required purchase order number.

VIII. Click the Purchase Order History tab to view the purchase order history.

Report to AUC Asset Explorer
I. Execute t-code AW01N from SAP command field.
II. Enter the Company Code.

III. Enter the Asset number.
IV. Select appropriate Fiscal year.
V. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 40

---

Project Passion
End User Manual - PM

VI. Click the Posted values tab to view posted depreciation values.

Tech Mahindra & Coal India Limited

Confidential

Page 41

---

Project Passion
End User Manual - PM
Settle AUC Asset
I.
II.
III.
IV.

Execute transaction code AIAB from SAP command field.
Enter the Company Code.
Enter the Asset number.
Click the execute button.

‘Settlement AUC’ screen is displayed. Notice that the ‘Status’ of the line item is red.

Tech Mahindra & Coal India Limited

Confidential

Page 42

---

Project Passion
End User Manual - PM
V. Select the line required item.

VI. Click the Enter button.

VII. Enter the following details:
•

Settlement Receiver

•

Receiver Short Text

• %: Percentage
VIII. Click the back button.

Tech Mahindra & Coal India Limited

Confidential

Page 43

---

Project Passion
End User Manual - PM

Notice that the status is in green colour.

Tech Mahindra & Coal India Limited

Confidential

Page 44

---

Project Passion
End User Manual - PM
IX. Select the line item.

X. Click on Settlement button.

A pop-up window will be displayed.
XI. A notification will appear asking if you want to save the changes. Click the Yes button.

The data will be saved and a message is displayed at the bottom.
Tech Mahindra & Coal India Limited

Confidential

Page 45

---

Project Passion
End User Manual - PM

XII. Click the Test Run to uncheck the option.
XIII. Click the Execute button.

The asset transaction is posted and a message is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 46

---

Project Passion
End User Manual - PM

XIV. Execute T-code AW01N to check the asset explorer.
XV. Enter AUC asset number; for example, 990000000011 here.

XVI. Enter final asset number to check if the value column acquisition value has increased; for
example, final asset number 140000000014 here.
XVII. Press enter to see the final settlement details.
Tech Mahindra & Coal India Limited

Confidential

Page 47

---

Project Passion
End User Manual - PM

Tech Mahindra & Coal India Limited

Confidential

Page 48

---

Project Passion
End User Manual - PM

Equipment Survey off Process
Survey off process is used to check the equipment life whether it can be use or not in future.
As per standard business scenario the life of Universal Drilling M/C (UDM) is 8 years &
25000 hrs.

Check Equipment Parameters
I. Execute T-code ZPM_SUROFF in the SAP command field.

II. Enter Company Code.
Note: Optionally, you can enter other fields required.
III. Click the execute button.

Equipment wise survey off report is displayed with Z3 Type notification.

Tech Mahindra & Coal India Limited

Confidential

Page 49

---

Project Passion
End User Manual - PM
IV. Click on Notification number.

In this example, the notification System status as OSNO- Outstanding notification. User Status
SCRT-Survey Off Notification is created.
When a survey off notification is created for any equipment the status of same equipment will
also change.
V. Double click the Equipment number to check the equipment status.

Tech Mahindra & Coal India Limited

Confidential

Page 50

---

Project Passion
End User Manual - PM
VI. Click the back button.

VII. Open the notification in change mode (Tcode-IW22).
The status of notification will change as NOPR-Notification in process & SRIP-Survey Off In
progress.
VIII. Click the release flag.

Tech Mahindra & Coal India Limited

Confidential

Page 51

---

Project Passion
End User Manual - PM
Click the save button. Check the user status for the respective Equipment.

Create the Survey off Report
I. Execute transaction code ZPM_SOR from SAP command field.
II. Enter Notification Number.
III. Click the execute button.

Tech Mahindra & Coal India Limited

Confidential

Page 52

---

Project Passion
End User Manual - PM
IV. Enter the Date if Processing Survey Off.
V. Enter Short text.
VI. Click the save button.

Survey off report is generated. Survey off report number is displayed on the screen.

Tech Mahindra & Coal India Limited

Confidential

Page 53

---

Project Passion
End User Manual - PM
Print Survey off Report
I.
II.
III.
IV.

Execute transaction code ZPM_SOR_FORM in SAP command field.
Enter Notification Number.
Enter Approval Level details as applicable.
Click the execute button.

Print preview of the survey off report is displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 54

---

Project Passion
End User Manual - PM
Change Notification Status
I.
II.
III.
IV.

Execute transaction code IW22 from SAP command field to change the notification status.
Click the Notific. Status button. A pop-up window will be displayed.
Select the status SORA from the list.
Click OK/continue button.

V.
VI.
VII.
VIII.
IX.

Click Additional data 1 tab.
Enter Survey off Approved Date.
Enter Survey off Reference Number.
Click the save button.
Double click the equipment number.

Tech Mahindra & Coal India Limited

Confidential

Page 55

---

Project Passion
End User Manual - PM
Notice that the equipment status is also changed.

When the notification status is changed, the same will be reflected on equipment status.
X. Select the status PGND- PROVISIONAL GROUNDED.
XI. Click Additional data 1 tab.

Tech Mahindra & Coal India Limited

Confidential

Page 56

---

Project Passion
End User Manual - PM
XII. Enter Provisional Grounding Approved Date.
XIII. Enter Provisional Grounding Reference Number.
XIV. Click the save button.

XV. Change the notification Status to EGND-FINAL GROUNDED.

Tech Mahindra & Coal India Limited

Confidential

Page 57

---

Project Passion
End User Manual - PM

XVI. Click Additional data 1 tab.
XVII. Enter Grounding Approved Date.
XVIII. Enter Grounding Reference Number.

Tech Mahindra & Coal India Limited

Confidential

Page 58

---

Project Passion
End User Manual - PM
When the equipment is finally grounded we will do NOCO (Notification closed). After NOCO, the
equipment status will change from AVLB to AVLB DLFL.
Where DLFL is Deletion Flag.
Dynamic selection of Notification User Status can be chose n before EGND (Final Grounded).

Close Notification through click on checked Flag Enter Reference Date and Time then SAVE.

Tech Mahindra & Coal India Limited

Confidential

Page 59

---

Project Passion
End User Manual - PM
WORKFLOW WILL TRIGGERED TO CONCERN TEAM OF MM AND FI.
Go to IE02 and Dismantle the Equipment from Functional Location and Set Deletion flag and
SAVE.

Tech Mahindra & Coal India Limited

Confidential

Page 60

---

Project Passion
End User Manual - PM
Go to T-Code IK02 and Deactivate Measuring Points then SAVE.

Go to T-Code MB21 for Create Reservation for crap.
Enter Movement Type-SRP and Plant then press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 61

---

Project Passion
End User Manual - PM
Enter Scrap material Number, Quantity, SLoc-R004 and Click on SAVE
Enter PM SOR Number and GARN then Continue for SAVE.

Reservation Number will Generated.

Equipment status is updated.

Tech Mahindra & Coal India Limited

Confidential

Page 62

---

Project Passion
End User Manual - PM

External Refurbishment
Dismantle Equipment
I. Execute transaction code ZPM_IE4N from SAP command field .
II. Select the Process of dismantling from drop down option.
III. Enter Sub Equipment number which needs to be dismantled (It automatically fetches its
Parent Equipment & Its Position in the Screen).
IV. Enter the date and time of dismantling.
V. Click on execute icon.
You will get a Screen Showing Details of Dismantled equipment and its Notification created
automatically with type “ZD” (For Installation “ZI” Type Notification is created) .

Tech Mahindra & Coal India Limited

Confidential

Page 63

---

Project Passion
End User Manual - PM
Create PM Notification
I. Execute transaction code IW21 in SAP command field.
II. Enter Notification type.
III. Press Enter.

IV. Enter Equipment number.
V. Enter issue description in the Description field.

VI.
VII.
VIII.
IX.

Scroll down. Enter notification date and time in Notif.date field.
Enter Start/End Dates.
Check the Breakdown option.
Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 64

---

Project Passion
End User Manual - PM

X. On a pop-up window, enter Malfunction start date and Start Malfn (T) time.
XI. Click the ok/continue button.
XII. Click the save button.

The data is saved and notification number is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 65

---

Project Passion
End User Manual - PM

Workflow will trigger.
XIII. Click ok/continue button.
Note: Optionally, you can choose other option by clicking the ‘Choose’ button.

XIV. Enter the Description.
XV. Press Enter.
XVI. Click the new button against Order field.

Tech Mahindra & Coal India Limited

Confidential

Page 66

---

Project Passion
End User Manual - PM
XVII. Click Operations tab.
XVIII. Select CTRL key PM03 for External services and press Enter.

XIX. In the pop-up window, enter the following details:
•

Material group: same as PO which you have created for Ext. Services

•

Purchase Group

• FW Order: Enter the PO number
XX. Click OK/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 67

---

Project Passion
End User Manual - PM
XXI. Click External tab.
XXII. Scroll down and click the Services tab. Enter the following details:
•

Short Text

•

Initial Quantity

•

Initial Rate

XXIII. Click the Costs tab.
Under ‘Overview’ section, estimated costs, planned costs, and actual costs are displayed.

Actual cost will appear after Release of Service Entry Sheet.
XXIV. Click the SAVE button to save the order.
Tech Mahindra & Coal India Limited

Confidential

Page 68

---

Project Passion
End User Manual - PM
Create R-Form
XXV.
XXVI.
XXVII.
XXVIII.

Execute transaction code IW32 from SAP command field.
Enter Maint. Order Number.
Click Order menu from the top menu bar.
Click Print >> Operation Selection option.

XXIX.
XXX.

Select the Operation Activity for which R-Format print is needed.
Click OK/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 69

---

Project Passion
End User Manual - PM
XXXI.
XXXII.

Select the Shop Paper “ZCWS” – CWS R Form from List of Shop Papers.
Click on Print Preview button. You can now save the PDF or print directly.

Print the R-Form.

Tech Mahindra & Coal India Limited

Confidential

Page 70

---

Project Passion
End User Manual - PM
Create Gate Pass
I. Execute transaction code ZMM016 from SAP command field.
II. Click the Create button.

III. Enter the following details:
•

Click on Gate Pass Req. Check box

•

Company Code

•
•

Plant
Department

•

Reason

•

Purchase Order number

• Creator Contact No.
IV. Click appropriate radio button - Returnable/Non-Returnable.
V. Press Enter.
In ‘Ship to Vendor’ section, details will be fetched from PO number.
VI. On Item level, Add row details:
•

Equipment number

•

Material Number w.r.t EQ. No.

•

Sending type

•
•

Expect Return Date
Quantity Unit

•

Remarks (any)

Tech Mahindra & Coal India Limited

Confidential

Page 71

---

Project Passion
End User Manual - PM

I.
II.
III.
IV.

Click the Other Details tab. Enter the details as required.
Click the Ship to Vendor tab. Enter the details as required.
Click on Add Line Item and Enter details as required.
Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 72

---

Project Passion
End User Manual - PM

VII. Click the save button. A confirmation message regarding gate pass creation is displayed.
VIII. Click Yes.

GATE PASS is created. The Gate Pass number is displayed on a pop-up window.

Tech Mahindra & Coal India Limited

Confidential

Page 73

---

Project Passion
End User Manual - PM

Approve/Reject Gate Pass
V.
VI.
VII.
VIII.

Execute transaction code ZMM017 from SAP command field.
Enter Gate Pass number.
Enter Year of Creation.
Click the Decision button.

Check the gate pass details.

Tech Mahindra & Coal India Limited

Confidential

Page 74

---

Project Passion
End User Manual - PM
IX. Select the applicable line items.
X. Click Approve or Reject button as applicable. Approved button is clicked in this example.

The approval message is displayed on the screen. The Gate Pass is approved now.

Tech Mahindra & Coal India Limited

Confidential

Page 75

---

Project Passion
End User Manual - PM

Display Gate Pass
I.
II.
III.
IV.
V.

Execute transaction code ZMM016 in SAP command field.
Enter approved Gate Pass number.
Enter Year of Creation.
Click the Display button.
Click the Print button to take a printout of the Gate Pass.

v
v

Print preview is displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 76

---

Project Passion
End User Manual - PM

Change Gate Pass
I.
II.
III.
IV.

Execute transaction code ZMM018 from SAP command field.
Enter Gate Pass number.
Enter Year of Creation.
Click the Change button.

Tech Mahindra & Coal India Limited

Confidential

Page 77

---

Project Passion
End User Manual - PM
V. Enter Receiving Gate Pass Quantity and Receiving type.
For ex. What’s the Receiving type (For MINE) and Quantity.

Notice in the screenshot below that receiving status is updated as Repaired.
VI. Make the changes as required; for example, Arrival city, Departure city, PM order number.
VII. Click the save button.
VIII. Click the Print icon.
Note: Send only one Quantity to vendor, so it will be received back to mine.

A printable output of Receiving(to MINE) of Gate Pass will be generated.

Tech Mahindra & Coal India Limited

Confidential

Page 78

---

Project Passion
End User Manual - PM

IX. To close a GP, click the close GP option.
X. Click the save button.

Now gate pass is successfully CLOSED. Now you won’t be able to change GP. You can only view
it. It’s a confirmation that Equipment is now in plant(MINE).

Tech Mahindra & Coal India Limited

Confidential

Page 79

---

Project Passion
End User Manual - PM
Create Entry Sheet
I.
II.
III.
IV.

Execute T-code ML81N from SAP command field.
Click on Create icon.
Enter Purchase Order number.
Click the ok/continue button.

V. Enter Short Text or description.
VI. Enter Person Responsible in PRsp. Intern. and PRsp. Extern. fields.
VII. Click the release button (green flag).

VIII. Click on services selection to check the details.
IX. Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 80

---

Project Passion
End User Manual - PM

X. Execute t-code IW32 from SAP command field.
XI. Click Costs tab to check the actual cost. It will be reflect after S.E.S. (service entry sheet).

Settle Order
I. Execute transaction code KO88 from SAP command field.
II. Enter the following details:
• Controlling Area
• Order Number
• Settlement period
• Fiscal Year
Tech Mahindra & Coal India Limited

Confidential

Page 81

---

Project Passion
End User Manual - PM
III. Click the execute button.
Order will be settled.

Change Breakdown Maintenance Order
I. Execute T-code IW32/IW22 from SAP command field.
II. Enter Malfunction End Date and time.
III. Press Enter.

IV. Click the finish flag (chequered) for TECO (Technically Completed).

Tech Mahindra & Coal India Limited

Confidential

Page 82

---

Project Passion
End User Manual - PM

A pop-up will appear. Check the details
V. Click ok/continue button.
VI. Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 83

---

Project Passion
End User Manual - PM
Installment of Equipment
I. Execute transaction code ZPM_IE4N from SAP command field .
II. Select the Process of Installation from drop down option.
III. Enter Sub Equipment number which needs to be Installation, Superord. Equipment,
Sub-Equipment Position.
IV. Enter the date and time of Installation.
V. Click on execute icon.
You will get a Screen Showing Details of Installation equipment and its Notification created
automatically with type “ZD” (For Installation “ZI” Type Notification is created) .

Tech Mahindra & Coal India Limited

Confidential

Page 84

---

Project Passion
End User Manual - PM

Internal Refurbishment
Dismantle Equipment
VI. Execute transaction code ZPM_IE4N from SAP command field .
VII. Select the Process of dismantling from drop down option.
VIII. Enter Sub Equipment number which needs to be dismantled (It automatically fetches its
Parent Equipment & Its Position in the Screen).
IX. Enter the date and time of dismantling.
X. Click on execute icon.
You will get a Screen Showing Details of Dismantled equipment and its Notification created
automatically with type “ZD” (For Installation “ZI” Type Notification is created) .

Tech Mahindra & Coal India Limited

Confidential

Page 85

---

Project Passion
End User Manual - PM

Create PM Notification
XXXIII. Execute transaction code IW21 in SAP command field.
XXXIV. Enter Notification type.
XXXV. Press Enter.

XXXVI. Enter Equipment number.
XXXVII. Enter issue description in the Description field.

XXXVIII. Scroll down. Enter notification date and time in Notif.date field.
XXXIX. Enter Start/End Dates.
XL. Check the Breakdown option.
Tech Mahindra & Coal India Limited

Confidential

Page 86

---

Project Passion
End User Manual - PM
XLI. Press Enter.

XLII. On a pop-up window, enter Malfunction start date and Start Malfn (T) time.
XLIII. Click the ok/continue button.
XLIV. Click the save button.

The data is saved and notification number is displayed at the bottom of the page.
Tech Mahindra & Coal India Limited

Confidential

Page 87

---

Project Passion
End User Manual - PM

Workflow will trigger.
XLV. Click ok/continue button.
Note: Optionally, you can choose other option by clicking the ‘Choose’ button.

XLVI. Enter the Description.
XLVII. Press Enter.
XLVIII. Click the new button against Order field.

Tech Mahindra & Coal India Limited

Confidential

Page 88

---

Project Passion
End User Manual - PM
XLIX. Click Operations tab.
L. Enter Sub-Equipment No. on Equipment tab and press Enter & Save.

Create R-Form
I.
II.
III.
IV.

Execute transaction code IW32 from SAP command field.
Enter Maint. Order Number.
Click Order menu from the top menu bar.
Click Print >> Operation Selection option.

Tech Mahindra & Coal India Limited

Confidential

Page 89

---

Project Passion
End User Manual - PM
V.
VI.

Select the Operation Activity for which R-Format print is needed.
Click OK/continue button.

VII.
VIII.

Select the Shop Paper “ZCWS” – CWS R Form from List of Shop Papers.
Click on Print Preview button. You can now save the PDF or print directly.

Tech Mahindra & Coal India Limited

Confidential

Page 90

---

Project Passion
End User Manual - PM
Print the R-Form.

Tech Mahindra & Coal India Limited

Confidential

Page 91

---

Project Passion
End User Manual - PM
Create Gate Pass
I. Execute transaction code ZMM016 from SAP command field
II. Click the Create button.

III. Enter the following details:
•

Click on Gate Pass Req. check box

•

Company Code

•
•

Plant
Department

• Reason
IV. Click the appropriate radio button as Returnable/Non-Returnable.
V. In Ship to Vendor tab, enter Ship to Place and other vendor details.
VI. Press Enter.

VII. Add a row and enter the following details:
•

Equipment number

•

Material Number: w.r.t EQ. No.

Tech Mahindra & Coal India Limited

Confidential

Page 92

---

Project Passion
End User Manual - PM
•

Sending Type

•

Expect Return Date

•

Quantity Unit

•

Remarks

VIII. Click the save button. A confirmation message will be displayed on the screen.
IX. Click the Yes button.

Tech Mahindra & Coal India Limited

Confidential

Page 93

---

Project Passion
End User Manual - PM

GATE PASS is created.

Approve/Reject Gate Pass
I.
II.
III.
IV.

Execute transaction code ZMM017 from SAP command field.
Enter Gate Pass number.
Enter Year of Creation.
Click the Decision button.

Tech Mahindra & Coal India Limited

Confidential

Page 94

---

Project Passion
End User Manual - PM

V. Check the gate pass details. Click Approve or Reject button as required.

GATE PASS is approved.

Tech Mahindra & Coal India Limited

Confidential

Page 95

---

Project Passion
End User Manual - PM
Print Gate Pass
I.
II.
III.
IV.

Execute transaction code ZMM016 in SAP command field.
Enter approved Gate Pass number.
Enter Year of Creation.
Click the Display button.

V. Click Print button.

Printable output is generated.

Tech Mahindra & Coal India Limited

Confidential

Page 96

---

Project Passion
End User Manual - PM

Change Gate Pass By CWS/RWS
I.
II.
III.
IV.

Execute transaction code ZMM016_N in SAP command field.
Enter approved Gate Pass number.
Enter Year of Creation.
Click the Change button.

V. Now check mark receive Indicator and give some remarks too and save it. E.g Material
received by CWS (this task to be done by CWS).

Tech Mahindra & Coal India Limited

Confidential

Page 97

---

Project Passion
End User Manual - PM

Change Equipment Location
I. Execute transaction code IE02 from SAP transaction code.
II. Enter Install Equipment number.

III. Click the Location tab.
IV. Click on change maintenance plant icon.

Tech Mahindra & Coal India Limited

Confidential

Page 98

---

Project Passion
End User Manual - PM

V. Enter maintenance plant number (CWS/RWS) in MaintPlant field.
VI. Click OK/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 99

---

Project Passion
End User Manual - PM
VII. Click Organization tab.
VIII. Change Planning Plant of the Equipment

IX. Click the save button.
Equipment is successfully installed at CWS.
The status is displayed at the bottom of the page.

Tech Mahindra & Coal India Limited

Confidential

Page 100

---

Project Passion
End User Manual - PM

Create Refurbishment Order by CWS
I.
II.
III.
IV.

Execute transaction code IW31 from SAP command field.
Enter Order Type as ZPM3.
Enter Planning Plant number.
Press Enter.

V. Enter the following details:
•

Planner group

• Maintenance work Center
• Equipment number
VI. Click the release icon (green flag).

Tech Mahindra & Coal India Limited

Confidential

Page 101

---

Project Passion
End User Manual - PM

VII.
VIII.
IX.
X.

Click the save button.
Click the Operations tab.
Enter Operation short text.
Click the save button.

XI. Click the Components tab.
XII. On item level, select Component number and enter Manufacturer Number against each
component.
XIII. Click the Settlement Rule.

Tech Mahindra & Coal India Limited

Confidential

Page 102

---

Project Passion
End User Manual - PM

XIV. Change the cost center of sending plant in the Settlement Receiver column.
XV. Click the back button.
XVI. Click the save button.

Notice that the status settlement rule changed.

Tech Mahindra & Coal India Limited

Confidential

Page 103

---

Project Passion
End User Manual - PM
Time Confirmation of Order
Go to IW41
Enter order no and Continue.
Enter Actual Work Duration and click on Clear open Res and Save.

Tech Mahindra & Coal India Limited

Confidential

Page 104

---

Project Passion
End User Manual - PM
Order Settlement
I.
II.
III.
IV.

Execute transaction code KO88 in SAP command field.
Enter Order number.
Enter Processing type.
Click the Settlement Rule.

Go to IW32 Enter Order no.
Complete the by click on checked flag.
V. Enter Reference date and Reference time.
VI. Click ok/continue button.
VII. Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 105

---

Project Passion
End User Manual - PM
Change Gate Pass
I.
II.
III.
IV.

Execute transaction code ZMM018 from SAP command field.
Enter Gate Pass number.
Enter Year of Creation.
Click the Change button.

V. Enter Receiving Gate Pass Quantity and Receiving type.

VI. Change arrival , Departure city , Enter PM order number also in Others Details tab.
VII. Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 106

---

Project Passion
End User Manual - PM

Gate Pass has been saved.

Display Gate Pass
I.
II.
III.
IV.

Execute transaction code ZMM018 from SAP command field.
Enter Gate Pass number.
Enter Year of Creation.
Click Display button.

Tech Mahindra & Coal India Limited

Confidential

Page 107

---

Project Passion
End User Manual - PM

V. Click the Print icon.

Printable output for sending back to mine is displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 108

---

Project Passion
End User Manual - PM
Change Gate Pass
I. Execute transaction code ZMM018 from SAP command field.
II. Click the Change button.

III. Click the Close GP check option to close the gate pass.
IV. Click the save button.

Gate pass is successfully CLOSED. It will be available only for display and not for any change. It’s
a confirmation that Equipment is now in plant(MINE)

Tech Mahindra & Coal India Limited

Confidential

Page 109

---

Project Passion
End User Manual - PM

Change Equipment By CWS/RWS
I. Execute transaction code IE02 from SAP command field.
II. Enter repaired Equipment number.
III. Press Enter.

IV. Click Structure tab.
V. Click the change install location icon.

Tech Mahindra & Coal India Limited

Confidential

Page 110

---

Project Passion
End User Manual - PM

VI. Enter dismantle time in Inst/DismTime field.

VII. Press Enter and Save it.
You have successfully removed CWS function loc. Now you change plant.

Tech Mahindra & Coal India Limited

Confidential

Page 111

---

Project Passion
End User Manual - PM

VIII.
IX.
X.
XI.

Click Location tab.
Click the change location icon.
Enter the maintenance plant number.
Click ok/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 112

---

Project Passion
End User Manual - PM
I. Click Organization tab.
II. Change Planning Plant of the Equipment

XII. Click the save button.
Repaired Equipment returned back to MINE(Plant) Successfully.

Tech Mahindra & Coal India Limited

Confidential

Page 113

---

Project Passion
End User Manual - PM
Installment of Equipment By Maint. Plant
I. Execute transaction code ZPM_IE4N from SAP command field .
II. Select the Process of Installation from drop down option.
III. Enter Sub Equipment number which needs to be Installation, Superord. Equipment,
Sub-Equipment Position.
IV. Enter the date and time of Installation.
V. Click on execute icon.
You will get a Screen Showing Details of Installation equipment and its Notification created
automatically with type “ZD” (For Installation “ZI” Type Notification is created) .

Tech Mahindra & Coal India Limited

Confidential

Page 114

---

Project Passion
End User Manual - PM
Time Confirmation of Order
Go to IW41
Enter order no and Continue.
Enter Actual Work Duration and click on Clear open Res and Save.

Tech Mahindra & Coal India Limited

Confidential

Page 115

---

Project Passion
End User Manual - PM
Change Breakdown Maintenance Order
I. Execute T-code IW32/IW22 from SAP command field.
II. Enter Malfunction End Date and time.
III. Press Enter.

IV. Click the finish flag (chequered) for TECO (Technically Completed).

Tech Mahindra & Coal India Limited

Confidential

Page 116

---

Project Passion
End User Manual - PM
A pop-up will appear. Check the details
V. Click ok/continue button.
VI. Click the save button.

Order and Notification Closed Successfully.

Tech Mahindra & Coal India Limited

Confidential

Page 117

---

Project Passion
End User Manual - PM

R-Format & ZPM_IE4N Process
VI. Execute transaction code IW21 to create Breakdown Maintenance Notification of Equipment.
VII. Execute transaction code IW22 to create Maintenance Order With reference to Breakdown
Notification.
VIII. Click the Operations tab.

IX. Execute transaction code ZPM_IE4N from SAP command field .
X. Select the Process of dismantling from drop down option.
XI. Enter Sub Equipment number which needs to be dismantled (It automatically fetches its
Parent Equipment & Its Position in the Screen).
XII. Enter the date and time of dismantling.
XIII. Click on execute icon.
You will get a Screen Showing Details of Dismantled equipment and its Notification created
automatically with type “ZD” (For Installation “ZI” Type Notification is created) .

Tech Mahindra & Coal India Limited

Confidential

Page 118

---

Project Passion
End User Manual - PM

XIV.
XV.
XVI.
XVII.

Execute transaction code IW32 from SAP command field.
Enter Maint. Order Number.
Click Order menu from the top menu bar.
Click Print >> Operation Selection option.

XVIII. Select the Operation Activity for which R-Format print is needed.
XIX. Click OK/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 119

---

Project Passion
End User Manual - PM

XX. Select the Shop Paper “ZCWS” – CWS R Form from List of Shop Papers.
XXI. Click on Print Preview button. You can now save the PDF or print directly.

Tech Mahindra & Coal India Limited

Confidential

Page 120

---

Project Passion
End User Manual - PM

PM Notification Process
The Notification process consists of following major activities:
•

A Notification is created or raised by the production department with priority to notify the
maintenance planner regarding the issue or problem detected in the equipment or machine.

•

The notification raised by the production department is received and reviewed by the
maintenance planner. The maintenance planner then resets the priority and releases the
notification to the maintenance department for necessary action.

•

The maintenance engineer receives the notification, reviews it and then cre ates a
maintenance order with reference to the notification (if any external source required to
repair the equipment-e.g. Materials or external services)

•

Once the maintenance engineer performs his work he technically closes the order. With this
the notification is also closed automatically.

•

Then this order sent to FI for cost settlement and business completion.

The following priorities are available for raising the notification.
PRIORITY
DESCRIPTION
COMMENTS
1
2

VERY HIGH
HIGH

TO ATTEND IN ONE DAY
THREE DAYS

3

MEDIUM

SEVEN DAYS

4

LOW

FOURTEEN DAYS

Depending on the nature of the job, the notification has been categorized into different types.
The following notification types are available.
NOTIFICATION TYPE DESCRIPTION
COMMENTS
E2(E&M)/ H2(Excv)

BREAKDOWN
NOTIFICATION

Z1

MAINTENANCE-CWS/RWS

Z2

PREVENTIVE MAINTENANCE

A PREVENTIVE MAINTENANCE
NOTIFICATION IS RAISED FOR SCHEDULE
MAINTENANCE OF AN EQUIPMENT

Z3

SURVEY OFF/GROUNDING

A SURVEYOFF/GROUNDING
NOTIFICATION IS RAISED FOR
SURVEYOFF-GROUNDING OF AN
EQUIPMENT

Tech Mahindra & Coal India Limited

A BREAKDOWN NOTIFICATION IS RAISED
WHEN AN EQUIPMENT IS IN
BREAKDOWN STATE.

Confidential

Page 121

---

Project Passion
End User Manual - PM
Z4

All Department
Maintenance

Z5
Z6

Calibration Maintenance
Condition Based

ZD
ZI

Uninstall Sub Assembly
Install Sub Assy

Create Notification
A defect or malfunction has occurred and you create a Breakdown Notification. You enter a brief
description of defect, technical object (Functional Location / Equipment) on which defect has
occurred.
Access the transaction choosing one of the following navigation options:
SAP menu
Logistics →Plant maintenance → Maintenance processing -→
Notification → Create (General)
Transaction code

IW21

On the screen Create PM Notification: Initial Screen, make the following entries:
Field name

Description

Notification type

R/O/C

User action and values

Comment

R

E2/H2

Notification type E2/H2 is for
Breakdown reporting.
Select from dropdown list (F4
help for the field).

I. Enter Notification type from the search list.
II. Click ok/continue button.

III. Enter the following entries as specified in the table below and depicted in the screen shots:
Tech Mahindra & Coal India Limited

Confidential

Page 122

---

Project Passion
End User Manual - PM
(Note: In the table, in column “R/O/C” ; “R” = Required, “O” = Optional, “C” = Conditional)
Field Name

Description

R/O/
C
R

User Action and
Values
Enter a short text.

Comments

Notification
(short text)

Notification short
text (or title of the
PM notification)
Functional
Location number
for which the
notification refers
Equipment
number for which
the notification
refers (reference
object)
Long text
description

O

Enter a functional
location number, if
known or select from
F4 help.
Enter an equipment
number, if known or
select from F4 help.

Can be determined
from the equipment

O

Enter a long text for
detail explanation of
defect or entering
comments.

Planner Group Group responsible
for planning tasks

R

Enter department and
maintenance plant.

Main Work
Ctr

Work center
responsible for
the completion of
the maintenance
tasks
Person who
reported
request/problem
Date and time the
request/problem
was noted
Indicator for
breakdown

R

Enter a work center
and maintenance
plant.

It is also used for
entering comments at
any stage of
notification processing
by different persons.
The person name and
time is logged with
each comment.
Will be automatically
determined from the
reference object.
Will be automatically
determined from the
reference object.

Malfunction (out
of service) Start
date & time

C

Funct
Location

Equipment

Description

Reported By

Notif. Date

Breakdown

Malfunction
Start

Tech Mahindra & Coal India Limited

R

Long text is available,
if needed.

O

R

NA

Defaults to current
date and time.

Check the indicator if
equipment is out of
service.
Defaults to current
date and time.

Used for technical
reporting.

Confidential

Is editable if reporting
the BD at a later time.

Page 123

---

Project Passion
End User Manual - PM
Malfunction
End

Malfunction (Out
of service) end
date & time
Req Start
Date& time at
O
which processing
of the notification
is to start.
Priority
The key in this
R
field indicates the
Notification job
priority
Req End Date Date & time on
O
which the
processing of the
notification is to
be completed.
IV. Enter short description of notification.
V. Enter Equipment number.
VI. Press Enter.

Tech Mahindra & Coal India Limited

NA at this stage.

Enter date and time as
per your requirement.

Should be done by
MTP at the time of
Notification
scheduling.

Select code from drop
down list

Enter date and time as
per your requirement.

Confidential

Should be done by
MTP at the time of
Notification
scheduling.

Page 124

---

Project Passion
End User Manual - PM
A pop-up window will be displayed containing information about number of notifications
created and completed. It also provides information regarding number of orders created and
completed for that equipment. An object information pop up screen will appear, containing
information malfunction date and time and work center data will copied from equipment
master.
VII. Click

icon.

The exact functional location and equipment will appear in the Reference Object fields of
Notification header.
VIII. Enter Description.
IX. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 125

---

Project Passion
End User Manual - PM

A message is logged with the Date and time of log and the User name who logged the message.
X. Select appropriate Priority from the drop-down menu.
XI. Check the Breakdown indicator if Equipment is out of service.
XII. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 126

---

Project Passion
End User Manual - PM
XIII. Click Yes to specify dates (Required Start and End dates) as per the priority definition, Since
Breakdown indicator was selected, system will ask to confirm the Malfunction start date and
time (defaulted as current date/time).
XIV. Click

to accept.

XV. Click the save button in the standard toolbar to save the notification.

The notification will be saved with a message in the message bar at bottom stating the
notification number.

Tech Mahindra & Coal India Limited

Confidential

Page 127

---

Project Passion
End User Manual - PM

Scheduling Of Notification By Maintenance Planner
Maintenance Planner will schedule the dates for A, B,C & D priority for any notification type to
prevent the notification clashing with the oncoming preventive schedule of the defective
equipment if any in the nearest future.
In other words, if any preventive maintenance of same equipment/ system is falling due within
the priority period for breakdown job completion, then Maintenance Planner can reschedule the
PM or plan the breakdown maintenance along with PM by changing the required start & end
dates of breakdown notification, to reduce over-all downtime of equipment/ system.

Step-by-step Process
Access the transaction choosing one of the following navigation options:
SAP menu

Logistics → Plant maintenance → Maintenance processing → Notification
→ Change

Transaction
code

IW22

On the screen Change PM Notification: Initial Screen, make the following entries:
Field
Name
Notificatio
n

Description

R/O/C

Number of the
R
notification to be
changed / updated

User Action and
Values
Enter the
notification
number

Comments

Press ENTER key

Alternately, click on the
green check mark icon
or press the Notification
button.

I. Enter Notification number.
II. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 128

---

Project Passion
End User Manual - PM
III. Edit the Required Start and Required End dates as per requirement of job scheduling
maintenance planner.

IV. Click the release icon (green flag) to release the notification.

The Notification status changes to NOPR (Notification in process) .

Tech Mahindra & Coal India Limited

Confidential

Page 129

---

Project Passion
End User Manual - PM

V. Click the save button.

The notification will be saved.

Tech Mahindra & Coal India Limited

Confidential

Page 130

---

Project Passion
End User Manual - PM

List view of Notification
To view the list of created notification within a particular date follow the path given below.
SAP menu
Logistics → Plant maintenance → Maintenance processing →
Notification → List Editing →Change
Transaction code

IW28

On the screen Change PM Notification: Initial screen. Make the following entries:
Field
Name
Notificatio
n type

Notificatio
n date

Description
Notification
type to be
entered

Notification
date to and
date from

R/O/
C
R

R

User Action
and Values
Enter the
notification
type

Comments

Press ENTER
key

Alternately, click on the green

Enter Date

Date of creation of Notification
from and to is provided to pull the
notification created, processed and
completed within the date frame
provided

check mark icon
or press the
Notification button.

I. Enter Notification type.
II. Enter Notification date.
III. Click the execute icon. It will display a list of notifications.

Tech Mahindra & Coal India Limited

Confidential

Page 131

---

Project Passion
End User Manual - PM
IV. Double click the required notification number.

A notification will be displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 132

---

Project Passion
End User Manual - PM

Breakdown Notification with Maintenance Order
Make Breakdown Maintenance Notification (H2)
I.
II.
III.
IV.

Execute transaction code IW22
In Notification description field, enter Cause of Failure.
Click the release button (green flag).
Click the save button.

Create Order against Notification
I.
II.
III.
IV.

Execute transaction code ZPM1 from SAP command field.
Click create new button.
Enter Order Type as ZPM1.
Click ok/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 133

---

Project Passion
End User Manual - PM

V. Click the Operations tab.
VI. On item level, enter:
•

Operation Short Text

•

Work

•

Durations for Maintenance

Tech Mahindra & Coal India Limited

Confidential

Page 134

---

Project Passion
End User Manual - PM
VII. Click the Components tab.
VIII. Enter the following details:
•

Required material number

•

Quantity

•

Item Category(L/N)

•
•

Storage Location
Batch

IX. Click the SAVE button. Order number is displayed at the bottom.

Tech Mahindra & Coal India Limited

Confidential

Page 135

---

Project Passion
End User Manual - PM

Release the Order
I. Execute transaction code IW32 from SAP command field.
II. Click the release button (green flag) to release the order and Save.

Tech Mahindra & Coal India Limited

Confidential

Page 136

---

Project Passion
End User Manual - PM
Open Maintenance Order
I. Execute transaction code IW32 from SAP command field.
II. Enter Order number.
III. Press enter.

IV.
V.
VI.
VII.

Click Operations tab.
Enter operation description which you going to do
Enter time in Work column.
Enter Number of Persons worked.

VIII. On item level, add quantity.
IX. Enter item category as 'L'.
X. Enter Plant code and Storage Location.

Tech Mahindra & Coal India Limited

Confidential

Page 137

---

Project Passion
End User Manual - PM

Click the save button. The Order is saved.

After all the operation completed we need to do Time Confirmation.

Tech Mahindra & Coal India Limited

Confidential

Page 138

---

Project Passion
End User Manual - PM
Time Confirmation and TECO order
I. Execute transaction code IW41 from SAP command field.
II. Enter Order number.
III. Press enter.

Enter Actual Work Duration and click on Clear open Res and Save.

Tech Mahindra & Coal India Limited

Confidential

Page 139

---

Project Passion
End User Manual - PM

IV. Go to IW32, Enter Order No and press enter.
V. Enter Reference date and time of TECO order.
VI. Click ok/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 140

---

Project Passion
End User Manual - PM
Notice the status marked as TECO – Technically Completed.

In upper process we see the defective engine Material no. 5300000030 and Serial no. 12QRE243
will received by CWS and gives a repaired engine to mine (9667).

Refurbishment Process in CWS
Create Order
XVII.
XVIII.
XIX.
XX.

Execute transaction code IW31 from SAP command field.
Enter Order Type as ZPM3.
Enter Planning Plant number.
Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 141

---

Project Passion
End User Manual - PM
XXI. Enter the following details:
•

Planner group

•

Maintenance work Center

• Equipment number
XXII. Click the release icon (green flag).

XXIII.
XXIV.
XXV.
XXVI.

Click the save button.
Click the Operations tab.
Enter Operation short text.
Click the save button.

XXVII. Click the Components tab.
XXVIII. On item level, select Component number and enter Manufacturer Number against each
component.

Tech Mahindra & Coal India Limited

Confidential

Page 142

---

Project Passion
End User Manual - PM
XXIX. Click the Settlement Rule.

XXX. Change the cost center of sending plant in the Settlement Receiver column.
XXXI. Click the back button.
XXXII. Click the save button.

Notice that the status settlement rule changed.

Tech Mahindra & Coal India Limited

Confidential

Page 143

---

Project Passion
End User Manual - PM

Time Confirmation of Order
Go to IW41
Enter order no and Continue.
Enter Actual Work Duration and click on Clear open Res and Save.

Tech Mahindra & Coal India Limited

Confidential

Page 144

---

Project Passion
End User Manual - PM
Order Settlement
VIII.
IX.
X.
XI.

Execute transaction code KO88 in SAP command field.
Enter Order number.
Enter Processing type.
Click the Settlement Rule.

Go to IW32 Enter Order no.
Complete the by click on checked flag.
XII. Enter Reference date and Reference time.
XIII. Click ok/continue button.
XIV. Click the save button.

Tech Mahindra & Coal India Limited

Confidential

Page 145

---

Project Passion
End User Manual - PM

Hiring of Services against Rate Contract (Maintenance of
Job Contract)
Maintenance of Overhead Lines
Create Purchase Requisition
I. Execute transaction code ME51N from SAP command field.
II. Select a Document Type from the drop down menu.
III. On header level, enter the following details:
•

Account Assignment Category

•

Item Category

•

Purchase Group

•

Short Text- Maintenance of Overhead Lines

IV. On item level, enter the following details:
•

Select Service Number

•
•

Quantity
Plant

Release Purchase Requisition
I. Execute transaction code ME54N from SAP command field.
Relevant information from PR will be exported to E-Procurement Portal.
Bidding process @ Subsidiary HQ level with relevant information from purchase requisition .

Tech Mahindra & Coal India Limited

Confidential

Page 146

---

Project Passion
End User Manual - PM
Create RFQ
I.
II.
III.
IV.
V.
VI.

Execute transaction code ME41 from SAP command field.
Enter Quotation Deadline date.
Enter purchasing organization code in Purch. Organization field.
Click Reference to PReq button.
Enter purchase requisition number in Purch.Req. field.
Enter Purchasing Group code.

Note: Post bidding process, import relevant information from E-Procurement Portal to SAP RFQ
and RFQ document will be created automatically in the background.
VII. Click the vendor address button.
VIII. Enter the vendor details on item level.

Maintain Quotation
In this step, quotation of different bidders should be maintained. This step is also handled
automatically in the background.
Tech Mahindra & Coal India Limited

Confidential

Page 147

---

Project Passion
End User Manual - PM
I. Execute transaction code ME47 from SAP command field.
II. Click Item on the top menu bar.
III. Click Services.

IV. On services level, enter Gross Price.
V. Click the save button.

Compare Quotation
This step is created automatically by SAP ECC in the background.
I. Execute transaction code ME49 from SAP command field.
II. Enter Purchasing Organization code.
III. Enter Quotation range.
IV. Click the execute icon.

Tech Mahindra & Coal India Limited

Confidential

Page 148

---

Project Passion
End User Manual - PM

Price comparison list is displayed.

Create Contract w.r.t. RFQ/Purchase Requisition
I. Execute transaction code ME31K from SAP command field.
II. Enter the following details:
•
•

Vendor
Purchasing Organization

•

Document/Agreement Type

•

RFQ No.

•
•

Validity of the Rate Contract
Target Value

•

Purchasing Group

• Account Assignment Category
III. Click Reference to PReq button.
IV. Enter Purchase Requisition number.
V. Click on ok/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 149

---

Project Passion
End User Manual - PM

VI. Enter Validity Start date and Validity End date.
VII. Enter Target Value.

VIII. Click on select all button.
IX. Click on Adopt + Details button.

X. Enter Tax Code.

Tech Mahindra & Coal India Limited

Confidential

Page 150

---

Project Passion
End User Manual - PM

Release Contract
I. Execute transaction code ME35K from SAP command field.
II. Release Contract.
III. Release codes as per the release strategy.
IV. Enter document number.
Note: As per the release procedure all the authorities will release the Contract

Create Purchase Order w.r.t contract
I. Execute transaction code ME21N from SAP command field.
II. Enter Document Type, Contract Number, Quantity, Account Assignment Category, Outline
agreement Number and item number.

Tech Mahindra & Coal India Limited

Confidential

Page 151

---

Project Passion
End User Manual - PM

III. Click the Service selection tab to adopt services from contract.

Release Purchase Order
Transaction code - ME29N
As per the release procedure all the authorities will release the PO.

Create Maintenance Order w.r.t PO
User (E&M Dept.) will create Maintenance Order as per the need on Technical Objects
(Functional Location/Equipment)
I. Execute transaction code IW31 from SAP command field.
II. Enter functional location in Func. Loc. field.
III. Press Enter.

Tech Mahindra & Coal India Limited

Confidential

Page 152

---

Project Passion
End User Manual - PM

IV.
V.
VI.
VII.
VIII.

Enter Order description.
Enter Maintenance work center code.
Enter Basic Start and Basic Finish dates.
Enter Functional Location.
Enter Work Center / Plant code.

Tech Mahindra & Coal India Limited

Confidential

Page 153

---

Project Passion
End User Manual - PM
IX. Click the Operations tab.
X. Enter required details.
XI. Click the save button.

The maintenance order is created and a message is displayed at the bottom.

Create Service Entry Sheet
I.
II.
III.
IV.
V.

Execute transaction code ML81N from SAP command field.
Create Service Entry Sheet w.r.t PO created.
Select Account Assignment Category.
Assign Maintenance Order.
Click the save button.

VI. Select required item from the list.
Tech Mahindra & Coal India Limited

Confidential

Page 154

---

Project Passion
End User Manual - PM

Release SES
I.
II.
III.
IV.

Execute transaction code ML81N from SAP command field.
Enter the Entry Sheet number.
Enter Release Code as per Release Strategy.
Click the execute button.

Tech Mahindra & Coal India Limited

Confidential

Page 155

---

Project Passion
End User Manual - PM

Release entry sheet is displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 156

---

Project Passion
End User Manual - PM

Invoice Receipt against Service Entry Sheet
I. Execute transaction code MIRO from SAP command field.
II. Enter the following details:
•

Invoice Date

•

Service Entry Sheet in reference

•

Service Entry Sheet Number

Tech Mahindra & Coal India Limited

Confidential

Page 157

---

Project Passion
End User Manual - PM

III. Click the Payment tab.
IV. Enter the Baseline Date.

V. Click the save button. Data entry line items are listed.

Tech Mahindra & Coal India Limited

Confidential

Page 158

---

Project Passion
End User Manual - PM

Payment
I. Execute transaction code F110 from SAP command field.
II. Enter Accounting Document Number.
III. Press Enter.
The payment run is carried out and the automatic payment procedure is completed.

Check Vendor Open Item Balance
I. Execute transaction code F110 from SAP command field.
II. Enter Run Date.
Status is displayed under Status tab.

Tech Mahindra & Coal India Limited

Confidential

Page 159

---

Project Passion
End User Manual - PM

III. Click the Parameter tab.
IV. Enter details:
•

Posting Date

•

Docs entered up to date

•

Company code where payment needs to be generated

V. Click Free Selection tab.
VI. Select Document in Field Name.
VII. Enter invoice document number in the Value field.

Tech Mahindra & Coal India Limited

Confidential

Page 160

---

Project Passion
End User Manual - PM

VIII. Click Additional Log tab.
IX. Select the required parameters in Required logging time section.
X. Enter the Vendor number to whom we want to pay.

XI. Click the Proposal tab.
XII. Click the Start Immediately check box if the payments needs to be made immediately.

Tech Mahindra & Coal India Limited

Confidential

Page 161

---

Project Passion
End User Manual - PM

Check the proposal log.

XIII. Click Payment Run button.
XIV. On a pop-up window, enter Start Date.
XV. Click the Start Immediately checkbox.

Tech Mahindra & Coal India Limited

Confidential

Page 162

---

Project Passion
End User Manual - PM

The payment document is generate. Check the payment log accordingly.

Tech Mahindra & Coal India Limited

Confidential

Page 163

---

Project Passion
End User Manual - PM

Payment run executed and payment has been made.
Check the cleared item in FBL1N transaction code.

Glass Fitting for Dumper
Create Purchase Requisition (PR)
I. Execute transaction code ME51N from SAP command field.
II. Enter the following details:
•

Document Type – ZCNT

•
•

Account Assignment Category
Item Category

•

Purchase Group

•

Short Text- Glass fitting for Dumper

•
•

Select Service Number
Quantity

•

Plant

Tech Mahindra & Coal India Limited

Confidential

Page 164

---

Project Passion
End User Manual - PM

Release Purchase Requisition
Transaction code - ME54N
Relevant information from PR will be exported to E Procurement Portal
Bidding process @ Area level with relevant information from purchase requisition

Create RFQ
I. Execute transaction code ME41 from SAP command field.
II. Enter the following details:
•
•

Doc Type
Quotation Deadline

•

Purchase Requisition No.

•

Purchasing Organization

•

Purchase Grp

Tech Mahindra & Coal India Limited

Confidential

Page 165

---

Project Passion
End User Manual - PM

Maintain Quotation
I. Execute transaction code ME47 from SAP command field.
II. Click Item from the top menu bar.
III. Click the Services option.

IV. Enter Gross Price for respective line item.
V. Click the save button.

Compare Quotation
I. Execute transaction code ME49 from SAP command field.

Tech Mahindra & Coal India Limited

Confidential

Page 166

---

Project Passion
End User Manual - PM

Create Rate Contract w.r.t RFQ/Purchase Requisition
I. Execute transaction code ME31K from SAP command field.
II. Enter the following details:
•
•

Vendor
Purchasing Organization

•

Document/Agreement Type

•

Purchasing Group

• Account Assignment Category
III. Click on Reference to PReq button.
IV. Enter the following details in the pop-up window:
•

Purchase Requisition Number

• Purchase group number
V. Click ok/continue button.

VI. Enter Validity Start date and Validity End date.
Tech Mahindra & Coal India Limited

Confidential

Page 167

---

Project Passion
End User Manual - PM
VII. Enter Target Value.

VIII. Click the select all button.
IX. Click the Adopt + Details button.

X. Enter Tax Code.
XI. Click the save button.

XII. Click Item on the menu bar.
XIII. Click the Services option to view service specifications.
Tech Mahindra & Coal India Limited

Confidential

Page 168

---

Project Passion
End User Manual - PM
XIV. Click the save button.

Release Contract
I. Execute transaction code ME35K from SAP command field.
II. Enter Release codes as per the release strategy.
III. Enter Document Number.
As per the release procedure all the authorities will release the Contract

Create Purchase Order w.r.t Contract
I. Execute transaction code ME21N from SAP command field.
II. Enter the following details:
•
•

Document Type – ZOTR
Contract Number

•

Quantity

• Account Assignment Category
III. Enter Outline agreement Number and item number.

IV. Adopt services from contract by clicking on Service selection tab.

Tech Mahindra & Coal India Limited

Confidential

Page 169

---

Project Passion
End User Manual - PM

Release Purchase Order
I. Execute transaction code ME29N from AP command field.
II. Enter the Document Number.
As per the release procedure all the authorities will release the PO.

Create Maintenance Order w.r.t PO
I. Execute transaction code IW31 from SAP command field.
II. Enter Equipment number.
User (Excavation Dept.) will create Maintenance Order as per the need on Technical Objects
(Functional Location/Equipment).

III. Enter Order description.

Tech Mahindra & Coal India Limited

Confidential

Page 170

---

Project Passion
End User Manual - PM
IV. Enter maintenance work center number.
V. Enter Equipment number.
VI. Click the save button.

VII. Click the Operations tab.
VIII. Enter Operations Short Text.

Tech Mahindra & Coal India Limited

Confidential

Page 171

---

Project Passion
End User Manual - PM

IX. Click the External tab.
X. Enter the following details:
•
•

Material group number
Purchase Group number

• Vendor number
XI. Click the save button.

Order is saved.

Tech Mahindra & Coal India Limited

Confidential

Page 172

---

Project Passion
End User Manual - PM
Create Service Entry Sheet
I.
II.
III.
IV.
V.

Execute transaction code ML81N from SAP command field.
Create service Entry Sheet number.
Enter Short Text.
Select Account Assignment Category as ‘F’.
Click the Service number.

VI. Enter G/L Account number.
VII. Enter Order number.
VIII. Click ok/continue button.

Tech Mahindra & Coal India Limited

Confidential

Page 173

---

Project Passion
End User Manual - PM

Check the item details.

Release SES
I. Execute transaction code ML85 from SAP command field.
II. Enter Release Code as per Release Strategy.
III. Enter Entry Sheet number.
Tech Mahindra & Coal India Limited

Confidential

Page 174

---

Project Passion
End User Manual - PM
IV. Click the execute button.

Release entry sheet is displayed.
V. Click the release button (green flag).

VI. Enter Document Date and Posting Date.
VII. Enter Document Header Text.
Tech Mahindra & Coal India Limited

Confidential

Page 175

---

Project Passion
End User Manual - PM
VIII. Click ok/continue button.

Invoice Receipt against Service Entry Sheet
I. Execute transaction code MIRO from SAP command field.
II. Enter Invoice Date.
III. Enter Service Entry sheet number.

Tech Mahindra & Coal India Limited

Confidential

Page 176

---

Project Passion
End User Manual - PM

IV. Enter Baseline Date.

V. Enter Amount.
VI. Enter Bus.place/sectn number.
VII. Click Calculate tax checkbox.

Tech Mahindra & Coal India Limited

Confidential

Page 177

---

Project Passion
End User Manual - PM

Check the data entry details.

Tech Mahindra & Coal India Limited

Confidential

Page 178

---

Project Passion
End User Manual - PM
Payment
I. Execute transaction code F110 from SAP command field.
Use T-code FBL1N to open item balance.

II. Execute transaction code F110 from SAP command field.
III. Enter Run Date.

IV. Click the Parameter tab.
V. Enter the following details:
•

Posting Date

•

Docs entered up to date.

Tech Mahindra & Coal India Limited

Confidential

Page 179

---

Project Passion
End User Manual - PM
•

Enter Company code where payment needs to generate

VI. Click Free Selection tab.
VII. Enter invoice document number in Values field.

VIII. Click the Additional Log tab.
IX. Click the applicable parameters.
Tech Mahindra & Coal India Limited

Confidential

Page 180

---

Project Passion
End User Manual - PM
X. Enter Vendor number to who you want to pay.

XI. Click the Proposal button at the top.
XII. Enter Start date.
XIII. Click Start Immediately check box if you want to pay immediately.

Check the proposal log.

Tech Mahindra & Coal India Limited

Confidential

Page 181

---

Project Passion
End User Manual - PM

XIV. Click the Payment Run button.
XV. Enter Start date.
XVI. Click Start Immediately box.

Payment document is generated. Check the log.

Tech Mahindra & Coal India Limited

Confidential

Page 182

---

Project Passion
End User Manual - PM

Check log entries.

Payment run executed and payment has been made. Check the cleared item in FBL1N
transaction code.

Tech Mahindra & Coal India Limited

Confidential

Page 183

---

Project Passion
End User Manual - PM

Hiring of Vehicles against Rate Contract
Create Purchase Requisition (PR)
I. Execute transaction code ME51N from SAP command field.
II. Select Document Type as ZCNT.
III. Enter the following details:
•
•

Account Assignment Category
Item Category

•

Purchase Group

•

Short Text

•

Select Service Number

•
•

Contract duration
Plant

Release Purchase Requisition
I. Execute transaction code ME54N from SAP command field.
Relevant information from PR will be exported to e-procurement Portal.
Bidding process @ Subsidiary HQ level with relevant information from purchase requisition .

Create RFQ
I. Execute transaction code ME41 from SAP command field.
II. Enter the following details:
•

Doc Type

•
•

Quotation Deadline
Purchase Requisition number

Tech Mahindra & Coal India Limited

Confidential

Page 184

---

Project Passion
End User Manual - PM
•

Purchasing Organization

• Purchase Grp
III. Click Reference to PReq button.
IV. Enter Purchase Requisition number.
V. Click ok/continue button.
Post bidding process, import relevant information from E Procurement Portal to SAP RFQ and
RFQ document will be created automatically in the background.

VI. Click the select all button.
VII. Click the Adopt + Details button.

VIII. Click Vendor Address button.

Tech Mahindra & Coal India Limited

Confidential

Page 185

---

Project Passion
End User Manual - PM

Maintain Quotation
I. Execute transaction code ME47 from SAP command field.
Quotation of different bidders should be maintained. This step is also handled automatically in
the background.
II. Select a quotation item from the list.
III. Click the Item option from the top menu bar.
IV. Click Services option.

V. Enter Gross Prices.

Tech Mahindra & Coal India Limited

Confidential

Page 186

---

Project Passion
End User Manual - PM

Compare Quotation
Transaction code: ME49
This step is created automatically by SAP ECC in the background

Tech Mahindra & Coal India Limited

Confidential

Page 187

---

Project Passion
End User Manual - PM

Create Rate Contract w.r.t RFQ
I. Execute transaction code ME31K from SAP command field.
II. Enter the following details:
•

Purchasing Organization

•

Document/Agreement Type

•

RFQ No.

•

Validity of the Rate Contract

• Target Value
• Purchasing Group
III. Enter necessary details and click on Reference to RFQ.
IV. Enter RFQ number.

V. Enter Validity Start and Validity End dates.
VI. Enter Target Value.
Tech Mahindra & Coal India Limited

Confidential

Page 188

---

Project Passion
End User Manual - PM

VII. Click on select all.
VIII. Click Adopt + Details button.

Details are displayed.

Release Contract
Transaction code: ME35K
Release codes as per the release strategy.
As per the release procedure all the authorities will release the Contract.

Tech Mahindra & Coal India Limited

Confidential

Page 189

---

Project Passion
End User Manual - PM
Create Purchase Order w.r.t Contract
I. Execute transaction code ME21N from SAP command field.
II. Enter the following details:
•

Document Type

•

Contract Number

•

Quantity

III. Click On Service Selection tab to adapt services. Enter Qty for 1 year.

Release Purchase Order
Transaction code: ME29N
As per the release procedure all the authorities will release the PO.

Tech Mahindra & Coal India Limited

Confidential

Page 190

---

Project Passion
End User Manual - PM
Create Service entry sheet against Purchase Order
I. Execute transaction code ML81N from SAP command field.
II. Click on Other Purchase Order.
III. Enter Purchase order number.

IV. Click Service selection tab to adapt services.
Service entry should be made for monthly basis.
V. Enter Purchase Order Number and click on Create.
VI. Adopt services from PO by clicking on Service selection tab. Enter Qty for 1 month

The item details are displayed.
Tech Mahindra & Coal India Limited

Confidential

Page 191

---

Project Passion
End User Manual - PM

Release SES
I. Execute transaction code ML85 from SAP command field.
II. Enter the following details:
•

Release Code as per release strategy

•

Release Group code

• Entry Sheet or SES number
III. Click on the Entry Sheet number.

Entry sheet opens.

Tech Mahindra & Coal India Limited

Confidential

Page 192

---

Project Passion
End User Manual - PM

IV. Click the release button (green flag). A pop-up window appears.
V. Enter a Document Date.
VI. Click ok/continue button.

The item details are displayed.

Tech Mahindra & Coal India Limited

Confidential

Page 193

---

Project Passion
End User Manual - PM
Invoice Receipt against Service Entry Sheet
I.
II.
III.
IV.

Execute transaction code MIRO from SAP command field.
Enter Invoice date.
Enter Amount.
Under PO Reference, select Service Entry Sheet option and number.

V. Press Enter.

Payment
I. Execute transaction code F110 from SAP command field.
II. Enter Accounting Document Number.
The payment run is carried out and the automatic payment procedure is completed.
III. Execute transaction code FBL1N to see Vendor Open item Balance.

Tech Mahindra & Coal India Limited

Confidential

Page 194

---

Project Passion
End User Manual - PM

IV. Execute transaction code F110 from SAP command field.
V. Enter Run Date.
VI. Click the Parameter tab.

VII. Enter Posting Date.
VIII. Enter Docs entered up to date.
IX. Enter Company Code where payment needs to generate.

X. Click Free selection tab.
Tech Mahindra & Coal India Limited

Confidential

Page 195

---

Project Passion
End User Manual - PM
XI. Enter invoice document number in Values field.

XII. Click Additional Log tab.
XIII. Click the applicable Required logging types.
XIV. Enter the Vendor number to whom you want to pay.

XV. Click the Proposal button at the top.
XVI. Enter Start date.
XVII. Click the Start immediately checkbox if the payment needs to be made immediately.

Tech Mahindra & Coal India Limited

Confidential

Page 196

---

Project Passion
End User Manual - PM

Check the proposal log.

XVIII. Click the Payment Run button at the top.
XIX. Enter Start date.
XX. Click the Start immediately checkbox.

Tech Mahindra & Coal India Limited

Confidential

Page 197

---

Project Passion
End User Manual - PM

Payment document is generated. Check the payment log.

Tech Mahindra & Coal India Limited

Confidential

Page 198

---

Project Passion
End User Manual - PM

Payment run executed and payment has been made. Check the cleared item in FBL1N
transaction code.

Tech Mahindra & Coal India Limited

Confidential

Page 199

---

Project Passion
End User Manual - PM

CBM Oil Analysis
Oil Sample Collection from Plant & Transfer to Laboratory
I. Execute transaction code ZPM_CBM_OIL to add oil sample details at the mine level (plant).
II. Click Book oil sample for analysis for sample booking.

III. Click Create button.

A screen will appear to fill-up the details of oil sample which we are sending for analysis.
IV. Enter details of the oil sample at plant (mine).

Tech Mahindra & Coal India Limited

Confidential

Page 200

---

Project Passion
End User Manual - PM

V. Enter From Plant and To Plant code.

VI. Enter the following details:
• Sub-Assembly ID. SAP no. (for example, Engine SAP number, Transmission SAP number).
VII. Click on fetch details icon next to the ID row.

On the fetch button, below data will get automatically fetched:

Tech Mahindra & Coal India Limited

Confidential

Page 201

---

Project Passion
End User Manual - PM
•
•
•
•
•
•

Manufacturing serial no. of sub-assembly
Superior equipment no. & plant.
Manufacturing serial no. of superior equipment.
Sub-assembly object type.
Working hours of sub-equipment no.
Plant

VIII. Enter the following details:
• Oil Grade
• Oil Make
• Working hour of oil
• Date of sample and Sample id (Bottle number of sample)

IX. Click on Save as Draft option to edit or add other details in CBM oil details.
OR

X. Click directly on Submit option, so it cannot be edited further.

Tech Mahindra & Coal India Limited

Confidential

Page 202

---

Project Passion
End User Manual - PM

After saving as draft document no. will get generated. Note down this document no. for
further process.
XI. Click the Change button in CBM oil dashboard to change the data of the oil sample.

This option will only be available there, if document is saved as draft. On Submit button,
Document will not be able to change further.
XII. Enter the Document No.
XIII. Click the execute button to make any further changes to oil sample details.

Tech Mahindra & Coal India Limited

Confidential

Page 203

---

Project Passion
End User Manual - PM

XIV. Make the edits as required.
XV. Insert/Delete rows as required.

Note: If Superior Equipment’s (Ex- UDM, LHD Gearbox) Oil sample need to be send for analysis.
Provide Superior equipment SAP id. On Fetch button- Manufacturing serial number and Plant
will get fetched.

Tech Mahindra & Coal India Limited

Confidential

Page 204

---

Project Passion
End User Manual - PM

Sub assembly type (Ex- Gear box) and WHR should be provided manually.

Note: After submitting this CBM oil details it can’t be changed further.
XVI. Click the display option to take the printout of the Oil sample details in the CBM oil sample
analysis details.

XVII. Enter Document No.
XVIII. Press Enter.
Tech Mahindra & Coal India Limited

Confidential

Page 205

---

Project Passion
End User Manual - PM

XIX. Click the Print option to get a printout.

XX. Click Print Preview.

Printable output is generated.

Tech Mahindra & Coal India Limited

Confidential

Page 206

---

Project Passion
End User Manual - PM

Oil sample is transferred to CWS along with this printout for testing it at Laboratory.

Result Recording
I. Execute transaction code ZPM_CBM_OIL from SAP command field.
II. Click Result recording at Laboratory button to test the received oil sample from mine(plant).

III. Click the Change button to add the results of the test done at Laboratory.

Tech Mahindra & Coal India Limited

Confidential

Page 207

---

Project Passion
End User Manual - PM

IV. Enter Document number.

V. Add the following details at result recording in Laboratory:
• Date of receipt (When oil sample was received to laboratory from mine).
• Date of test(When oil sample went under testing process).
• Percentage amount of components present in the oil sample.

Tech Mahindra & Coal India Limited

Confidential

Page 208

---

Project Passion
End User Manual - PM

While Result recording, Two columns are added -‘Other parameter Description’ and ‘Other
parameter Result’. These columns will get used, if test on any other parameter is performed
(Whose column is not present in design).

VI. Select Within limits/reject option to approve/reject oil samples after undergoing tests.
VII. Add remarks next to it.
VIII. Click on Submit or save as draft option (if need to edit it further).
System generated mail of this report will be forwarded to the user who have send this oil
samples to CWS for testing.

Action Taken on Rejected Samples (ATR)
Oil changes are done at mine level after testing the oil sample at Laboratory.
I. Execute transaction code ZPM_CBM_OIL at mine level.
II. Click on Book Oil sample for analysis option to add the corrected measures taken at mine.

Tech Mahindra & Coal India Limited

Confidential

Page 209

---

Project Passion
End User Manual - PM

III. Enter Document No.

IV. After opening the CBM oil details document at mine scroll to the right hand side.
V. Add action taken at mine level & user details of the person who took this action.
VI. Click on Submit option to save the data.

Tech Mahindra & Coal India Limited

Confidential

Page 210

---

Project Passion
End User Manual - PM
Report on Oil Analysis
CBM oil analysis reports
I. Execute transaction code ZPM_CBM_OIL from SAP command field.
II. Click Reports option to check the reports.

III. Enter CBM oil analysis Document No.
IV. Click the execute button to view the report.

Note: Report can be also searched from other selection criteria.

Tech Mahindra & Coal India Limited

Confidential

Page 211

---

Project Passion
End User Manual - PM

This report can be converted to excel sheet by clicking on the spreadsheet icon as marked in the
above screenshot.

Preventive Maintenance
Preventive Maintenance (Single Cycle Plan)
Single cycle plan has only one cycle. Upon completion of the cycle, call object (Notification/ Maintenance
Order) will generated.
CIL has two Single Cycle types:

•

Time-Based – 1M (M indicates Month)

•

Performance Based – Running Hours 500 Hrs

Navigation Path : Logistics→Plant Maintenance→Preventive
Planning→Maintenance Plans→ Create→ Single Cycle Plan IP41

Maintenance→Maintenance

Step 1: Create Maintenance Plan, Tcode-IP41

Tech Mahindra & Coal India Limited

Confidential

Page 212

---

Project Passion
End User Manual - PM
Step 2:

Tech Mahindra & Coal India Limited

Confidential

Page 213

---

Project Passion
End User Manual - PM
Step 3:

Step 4: Press Save Button

or Ctrl + S to save the document

Step 5:

Tech Mahindra & Coal India Limited

Confidential

Page 214

---

Project Passion
End User Manual - PM
Step 6:

Step 7:

Tech Mahindra & Coal India Limited

Confidential

Page 215

---

Project Passion
End User Manual - PM
Step 8:

Step 9: Press Save Button

Tech Mahindra & Coal India Limited

or Ctrl + S to save the document

Confidential

Page 216

---

Project Passion
End User Manual - PM
Step 10: Scheduling Overview, Tcode-IP24

Tech Mahindra & Coal India Limited

Confidential

Page 217

---

Project Passion
End User Manual - PM
Step 11: Change Maintenance Order, Tcode-IW32

Tech Mahindra & Coal India Limited

Confidential

Page 218

---

Project Passion
End User Manual - PM
Step 12:

Step 13:

Tech Mahindra & Coal India Limited

Confidential

Page 219

---

Project Passion
End User Manual - PM

Step 14: Press Save Button

Tech Mahindra & Coal India Limited

or Ctrl + S to save the document

Confidential

Page 220

---

Project Passion
End User Manual - PM

Step 15: Goods Issue, Tcode-MIGO

Tech Mahindra & Coal India Limited

Confidential

Page 221

---

Project Passion
End User Manual - PM
Step 16: Time Confirmation, Tcode-IW41

Tech Mahindra & Coal India Limited

Confidential

Page 222

---

Project Passion
End User Manual - PM

Step 17: Change Maintenance Order, Tcode-IW32

Tech Mahindra & Coal India Limited

Confidential

Page 223

---

Project Passion
End User Manual - PM
Step 18: Display Maintenance Order, Tcode-IW33

Tech Mahindra & Coal India Limited

Confidential

Page 224

---

Project Passion
End User Manual - PM

Preventive Maintenance (Strategy Plan)
Maintenance Strategy defines the rules for planned maintenance work to effectively manage risk,
equipment reliability and contains the scheduling requirements. Maintenance package identifies
the cycle interval for the maintenance strategy.
It contains general scheduling information and therefore be assigned to as many maintenance task
list and maintenance plans as required.
Within a strategy there shall be many packages.
Strategy plans are maintenance plans with which we can show time-based or performance-based
maintenance cycles and strategy plans can handle complex maintenance cycles.
SAP functionality for Strategy Based maintenance is divided into two distinct steps:
A. Creation and Scheduling of Time-based strategy maintenance plans.
B. Creation and scheduling of performance-based strategy maintenance plans.

Navigation Path : Logistics→Plant Maintenance→Preventive
Planning→Maintenance Plans→ Create→ Strategy Plan IP42

Maintenance→Maintenance

Step 1: Create Maintenance Plan, Tcode-IP42

Tech Mahindra & Coal India Limited

Confidential

Page 225

---

Project Passion
End User Manual - PM
Step 2:

Tech Mahindra & Coal India Limited

Confidential

Page 226

---

Project Passion
End User Manual - PM
Step 3:

Step 4: Press Save Button

or Ctrl + S to save the document

Step 5: Schedule Maintenance Plan,Tcode-IP10

Tech Mahindra & Coal India Limited

Confidential

Page 227

---

Project Passion
End User Manual - PM
Step 6:

Tech Mahindra & Coal India Limited

Confidential

Page 228

---

Project Passion
End User Manual - PM

Tech Mahindra & Coal India Limited

Confidential

Page 229

---

Project Passion
End User Manual - PM
Step 7:Scheduling Overview,Tcode-IP24

Tech Mahindra & Coal India Limited

Confidential

Page 230

---

Project Passion
End User Manual - PM
Step 8: Change Maintenance Order,Tcode-IW32

Tech Mahindra & Coal India Limited

Confidential

Page 231

---

Project Passion
End User Manual - PM

Tech Mahindra & Coal India Limited

Confidential

Page 232

---

Project Passion
End User Manual - PM

Step 9: Press Save Button

or Ctrl + S to save the document

Step 10: Order Time Confirmation,Tcode-IW41

Tech Mahindra & Coal India Limited

Confidential

Page 233

---

Project Passion
End User Manual - PM
Step 11: Change Maintenance Order,Tcode-IW32

Tech Mahindra & Coal India Limited

Confidential

Page 234

---

Project Passion
End User Manual - PM
Step 12: Display Maintenance Order,Tcode-IW33

Tech Mahindra & Coal India Limited

Confidential

Page 235

---

Project Passion
End User Manual - PM

Quality Inspection
Work Instructions:
After Goods Receipt the stock will be in as (Receipt Section) Quality Inspection
stock.
Enter the T-code for checking stock overview - MMBE

Enter the Material number – 44000000375 & Plant - 5065
And Click on execute

Tech Mahindra & Coal India Limited

Confidential

Page 236

---

Project Passion
End User Manual - PM
Now we can observe the stock in for Quality Inspection (receipt section)

For Quality Inspection results and usage decision enter the T-code QA32

Press ENTER

Tech Mahindra & Coal India Limited

Confidential

Page 237

---

Project Passion
End User Manual - PM
Now, Select

and put the Dates on which Lot created.

Now, enter the plant – 5065
Click on Execute

Tech Mahindra & Coal India Limited

Confidential

Page 238

---

Project Passion
End User Manual - PM
Press ENTER
Now select the line and Click on Result

Select the Inspecting Authority according to by whom Inspection is going to
perform.

Click on dropdown and you will see the options for selecting inspection authority.

Explore Result column and select Accepted from Catalog Selection
And Click on

Tech Mahindra & Coal India Limited

Confidential

Page 239

---

Project Passion
End User Manual - PM

Enter the quantity in Inspected column.
We can enter Description about inspection done in Inp. Description.
We can enter long description about inspection by clicking on

Tech Mahindra & Coal India Limited

Confidential

Page 240

---

Project Passion
End User Manual - PM
The following window is open as Word file in which you can enter the details of
inspection.
After entering details click on back

Select line and click on Usage Decision(UD).

Click on Charasteristics tab.
Explore the UD code cell and Usage decision for inspection lot gets open and Select
Accept from it.
Click on

Tech Mahindra & Coal India Limited

Confidential

Page 241

---

Project Passion
End User Manual - PM

Note down the Inspection Lot number - 10000004907

Tech Mahindra & Coal India Limited

Confidential

Page 242

---

Project Passion
End User Manual - PM
Click on Inspection lot stock tab.

Enter the quantity inspected in To unrestricted use
Press ENTER and save

Tech Mahindra & Coal India Limited

Confidential

Page 243

---

Project Passion
End User Manual - PM
Just click on Refresh

We can see the inspection lot disappears.

Go on the window in which Stock overview is opened and just refresh

Tech Mahindra & Coal India Limited

Confidential

Page 244

---

Project Passion
End User Manual - PM
The (Receipt Section) Inspection Stock is added to (Issue Section) unrestricted
stock as shown in below image.

For Quality Inspection Report Use T-code – ZRGTMM04_QIR

Now enter the inspection lot number in S_LOT – 10000004907
Enter the details
Inspected by Received by –

Tech Mahindra & Coal India Limited

Confidential

Page 245

---

Project Passion
End User Manual - PM
Then click on execute

Print window will open
Enter Output Device – LP01
Click on

Tech Mahindra & Coal India Limited

Confidential

Page 246

---

Project Passion
End User Manual - PM
After Clicking on Print Preview Quality Inspection Report will display which we can
take in printout form

Tech Mahindra & Coal India Limited

Confidential

Page 247

---

Project Passion
End User Manual - PM

Calibration Maintenance process
This process is applicable for all type of coal Mines and will be used by Excavation, E&M, E&T,
Washery and system Departments where the testing Equipment’s has to calibrate
Generally all testing Equipment, Diesel dispenser and Weighbridges need to be calibrated yearly
or as per per due date as a statutory measure. Here Calibration service sheet will be generated
through Single cycle Maintancne plan. After performing the calibration service by external agency
, User has to create Calibration Maintenance order and need to confirm services.
CS – Calibration Service
ZPM5 – Calibration Maintenance order
Navigation Path : Logistics→Plant Maintenance→Preventive Maintenance→Maitnenance plans→
→Create Single Cycle plan IW21

Tech Mahindra & Coal India Limited

Confidential

Page 248

---

Project Passion
End User Manual - PM
Step1: Create Single Cycle Maintenance plan, T code - IP41

•

Select the Maintenance plan category as CS Calibration service. By selecting this
Maintenance plan category call object will be generated as Service entry sheet (CS
Calibration service sheet)

•

Click on Enter

Tech Mahindra & Coal India Limited

Confidential

Page 249

---

Project Passion
End User Manual - PM
Step2: Maintenance plan cycle Details

•
•
•

Enter the Maintenance plan short text i.e. Name of Maitnenance plan
Enter the Cycle/unit, Cycle text. Here for every 01 year Maintenance call object will be
generated according to Maintenance plan
Enter the Equipment Number. All the data related to Equipment will be fetched from
Equipment Master

Tech Mahindra & Coal India Limited

Confidential

Page 250

---

Project Passion
End User Manual - PM
•

Enter the purchase order Number and operation number for AMC of Weighbridge. Here
concern Department will created the purchase order as per AMC. Before creating the
Maintenance plan make sure purchase order should be created

Step3: Maintenance plan scheduling parameters

•

•
•

Enter the call horizon and scheduling period. The Call horizon determines the when a
maintenance call object generates and scheduling period You can use the scheduling
period to determine the length of time for which the system creates Maitnenance calls
Select scheduling indicator as Time. Here we are considering Time
Enter the start of cycle and click on the save. When Maitnenance plan is going to start

•
•

Click on save icon
to save the Maitnenance plan
Maintenance plan number will be created

Step4: Scheduling the Maintenance plan, T code – IP10

Tech Mahindra & Coal India Limited

Confidential

Page 251

---

Project Passion
End User Manual - PM
•
•

In step 03 we have created Maitnenance plan and same plan requires scheduling
Enter the Maitnenance plan number and click on Enter

Step5: Scheduling the Maintenance plan

•
•
•

First click on start on top of the screen to schedule the Maitnenance plan
System will ask you start date and enter the start date of scheduling
All the scheduling planned dates will be displayed as per period mentioned in scheduling
period i.e in step 03 we have 05 years

•
•

Click on save Icon
Maintenance plan will be scheduled

Tech Mahindra & Coal India Limited

Confidential

Page 252

---

Project Passion
End User Manual - PM

Step6: Scheduling overview of Maintenance plan, T code – IP24

•

Enter the Maintenance plan number which is already created and click on execute

Tech Mahindra & Coal India Limited

Confidential

Page 253

---

Project Passion
End User Manual - PM
Step7: Scheduling overview List

•
•

Entry sheet Number 8100000356 Generated through Maitnenance plan
Note the Entry sheet (CS calibration service sheet) Number

Step8: Create Maintenance order T code-IW31

Tech Mahindra & Coal India Limited

Confidential

Page 254

---

Project Passion
End User Manual - PM
•

Select the the Maintenance order type from dropdown list as ZPM5 for calibration
Maitnenance order

•

Enter the Equipment Number and Priority

•

Enter the Maitnenance plant and click on Enter

Step9: Maintenance order Details

Tech Mahindra & Coal India Limited

Confidential

Page 255

---

Project Passion
End User Manual - PM
•
•
•
•

Enter the Maintenance order short text
Select the PM Activity type as External Activity
Equipment data will be fetched from Equipment Master
Click on next tab i.e Operations tab

Step10: Maintenance order Operations Tab

Tech Mahindra & Coal India Limited

Confidential

Page 256

---

Project Passion
End User Manual - PM
•
•
•
•

Enter the operation short text and select control key as PM03 for External services and
click on enter
After click on enter tab will be populated for external operation proceesing and Select
purchasing data i.e. Material group, Purchase group and organization
Enter the Frame Work(FW) order number which mentioned Maintenance plan i.e. Step
02 and operation number
Click on continue

Step11: Service selection

Tech Mahindra & Coal India Limited

Confidential

Page 257

---

Project Passion
End User Manual - PM
•

After entering the purchasing data in external operation processing tab click on enter
and select the operation 0010 Line item and click on the Actual data which is below
screen in previous step

•

Service tab will be populated

•

Enter the service Number, Required Quantity of services and Gross Price. Clcik on
save

Step12: Release the Maintenance order T code – IW32

•
•

Enter Maitnenance order Number which is created in previous step
Click on enter to proceed

Tech Mahindra & Coal India Limited

Confidential

Page 258

---

Project Passion
End User Manual - PM
Step13: Release the Maintenance order

•

Click on release flag

•

Save the Maitnenance order

Tech Mahindra & Coal India Limited

to release the order and Execute the work

Confidential

Page 259

---

Project Passion
End User Manual - PM
Step14: Create service Entry Sheet T code – ML81N

•

Select the other purchase order from above and enter the Entry sheet number which is
generated through Maintenancne plan in step 07

•
•

Click on
this symbol to edit the service entry sheet
After that select the service selection from below screen, Another services screen will be
populated

Tech Mahindra & Coal India Limited

Confidential

Page 260

---

Project Passion
End User Manual - PM
Step15: Selection of service entry sheet

•

After selecting the service selection, Above service selection screen will be populated.

•

Click on
to continue
Services selection will be displayed

Tech Mahindra & Coal India Limited

Confidential

Page 261

---

Project Passion
End User Manual - PM
Step16: Services selection

•
•
•

Quantity of services will be displayed as per purchase order
Click on Adopt services
Click on enter

Step17: Account Assignment of service

•

Enter the Calibration Maintenance order number which is created in step11

•

Click on

to contineu

Tech Mahindra & Coal India Limited

Confidential

Page 262

---

Project Passion
End User Manual - PM
Step18: Confirm the quantity of services

•

Enter the Quantity of services required to confirm

•
•

Click on save icon
Further Entry sheet will be Approved

Step19: Service Entry sheet Confirmed

Service entry sheet Approved and confirmed.
Tech Mahindra & Coal India Limited

Confidential

Page 263

---

Project Passion
End User Manual - PM
Step20: Change order T code - IW32

•
•

Enter the Calibration Maintenance order Number
Click on Enter

Step21: Planned and Actual cost

•

Planned cost and Actual costs are captured after confirming the services in Service Entry
sheet

Tech Mahindra & Coal India Limited

Confidential

Page 264

---

Project Passion
End User Manual - PM

Step22: Complete the calibration Maintenance order

•
•
•

Click on chequered flag
to complete the order
Enter reference date and time
Order Technically completed(TECO)

Tech Mahindra & Coal India Limited

Confidential

Page 265

---

Project Passion
End User Manual - PM

Power Consumption
Power Consumption Process
Procrss devided into three parts.
•

Meter master upload

•

Monthly Power consumed details upload.

•

Report

1. Meter master upload- (Tcode- ZPM_METER_MASTER)
This Activity is one time activity. It will be carried out from head quarter level. By this transactionMeter master will get created.
Able to create Meter master- Main consumer number, Source of supplu, Unit of measure, Type of
connection, Subsiedery, Area, Plant, Feeding plant 1, Feeding plant, Feeding plant 3 and other details
can be provide.
If Sub meter will be present, Submter details can also be able to provide in Item details table. There
also will be able to provide Type of connection, Location, Feeding plant 1, Feeding p lant 2, Feeding
plant 3 and other details.
Able to change, delete and display the master data from same Transaction.

Master will get saved against the consumer number.

Tech Mahindra & Coal India Limited

Confidential

Page 266

---

Project Passion
End User Manual - PM
2. Monthly Consumed details (T code- ZPM_MON_POWER)
This Transaction is used to provide the monthly power consumed details. This transaction will be used
monthly to provide all the details against the consumer number or Submeter.
Below screen will be open on Executing this transaction where Consumer number, Source of supply,
Month and Year should be provide. (Month & Year - For which month and year, user need to provide
the bill details)

After executing the above details- Below main screen will get open to fill the data. In this screen,
Energy consumed in KWH/ KVAH can be provide of Main consumer number as well as Sub meter.
Also, Running Maximum demand, Power factor, Incentive due to P.F., Penalty due to Excess demand,
Billed Amount Rs. Early payment amount, Delayed Payment amount, Tarrif and Bill no can be provide.

Tech Mahindra & Coal India Limited

Confidential

Page 267

---

Project Passion
End User Manual - PM
Power Consumption Report
3. Report (T Code- ZPM_PCREPORT)
This transaction can be use by all users. This transaction is there to check the Report againt
consumer number, Sub Meter, Subsiedery, Area, Plant, Month, Year and other details. Selection
criteria and Execution screen shot is given below.

Tech Mahindra & Coal India Limited

Confidential

Page 268

---

Project Passion
End User Manual - PM
Solar Power Consumption Process & Report
Procrss devided into three parts.
•

Solar master upload

•

Provide Solar consumption readings.

•

Report

4. Solar master upload- (Tcode- ZPM_SOLAR_MASTER)
This Activity is one time activity. It will be carried out from head quarter level. By this transactionMeter master will get created.

Solar master creation procedure- Solar Station will be nomenclate as Subsidiery, Area and Number of
solar stations. (Ex- WCL9004001 i.e.- WCL= Subsiediary, 9004= Plant, 001- First Solar station).

All below details for Solar station to be fill- Description, Manufacturer of Pannel, Comissioned by,
Maintained by, Subsiediery, Area, Plant, Location of Installation, Date of commissioning, Installed
Capacity in KWp, Type of Installation, Type of connectivity, Type of Consumption, Project registration
date, Open access Agreement with, Power purchase/ EPC agreement with Name address, Type of
metering, Meter Details, Meter Multiplying Factor, Meter Model, Meter Serial number, Agrement
Validity Duration- From To date, Point of connection, Supply Voltage in KV, Net Electical energy
gurranted generation (NEEGG) for first year, Designed CUF in percentage, Engineering Proucurement
& Construction Cost in RS, Net present value of O & M Cost in Rs.

Tech Mahindra & Coal India Limited

Confidential

Page 269

---

Project Passion
End User Manual - PM
Able to change, delete and display the master data from same Transaction.
Master will get saved against the Solar Station.

5. Provide Solar consumption readings. (T code- ZPM_MON_SOLAR)
This Transaction is used to provide the solar consumed meter details. This transaction will be used to
provide readings. It can be fill Daily/Monthly/ any days of Interval. Month’s start date reading and
Month’s End date reading will be mandatory to fill.
Below screen will be open on Executing this transaction where Solar Station and Date , Source of
supply, Month and Year should be provide. (Month & Year - For which month and year, user need to
provide the bill details)

Below main screen will get open to provide the Today’s date Readings. Earlier three readings will get
display by the system for reference only. Below readings to be provide.
Total Generation
Auxilary consumption
Unit Injected in to grid
Peak generation
Performance Ratio

Tech Mahindra & Coal India Limited

Confidential

Page 270

---

Project Passion
End User Manual - PM

6. Report (T Code- ZPM_SLRREPORT)
This transaction can be use by all users. This transaction is there to check the Report againt Solar
Station, Subsiedery, Area, Plant, Month, Year and other details. Selection criteria and Execution
screen shot is given below.

Execution Result-

Tech Mahindra & Coal India Limited

Confidential

Page 271

---

Project Passion
End User Manual - PM

Working Hours Upload Process
I.
II.
III.

Enter T-Code ZPM_HOURS
Enter Company Code, Plant & Select File in Input File which file you want to
Upload.
Click on Execute.

Input File Format.

Measuring Document Created

Tech Mahindra & Coal India Limited

Confidential

Page 272

---

Project Passion
End User Manual - PM

Diesel Consumption Process
I.
II.
III.

Enter T-Code ZPM_DC
Enter Company Code, Plant & Select File in Input File which file you want to
Upload.
Click on Execute.

Input File

Measuring Document Created

Tech Mahindra & Coal India Limited

Confidential

Page 273