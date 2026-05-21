# Class Prefix Guide

The requirement says class names should include the student's surname and name, for example `AidarovaMadinaUserController`.

Because the real surname and name were not provided, this project uses the prefix:

```text
KntStudent
```

Examples:

- `KntStudentCourseController`
- `KntStudentJwtService`
- `KntStudentGlobalExceptionHandler`

To rename the prefix later, replace `KntStudent` in Java class names and file names with your real prefix, for example `AidarovaMadina`.

You can also run the helper script:

```powershell
.\scripts\rename-prefix.ps1 -NewPrefix AidarovaMadina
.\mvnw.cmd test
```

Recommended prefix format:

```text
SurnameName
```

Example:

```text
AidarovaMadina
```
