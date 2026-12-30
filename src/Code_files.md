# ITMS file ownership

**Status:** Done = written · Temporary = runs, but the owner needs to replace or finish it · To write = not started

## Sean: student side

| Folder | Files | Status |
|---|---|---|
| `src/model` | `User`, `Student`, `Company`, `Opportunity`, `Application`, `ApplicationState`, `PendingState`, `ApprovedState`, `RejectedState`, `CancelledState` | Done |
| `src/controller` | `ApplicationController`, `RoleController` | Done |
| `src/data` | `DataStore` | Done |
| `src/view` | `MainFrame`, `RoleSelectionScreen`, `StudentDashboard`, `BrowseScreen`, `StatusScreen`, `SubmitReportScreen`, `Tables` | Done |

## Raymond: other users, data loading, application tests (proposed, please confirm)

| Folder | Files | Status |
|---|---|---|
| `src/model` | `AcademicSupervisor`, `CompanySupervisor`, `Coordinator` | To write |
| `src/data` | `CsvLoader` (replaces `SampleData`) | To write |
| `src/data` | `SampleData` | Temporary |
| `src/test` | `ApplicationTests` | To write |

## Ian: placement and coordinator

| Folder | Files | Status |
|---|---|---|
| `src/model` | `Placement` | Temporary |
| `src/controller` | `PlacementController`, `OpportunityController`, `SummaryController` | To write |
| `src/view` | `CoordinatorDashboard`, `OpportunityScreen`, `ApprovalScreen`, `AssignSupervisorScreen`, `SummaryScreen` | To write |
| `src/test` | `ApprovalTests`, `TestRunner` | To write |

## Jack: reports and evaluation

| Folder | Files | Status |
|---|---|---|
| `src/model` | `WeeklyReport`, `ReportStatus` | Temporary |
| `src/model` | `FinalEvaluation` | To write |
| `src/controller` | `ReportController` (keep the student methods, add the supervisor ones) | Temporary |
| `src/controller` | `EvaluationController` | To write |
| `src/view` | `AcademicSupervisorDashboard`, `CompanySupervisorDashboard`, `ReviewScreen`, `RecordCompanySupervisorScreen`, `EvaluationScreen`, `ViewEvaluationScreen` | To write |
| `src/test` | `ReportTests`, `EvaluationTests` | To write |

## Rules

1. Put the matching `package` line at the top of each file (`model`, `controller`, `data`, `view` or `test`), and import classes from other packages.
2. Ask the owner before changing their file.
3. Pull from GitHub before you start, and push when your code compiles.

## Run

In PowerShell, from the project folder:

```
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out view.MainFrame
```
