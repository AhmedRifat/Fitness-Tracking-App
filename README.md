# Fitness Tracker App

## 🧭 Introduction

In today's fast-paced world, maintaining a consistent and healthy lifestyle has become increasingly challenging. With limited time and growing responsibilities, people often struggle to track their health and fitness.

To address this, we developed the **Fitness Tracker App** — a simple, intuitive, and efficient mobile platform that helps users monitor their health through:

- Step counting
- BMI calculation
- Daily water intake tracking
- Sleep monitoring
- Motivation and wellness habit building

---

## 🎯 Project Overview

The **Fitness Tracker App** supports users in achieving their health goals through **real-time tracking**, **goal setting**, and **motivational feedback**.  
It balances **comprehensive health monitoring** with **ease of use**, focusing on key metrics that can be easily tracked using smartphone sensors.

The app’s **user-friendly interface** ensures an engaging experience for everyone — from beginners to fitness enthusiasts.

---

## 🌟 Key Features

### 🏃 Step Count

- Tracks steps using the smartphone's accelerometer.
- Real-time progress shown in the dashboard.
- Works in the background; stops only with a long tap on the **Stop** button.

### ⚖️ BMI Calculator

- Calculates BMI from user input (height, weight).
- Displays healthy ranges and categories.
- Sends periodic reminders to encourage progress tracking.

### 💧 Water Intake Tracking

- Sends reminders to drink water when intake is low.
- Sends congratulatory notifications when goals are met.
- Encourages consistency through positive reinforcement.

### 😴 Sleep Monitoring

- Records sleep and wake times.
- Focuses on duration and consistency (no external device needed).

### 👤 User Profile

- Users can edit personal data like height, weight, and age.

### 🔐 Google Authentication

- Easy login and registration via **Google Auth** (no password hassle).

### 📊 Intuitive Dashboard

- Displays step count, calories burned, and water intake.
- Colorful circular progress bars with numerical indicators.

---

## 🎯 Target Audience

- **Students & Young Adults:** Balancing study and work with minimal effort.
- **Busy Professionals:** Efficient, non-intrusive fitness tracking.
- **Fitness Beginners:** Structured, visual habit-building tools.

---

## 🧩 Technical Implementation

### 🛠️ Development Environment

- **IDE:** Android Studio
- **Language:** Java
- **UI Design:** XML

### 🎨 User Interface

- Simple, visually comfortable layout.
- Uses `LinearLayout`, `ConstraintLayout`, `FrameLayout`, and `ScrollView`.
- Light theme with soft, eye-friendly colors.

### ☁️ Remote Connection

- **Firebase Realtime Database** for user data synchronization.
  <img width="396" height="491" alt="image" src="https://github.com/user-attachments/assets/6b67c6e4-1cd6-4461-91e5-8f03c4b4340c" />

- **Google Auth** handled via Firebase Authentication.
- JSON-based storage for easy integration and real-time updates.

### ⚙️ Android SDK

- **SensorManager:** For step counting using accelerometer.
- **NotificationBuilder:** For user notifications and reminders.

### 💾 Local Connection

- **SharedPreferences:** For storing data locally.

### 🧵 Threading Implementation

- Firebase manages background threading for data sync and real-time updates automatically.

---

## 💰 Business Model

### Free Version (with Ads)

- Full access to all core features (steps, BMI, water, sleep).
- Supported by non-intrusive ads that don’t interrupt core interactions.

### Premium Version (One-time Purchase)

- **Ad-free** experience.
- Same functionality as free version + upcoming features:
  - AI-based smart goal suggestions
  - Social fitness challenges
  - Advanced sleep and stress monitoring
  - Smartwatch integration

---

## ⚠️ Limitations

- Step count graph (daily/weekly/monthly) not yet implemented.
- Water intake notifications not fully completed (user input timer pending).

---

## 🚀 Future Work

- Fix existing bugs and limitations.
- Add AI-driven goal recommendations.
- Implement smartwatch pairing.
- Improve analytics and visualization.

---

## 🖼️ Screenshots

<div align="center">
  <img src="https://github.com/user-attachments/assets/60fa09bc-bfc8-4459-9c76-fb6230a2ac02" width="200" />
  <img src="https://github.com/user-attachments/assets/ead1e869-9ebd-4064-9f6d-bceb0b28671a" width="200" />
  <img src="https://github.com/user-attachments/assets/84778514-6c49-4c77-992a-3743f50b4c7c" width="200" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/7a577ce0-1147-479e-8b90-9494ca6fd84f" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/a5175d8b-4a10-4ab6-bb26-d998e976cc1a" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/49b658f0-0af1-40d0-bf83-dd3a2d2651c3" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/1c6611f3-9ab4-4b2d-9ad0-929831df6651" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/65d5d4ed-4895-46fe-bbe8-5f1f90bad25c" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/40bb0b22-9df9-468b-a358-1ff7b44b7c29" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/d8cff389-4989-4ede-b75e-4ad9d2834747" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/045463b9-982b-4cdb-ac45-4f0d3490020e" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/90e8340c-b5cd-40c8-a09a-073c628ad1aa" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/51193995-304b-488e-821b-f5693aa03560" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/c7db6bdc-1af6-4e60-b3c4-8c0858d5437c" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/f5fc8554-30ea-4c89-8df9-ab4d8d02973e" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/441efb10-6090-4597-8b76-56b5c09086db" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/0d3ef2ec-2d09-4180-9449-0de56e05f092" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/5aa03b09-7321-4de6-a844-3aaa14b4d9c0" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/9c9acbdd-784f-4d29-a534-2d1b3dad2a2d" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/b368ae35-8a62-4505-86de-59290a6c104e" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/49f061a1-5ace-4bc1-89e7-d23d15948c01" />
  <img width="200"  alt="image" src="https://github.com/user-attachments/assets/1b888dab-40c8-4cb4-b2ba-8f4c6dc481c3" />
</div>

---

## 🏁 Conclusion

The **Fitness Tracker App** provides an accessible and effective way to monitor health in modern life.  
Despite minor limitations, it offers strong functionality through:

- Real-time tracking
- Firebase integration
- Clean UI design

The freemium model ensures sustainability while allowing everyone access to essential health tools.  
Future enhancements will expand functionality — proving that **practical health tech can be impactful even with simple design and limited resources**.

---

## License

This project is licensed under the MIT License. © 2025 Redown Ahmed.
