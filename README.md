# CLI-Bicycle-Repair-Register

Loads bicycles, estimates repair costs, displays records and counts locations.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Loads bicycles, estimates repair costs, displays records and counts locations.

## Stack and structure

Java SE; Java SE. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant jar
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" FDK.BicycleUI
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `FDK.BicycleUI`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

Dataset layouts and preparation:

- Bicycle.txt: Required but absent: numericID#yyyy/MM/dd#hireLocation[#comma-separated repair codes C/S/B/A]. Use synthetic locations and IDs.
- Vacancy.txt: Referenced by incomplete method but absent; only sponsor first token is parsed, remaining schema not implemented.

Bundled text records are synthetic examples replacing original records; they are not real people or production data. Some exercises write to these files, so use a disposable local copy for runs.

## Verification

Build passed. Entrypoint `FDK.BicycleUI` failed during runtime smoke testing (Exception in thread "main" java.lang.NullPointerException). 

## Known limitations

- Missing data; constructor self-assignment leaves null date; count increments both branches; search condition assigns false; vacancy loading incomplete.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
