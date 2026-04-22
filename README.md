# Vaadin POC — Booking System

This repository is a small Vaadin + Spring Boot proof-of-concept application that demonstrates a component-based
UI layout and a feature-oriented package structure.

## Overview

The application exposes a simple booking UI on the home page where users can pick a date and add an optional
description. The UI is split into reusable components under `src/main/java/com/jcon/components` so they can be
recomposed or tested independently.

## Key packages

- `com.jcon`: application entry points and simple views.
- `com.jcon.base.ui`: shared UI building blocks used across views (e.g. `MainLayout`).
- `com.jcon.components`: small, focused UI components such as `BookingForm` and `SelectedDatesList`.

Files you will likely inspect first:

- [src/main/java/com/jcon/MainView.java](src/main/java/com/jcon/MainView.java)
- [src/main/java/com/jcon/components/BookingForm.java](src/main/java/com/jcon/components/BookingForm.java)
- [src/main/java/com/jcon/components/SelectedDatesList.java](src/main/java/com/jcon/components/SelectedDatesList.java)

## Components

- `BookingForm` — a horizontal composite that contains a `DatePicker`, a description `TextField`, and an `Add Date`
  button. It fires a `DateAddedEvent` when the user adds a booking.
- `SelectedDatesList` — a thin wrapper around an `UnorderedList` that displays added dates (with optional description).
- `MainView` — composes the components above and wires events so added dates are appended to the list.

This layout keeps view code minimal and makes each component easy to reuse or test in isolation.

## Running locally (development)

Start the app from your IDE by running the `Application` class or use the provided wrapper:

```bash
./mvnw
```

Open the app at `http://localhost:8080/` and you should see the Booking system home page.

## Build & Docker

Build a production artifact:

```bash
./mvnw package
```

Build Docker image:

```bash
docker build -t vaadin-poc:latest .
```

## Development notes

- To add new UI components, place them under `src/main/java/com/jcon/components` and keep them focused and
  self-contained (UI + events). Use the `ComponentEvent` pattern for communication with parent views.
- If you need persistence, add an appropriate feature package (e.g. `com.jcon.bookings`) with service and repository
  layers and wire it into the UI components.
- Consider adding unit tests for components using Vaadin TestBench or plain unit tests for logic extracted from
  components.

## Next improvements

- Per-item remove/undo controls for booked dates.
- Persist bookings to a repository and add a management view.
- Responsive styling and accessibility improvements.

---
If you'd like, I can run a quick build to verify everything compiles, add per-item remove buttons, or persist
bookings to a simple in-memory repository. Which would you prefer next?
