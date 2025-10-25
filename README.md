\# Community Forum



A full-stack community forum application with user authentication, post management, and commenting system.



\## 🚀 Tech Stack



\### Backend

\- \*\*Framework:\*\* Spring Boot 3.5.6

\- \*\*Security:\*\* Spring Security + JWT Authentication

\- \*\*Database:\*\* MySQL 8.0

\- \*\*ORM:\*\* Spring Data JPA + Hibernate

\- \*\*Build Tool:\*\* Maven



\### Frontend

\- \*\*Framework:\*\* React 18

\- \*\*Routing:\*\* React Router

\- \*\*HTTP Client:\*\* Axios

\- \*\*Styling:\*\* Tailwind CSS



\## ✨ Features



\- 🔐 User authentication with JWT tokens

\- 📝 Create, read, update, and delete posts

\- 💬 Comment on posts

\- 🎨 Responsive UI design

\- 🔒 Role-based access control

\- 🌐 RESTful API architecture



\## 📁 Project Structure

```

community-forum/

├── backend/          # Spring Boot application

│   ├── src/

│   └── pom.xml

└── frontend/         # React application

&nbsp;   ├── src/

&nbsp;   └── package.json

```



\## 🛠️ Setup Instructions



\### Prerequisites

\- JDK 17+

\- Node.js 14+

\- MySQL 8.0

\- Maven 3.6+



\### Backend Setup



1\. Navigate to backend directory:

```bash

cd backend

```



2\. Create MySQL database:

```sql

CREATE DATABASE community\_forum;

```



3\. Update `src/main/resources/application.properties` with your database credentials



4\. Run the application:

```bash

mvn spring-boot:run

```



Backend will run on `http://localhost:8080`



\### Frontend Setup



1\. Navigate to frontend directory:

```bash

cd frontend

```



2\. Install dependencies:

```bash

npm install

```



3\. Start development server:

```bash

npm start

```



Frontend will run on `http://localhost:3000`



\## 📡 API Endpoints



\### Authentication

\- `POST /api/auth/register` - Register new user

\- `POST /api/auth/login` - User login

\- `GET /api/auth/user` - Get current user info



\### Posts

\- `GET /api/posts` - Get all posts

\- `GET /api/posts/{id}` - Get specific post

\- `POST /api/posts` - Create new post (auth required)

\- `PUT /api/posts/{id}` - Update post (auth required)

\- `DELETE /api/posts/{id}` - Delete post (auth required)



\### Comments

\- `GET /api/comments/post/{postId}` - Get comments for a post

\- `POST /api/comments` - Create comment (auth required)

\- `PUT /api/comments/{id}` - Update comment (auth required)

\- `DELETE /api/comments/{id}` - Delete comment (auth required)



\## 🔐 Security



\- JWT-based stateless authentication

\- BCrypt password encryption

\- CORS configuration for frontend-backend communication

\- Protected routes and API endpoints



\## 📸 Screenshots



\[You can add screenshots here later]



\## 🎯 Learning Outcomes



This project demonstrates:

\- Full-stack development with modern technologies

\- RESTful API design and implementation

\- JWT authentication and authorization

\- Frontend-backend integration

\- Database design and ORM usage

\- Responsive UI development



\## 📝 License



This project is for educational purposes.

