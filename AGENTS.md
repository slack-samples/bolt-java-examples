# AGENTS.md

This file provides guidance to coding agents when working with code in this repository.

## What This Is

A collection of small Slack apps built with Bolt for Java, each showing one feature. Each example lives in its own folder with its own `pom.xml`.

## Before you finish

Run `mvn spotless:check` and `mvn test -Dspotless.apply.skip` inside the example you changed. CI runs the same on every PR.

## Code Style

- No code comments. Make the code explain itself with clear names, tests, or types. Put the reason for a change in the PR description.
- Method examples in `methods/` are the exception: they follow one standard format, with comments for reading a token (when the method needs one), initializing, calling the method and inspecting the response, because each one doubles as a code snippet on docs.slack.dev and runs through the Slack CLI. Don't remove these comments or ask for them to be removed.
- Block Kit examples in `block-kit/` keep the numbered names, `example01()`, `example02()` and so on, and the docstring that `block-kit/AGENTS.md` asks for, because docs.slack.dev embeds them by line range and the numbering matches across the JavaScript, Python and Java examples. Don't rename them or propose renaming them.
