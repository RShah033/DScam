# DScam – Student Scam Detection and Prevention System

**Project aim**

DScam is a Java-based intelligent scam detection platform designed to help students identify potentially fraudulent job advertisements, rental listings and suspicious digital communications.

The application combines a custom-trained machine learning classification model with Google's Gemini API to analyse submitted content, identify suspicious patterns and explain potential risks in plain English.

**Core objectives**

1. Develop and train a machine learning model using publicly available, appropriately licensed scam-related datasets.
2. Use text preprocessing, TF-IDF feature extraction and classification algorithms to identify suspicious content.
3. Implement a risk scoring system that ranks submissions according to their likelihood of being fraudulent.
4. Integrate Google's Gemini API to extract text from screenshots and provide contextual explanations.
5. Display suspicious keywords, phrases and other indicators that contribute to the assessment.
6. Evaluate model performance using accuracy, precision, recall and F1-score on unseen test data.
7. Compare the performance of the trained model against Gemini operating independently.

**Proposed technologies**

- Java and Spring Boot
- Oracle Tribuo for machine learning
- Google Gemini API
- MySQL
- HTML, CSS and JavaScript
- Maven

**Expected outcome**

A working web application that enables students to check suspicious communications before responding, sharing personal information or making payments. DScam will provide an understandable risk assessment rather than claiming to guarantee whether an opportunity is genuine.
