RealTaskManager

Tapşırıq və layihələri idarə etmək üçün veb tətbiq: Spring Boot REST API və HTML/CSS/JavaScript frontend.

Xüsusiyyətlər
Qeydiyyat və giriş (JWT, BCrypt)
USER və ADMIN rolları
Layihə və tapşırıqların yaradılması, redaktəsi və silinməsi
Tapşırıq prioriteti: LOW, MEDIUM, HIGH, URGENT
Tapşırıq statusu: TODO, IN_PROGRESS, REVIEW, DONE
Profil idarəsi və admin əməliyyatları
Swagger UI ilə API sənədləri
Texnologiyalar

Java 17, Spring Boot, Spring Security, Spring Data JPA, PostgreSQL, Gradle, HTML, CSS, JavaScript

İşə salmaq

Tələblər: JDK 17 və PostgreSQL.

Repo-nu klonla:
bash
git clone https://github.com/Amilasv/RealTaskManager.git
cd RealTaskManager
Verilənlər bazasını yarat:
sql
CREATE DATABASE taskmanagerreal;
src/main/resources/applicationexample.properties faylını eyni qovluğa application.properties adı ilə kopyala.
spring.datasource.password və jwt.secret dəyərlərini yaz. Secret ən azı 32 simvol olmalıdır.
Tətbiqi işə sal:
bash
./gradlew bootRun

Windows-da: .\gradlew.bat bootRun

Ünvanlar
Frontend: http://localhost:8080/api/index.html
Swagger UI: http://localhost:8080/api/swagger-ui.html
Əsas endpoint-lər

Bütün yollar /api ilə başlayır.

Bölmə	Yol	Giriş
Auth	/auth/register, /auth/login	Hamı
Profil	/users/me	Daxil olmuş istifadəçi
Layihələr	/projects	Daxil olmuş istifadəçi
Tapşırıqlar	/tasks	Daxil olmuş istifadəçi
Admin	/admin/**	ADMIN

Qorunan sorğularda Authorization: Bearer <token> header-i göndərilməlidir.