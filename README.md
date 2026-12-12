# Task Tracker

A console task manager written in Kotlin. Tasks are managed through a text menu and saved to a plain text file, so they are still there after a restart.

## Contents

- [Features](#features)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Usage](#usage)
- [Data storage](#data-storage)
- [Project structure](#project-structure)
- [Testing](#testing)
- [Known limitations](#known-limitations)

## Features

- Create, rename and delete tasks; IDs are assigned automatically
- Change a task's status: `TODO`, `IN_PROGRESS`, `DONE`
- Set a priority (`LOW`, `MEDIUM`, `HIGH`) and an optional due date
- List tasks with overdue ones first, then by priority, then by nearest due date
- Filter by status or priority, and list overdue tasks
- Show the number of tasks in each status

## Requirements

- JDK 25

Gradle does not need to be installed: the repository includes the Gradle Wrapper.

## Getting started

```bash
git clone https://github.com/avleis/task-tracker.git
cd task-tracker
./gradlew run --console=plain -q
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

The `--console=plain -q` flags keep Gradle's own output from mixing with the menu.

To run the application without Gradle, build a distribution and use its start script:

```bash
./gradlew installDist
./build/install/task-tracker/bin/task-tracker
```

## Usage

Enter the number of a menu option and follow the prompts:

```text
───── Task Manager ─────
────────────────────────
1 - Create task
2 - Show tasks
3 - Change Status
4 - Rename
5 - Delete
6 - Filters
0 - Exit
────────────────────────
Choose option:
```

Creating a task:

```text
Write title for the task: Buy milk
Write description for the task: Two bottles
Write priority for the task: HIGH
Write date or no: 2026-12-31
Done! Created task with ID: 1
```

| Field | Accepted values |
|-------|-----------------|
| ID | Assigned automatically on creation; you enter it to change the status, rename or delete a task |
| Title, description | Any non-empty text without `;` |
| Priority | `LOW`, `MEDIUM`, `HIGH` (uppercase) |
| Status | `TODO`, `IN_PROGRESS`, `DONE` (uppercase); new tasks start as `TODO` |
| Due date | `YYYY-MM-DD`, or `no` for none |

**Show tasks** lists every task with its ID, description, priority, status, creation date and due date.

**Filters** opens a submenu with the sorted list (`Show`), the filters (`By status`, `By priority`, `Overdue`) and the status counts (`Summary`).

A task is overdue when its due date has passed and its status is not `DONE`.

## Data storage

Tasks are stored in `Tasks.txt` in the directory the application is started from. The file is created when the first task is added and is ignored by Git.

Each line is one task, with fields separated by `;`:

```text
id;title;description;status;priority;createdAt;dueDate
1;Buy milk;Two bottles;TODO;HIGH;2026-12-10;2026-12-31
```

`dueDate` is empty when the task has none. A new task gets the next ID after the largest one in the file. Lines that cannot be read are skipped with a warning at startup and are removed the next time tasks are saved.

## Project structure

```text
src/
├── main/kotlin/
│   ├── Main.kt             # Entry point and menu actions
│   ├── ConsoleMenu.kt      # Menu rendering and option selection
│   ├── ConsoleInput.kt     # Reading and validating user input
│   ├── Task.kt             # Task model, Status and Priority
│   ├── TaskService.kt      # Task operations, sorting and filters
│   ├── TaskRepository.kt   # Storage interface, in-memory and file versions
│   └── Exceptions.kt       # Application exceptions
└── test/kotlin/
    ├── TaskServiceTest.kt
    └── FileTaskRepositoryTest.kt
```

## Testing

```bash
./gradlew test
```

The tests run in a temporary directory and do not touch your `Tasks.txt`. Run them through Gradle: the file storage tests refuse to start from the project root.

## Known limitations

- Titles and descriptions must not contain `;`, because it separates fields in `Tasks.txt`. A task that contains it is lost after a restart.