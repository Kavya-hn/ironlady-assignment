# Task 2 – Lead Management & Internal Ops Dashboard

## Overview

This project focuses on **Iron Lady’s internal operations**, specifically how leads are managed after
they enter the system.

It bridges the gap between **lead intake** and **team action**.

## Problem Addressed

- Leads come from multiple sources (website, calls, webinars)
- Internal teams need a clear pipeline
- Manual follow-ups are inefficient
- No smart guidance on what action to take next

## Solution

I built an internal operations dashboard that:

- Manually adds website or call-based leads
- Displays all leads in a centralized pipeline
- Allows status updates (NEW, CONTACTED, ENROLLED)
- Shows total lead count
- Supports CRUD operations
- Generates AI-style follow-up suggestions based on lead status

## Key Features

- Website lead intake form
- Lead pipeline table
- Status-based actions
- AI follow-up message generation
- Dismissible AI suggestions
- Total leads counter
- CRUD operations (Create, Update, Delete)

## AI Follow-up Logic

When the AI icon is clicked:

- NEW → Introductory follow-up message
- CONTACTED → Reminder or engagement follow-up
- ENROLLED → Onboarding or welcome message

This helps internal teams act faster and smarter.

## Tech Stack

- HTML
- CSS
- JavaScript
- Spring Boot (Backend)
- REST APIs
- JPA / Hibernate

## How to Run

1. Start the Spring Boot backend
2. Open frontend `index.html`
3. Add and manage leads through the dashboard

## Outcome

This dashboard reduces manual effort, improves follow-up quality,
and gives Iron Lady a clear operational view of all leads.

## Here is Demo

https://drive.google.com/file/d/1TQ_MGhTere7sdsECkxoHIzGO01FgSRis/view?usp=drive_link
