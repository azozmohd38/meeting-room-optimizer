# Meeting Room Optimization System

A Java Spring Boot web application that helps staff book a meeting room and automatically chooses the best-fit room.

## Technologies

- Java 17
- Spring Boot: Web, Data JPA, Thymeleaf
- H2 in-memory database
- Maven
- Bootstrap 5

## Features completed

- Add, list, and delete meeting rooms.
- Create a booking with title, organizer, attendees, date, time, and equipment requirements.
- Reject booking conflicts in the same room using:

  ```text
  newStart < existingEnd AND newEnd > existingStart
  ```

- Select the smallest available room that meets capacity and equipment requirements.
- Reject bookings outside working hours (08:00-18:00), shorter than 15 minutes, or longer than 4 hours.
- Dashboard with today's bookings and utilization percentage for each room.
- Cancel bookings.

## Sample rooms loaded at startup

| Room | Capacity | Floor | Projector | Video Conference |
|---|---:|---:|---|---|
| Alpha | 4 | 1 | No | No |
| Beta | 8 | 1 | Yes | No |
| Gamma | 12 | 2 | Yes | Yes |
| Delta | 20 | 2 | Yes | Yes |

Test case: for 6 attendees with a projector from 10:00 to 11:00, the system selects **Beta**. If Beta is already booked for that time, it selects **Gamma**.

## How to run

1. Open the project folder in IntelliJ IDEA.
2. Wait for Maven dependencies to load.
3. Run `MeetingRoomOptimizerApplication`.
4. Open `http://localhost:8080`.

Or run in a terminal with Maven installed:

```bash
mvn spring-boot:run
```

## Useful URL

- Application: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:meetingrooms`
- Username: `sa`
- Password: leave empty

## Screenshots

After running the application, add two screenshots in this folder before GitHub submission:

- `screenshots/dashboard.png`
- `screenshots/booking-form.png`
