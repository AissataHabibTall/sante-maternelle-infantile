# 🏥 Système de Gestion de la Santé Maternelle et Infantile

Application web développée avec Spring Boot permettant de gérer le suivi des femmes enceintes et des enfants, ainsi que les consultations médicales.

---

## 🚀 Technologies utilisées

- Spring Boot
- Bootstrap
- MySQL
- Java

---

## ✨ Fonctionnalités

### 👤 Gestion des utilisateurs
- Administrateurs
- Médecins
- Patients
- Gestion du profil utilisateur

### 🤰 Suivi médical
- Suivi des femmes enceintes
- Suivi des patients

### 📅 Consultations
- Planification des rendez-vous
- Historique des consultations

### 📊 Statistiques
- Rapports et tableaux de bord

---

## 📸 Aperçu

### Page de connexion
![Login](screenshots/login.png)

### Tableau de bord Admin
![Dashboard](screenshots/dashboardAdmin.png)

### Tableau de bord Patient
![Patient](screenshots/dashboardPatient.png)

### Tableau de bord Médecin
![Medecin](screenshots/dashboardMedecin.png)

---

## ⚙️ Installation

```bash
git clone https://github.com/AissataHabibTall/sante-maternelle-infantile.git
cd sante-maternelle-infantile


---

🔧 Configuration de la base de données

Dans le fichier application.properties :

spring.datasource.url=jdbc:mysql://localhost:3306/db_sante
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update

---

▶️ Lancer le projet
mvn spring-boot:run
👩‍💻 Auteur

Aissata Habib Tall
Ingénieure d'Etat en Génie Informatique (Bac+5) - Développement Logiciel
Passionnée par le développement web et mobile