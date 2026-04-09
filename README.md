# Travel Destination Planner API

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Oracle](https://img.shields.io/badge/Oracle-F80000?style=for-the-badge&logo=oracle&logoColor=white)

A professional RESTful API designed to power a modern travel planning platform. This system manages everything from user authentication and role-based access to tracking travel destinations and importing external data.

##  Core Features

* **Secure Authentication:** Complete registration and login system.
* **Destination Management:** Full CRUD operations for managing global travel spots.
* **User Favorites:** Personalized experience allowing users to save and manage their favorite destinations.
* **External Integration:** Ability to search and import destination data from external providers.
* **User Roles & Security:** Managed user profiles and role-based permissions.

##  Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.x
* **Database:** Oracle Database
* **Security:** Spring Security & JWT (JSON Web Tokens)
* **Documentation:** Swagger / OpenAPI UI
* **Architecture:** Clean Architecture with DTO Mapping

---

##  API Documentation

###  Authentication (`auth-controller`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/auth/register` | Create a new user account |
| `POST` | `/auth/login` | Authenticate and receive a JWT token |

###  Destinations (`destination-controller`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/destinations` | Retrieve a list of all destinations |
| `POST` | `/destinations` | Add a new destination to the catalog |
| `GET` | `/destinations/{id}` | Get detailed info for a specific destination |
| `PATCH` | `/destinations/{id}` | Partially update destination details |
| `DELETE` | `/destinations/{id}` | Remove a destination from the system |

###  User Management (`user-controller`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/users` | List all registered users (Admin only) |
| `GET` | `/users/{userId}` | Get profile data for a specific user |
| `PUT` | `/users/{userId}` | Update user profile information |
| `PATCH` | `/users/{userId}` | Modify specific user fields |
| `DELETE` | `/users/{userId}` | Delete a user account |
| `GET` | `/users/role` | Check/Verify user authorization roles |

###  Favorites (`favorite-destination-controller`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/favorites` | Fetch the current user's list of favorites |
| `POST` | `/favorites/{id}` | Add a specific destination to favorites |
| `DELETE` | `/favorites/{id}` | Remove a destination from favorites |

###  External Data (`external-destination-controller`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/externalDestinations` | Fetch available data from external sources |
| `POST` | `/externalDestinations/name` | Search external destinations by name |
| `POST` | `/externalDestinations/import` | Import selected external data into local database |

---

##  Getting Started

### Prerequisites
* JDK 21 or higher
* Maven 3.x
* Oracle Database instance

### Installation
1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/basmamounir01/TravelDestination.git](https://github.com/basmamounir01/TravelDestination.git)
    ```
2.  **Configure Database:** Update the `src/main/resources/application.properties` with your Oracle DB credentials.
3.  **Build & Run:**
    ```bash
    mvn clean install
    mvn spring-boot:run
    ```
