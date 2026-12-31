<!-- for main -->
<!-- TODO 0.1.0 uncomment once there was a release -- same same in the installation section
[![Download](https://img.shields.io/badge/Download-v0.1.0-%23007ec6)](https://github.com/tegonal/gradle-conventions/releases/tag/v0.1.0)
-->
[![Apache 2.0](https://img.shields.io/badge/%E2%9A%96-Apache%202.0-%230b45a6)](https://www.apache.org/licenses/LICENSE-2.0 "License")
[![Quality Assurance](https://github.com/tegonal/gradle-conventions/actions/workflows/quality-assurance.yml/badge.svg?event=push&branch=main)](https://github.com/tegonal/gradle-conventions/actions/workflows/quality-assurance.yml?query=branch%3Amain)
[![Newcomers Welcome](https://img.shields.io/badge/%F0%9F%91%8B-Newcomers%20Welcome-blueviolet)](https://github.com/tegonal/gradle-conventions/issues?q=is%3Aissue+is%3Aopen+label%3A%22good+first+issue%22 "Ask in discussions for help")

<!-- for main end -->
<!-- for release -->
<!--
[![Download](https://img.shields.io/badge/Download-v0.1.0-%23007ec6)](https://github.com/tegonal/gradle-conventions/releases/tag/v0.1.0)
[![Apache 2.0](https://img.shields.io/badge/%E2%9A%96-Apache%202.0-%230b45a6)](https://www.apache.org/licenses/LICENSE-2.0 "License")
[![Newcomers Welcome](https://img.shields.io/badge/%F0%9F%91%8B-Newcomers%20Welcome-blueviolet)](https://github.com/tegonal/gradle-conventions/issues?q=is%3Aissue+is%3Aopen+label%3A%22good+first+issue%22 "Ask in discussions for help")
-->
<!-- for release end -->

# gradle-conventions

Here we share Gradle scripts and convention plugins we use in different projects.
Feel free to use them and report bugs if you should find one.

---
❗ You are taking a *sneak peek* at the next version. It could be that some features you find on this page are not
released yet.  
Please have a look at the README of the corresponding release/git tag. Latest
version: [README of v0.1.0](https://github.com/tegonal/gradle-conventions/tree/main/README.md).

---

**Table of Contents**

- [Installation](#installation)
- [Contributors and contribute](#contributors-and-contribute)
- [License](#license)

# Installation

We currently don't publish artifacts to the Gradle Plugin Portal. Instead, we encourage you to
use [gt](https://github.com/tegonal/gt) to pull the build scripts directly into your project.
<!-- uncomment once we have a first release
Alternatively you can
[![Download](https://img.shields.io/badge/Download-v0.1.0-%23007ec6)](https://github.com/tegonal/gradle-conventions/releases/tag/v0.1.0)
the sources.
-->

Following the commands you need to execute to set up gradle-conventions via [gt](https://github.com/tegonal/gt).

```bash
gt remote add -r gradle-conventions -u https://github.com/tegonal/gradle-conventions
````

Now you can pull the files you want in the latest version via:

```bash
gt pull -r gradle-conventions -p ...
````

We recommend you just pull all files and track the gradle/build-logic directory so that you automatically get new files
during an update:

```
export GRADLE_CONVENTIONS_VERSION="v0.1.0" 
gt pull -r gradle-conventions -t "GRADLE_CONVENTIONS_VERSION" \
  --track-dir true --path gradle/build-logic --directory ./gradle/ --chop-path true
gt pull -r gradle-conventions -t "GRADLE_CONVENTIONS_VERSION" \
  --path gradle.properties --directory ./
```

This will pull all files into gradle/build-logic as well as gradle.properties into the root folder.

In your `settings.gradle.kts` you can now add the following:

```kotlin
pluginManagement {
	includeBuild("gradle/build-logic")
}

plugins {
	id("build-logic.settings-conventions")
}
```

Last but not least you should:

1. search for <ARTEFACT_GROUP> and replace it with your group (e.g. com.tegonal.variist)
2. search for <PROJECT_NAME> and replace with your project name

<details>
<summary>Why sources and not a pre-compiled plugin?</summary>

Because we believe build logic should be transparent, accessible, and easy to adapt.

Unlike pre-compiled plugins, using source scripts means you are never locked into someone else's implementation or
release cycle. You can inspect the code, adjust it to your needs, move away from it if necessary,
or apply a fix yourself whenever necessary (and please push it back). Say you are stuck on an old Gradle version and
an update of this script leverages a new Gradle API. You immediately see the change in the update and thus it is easy
to revert to an older API as it was before.

We want you to stay in control of your build. There is little more frustrating than being blocked by a bug/change or
a missing feature in your build tooling and having to wait for someone else to release a fix --
even if it is done within days.

</details>

# Contributors and contribute

Our thanks go to [code contributors](https://github.com/tegonal/gradle-conventions/graphs/contributors)
as well as all other contributors (e.g. bug reporters, feature request creators etc.)

You are more than welcome to contribute as well:

- star this repository if you like/use it
- [open a bug](https://github.com/tegonal/gradle-conventions/issues/new?template=bug_report.md) if you find one
- Open a [new discussion](https://github.com/tegonal/gradle-conventions/discussions/new?category=ideas) if you
  are missing a
  feature
- [ask a question](https://github.com/tegonal/gradle-conventions/discussions/new?category=q-a)
  so that we better understand where we can improve.
- have a look at
  the [help wanted issues](https://github.com/tegonal/gradle-conventions/issues?q=is%3Aissue+is%3Aopen+label%3A%22help+wanted%22).

Please have a look at
[CONTRIBUTING.md](https://github.com/tegonal/gradle-conventions/tree/main/.github/CONTRIBUTING.md)
for further suggestions and guidelines.

# License

gradle-conventions is licensed under [Apache License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0)

A lot of the work was transitioned from robstoll/tutteli-gradle-plugins, also licensed under Apache 2.0.
