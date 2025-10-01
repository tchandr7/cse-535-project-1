Student Name: **Tejas Chandrasekhar**

ASURITE: **tchandr7**

ASU ID: **1233415172**

Course Code: CSE 535

Course Name: Mobile Computing

Term: Fall 2025

Generative AI Acknowledgment: Portions of the code in this project were generated with assistance from Gemini, an AI tool developed by Google. 
Reference: https://gemini.google.com/
* Estimated percentage of code influenced by Generative AI: 5%

Project: **Project 1 - Context Monitoring App**

# Writing Assignment

## QUESTION 1:

Imagine you are new to the programming world and not proficient enough in coding. But, you have a brilliant idea where you want to develop a context-sensing application like Project 1. You come across the Heath-Dev paper and want it to build your application. Specify what Specifications you should provide to the Health-Dev framework to develop the code ideally. (15
points)

### ANSWER: 

I would provide the following details to the Health-Dev Specification Module:
  1.	Sensing and Computation Specifications:

  - Heart Rate Signal Specification Module:

    - Sensor properties:
        - Type of sensor: Smartphone’s built-in camera to perform heart rate sensing as mentioned in Project 1
        - Sampling frequency: A sampling rate suitable for heart rate sensing
        - Platform type: Smartphone
    - Sensor subcomponents:
      - Algorithm subcomponent: Name of the algorithm = “heart rate calculator” to be matched from codebase
      - In my opinion, communication subcomponent and data subcomponent do not apply to our Project 1
    - Sensor connections:
      - Connection from raw camera data directly to heart rate calculator algorithm
          
  -  Respiratory Rate Signal Specification Module:

      - Sensor properties:
        - Type of sensor: Smartphone’s built-in accelerometer
        - Sampling frequency: A sampling rate suitable to capture breathing movements
        - Platform type: Smartphone
      - Sensor subcomponents:
        -   Algorithm subcomponent: Name of the algorithm = “respiratory rate calculator” to be matched from codebase
        -   In my opinion, communication subcomponent and data subcomponent do not apply to our Project 1
      -   Sensor connections:
          -   Connection from raw camera data directly to respiratory rate calculator algorithm
          
2.	Smart Phone Specification (Android-based):
- Screen 1: Main Menu
  - UI Components: 2 buttons
  - Execution Sequences:
    - OnClick function for “Record health data” button to navigate to Screen 2
    - OnClick function for “Delete all recorded data” button to delete all database records
- Screen 2: Vitals Measurment
  - UI Components: 3 buttons and 2 text views
  - Execution Sequence and Commands:
    - OnClick for “Measure Heart Rate” to send command to sensor (to start sensing). Corresponding text view would be connected to the output of heart rate calculator algorithm execution sequence to display the result
    - OnClick for “Measure Respiratory Rate” to send command to sensor (to start sensing). Corresponding text view would be connected to the output of respiratory rate calculator algorithm execution sequence to display the result
    - OnClick for “Continue” to navigate to Screen 3
- Screen 3: Symptoms Logging
  - UI Components: 10 rating inputs and 1 button
  - Execution Sequence:
    - OnClick for “Upload Symptoms” to create a new database record containing all 12 health data points
    
Note: I would not need Network specification because, unlike a typical BSN, I do not have a network of multiple devices. I only have one smartphone

## QUESTION 2:
In Project 1 you have stored the user’s symptoms data in the local server. Using the bHealthy application suite how can you provide feedback to the user and develop a novel application to improve context sensing and use that to generate the model of the user? (15 points)

### ANSWER:

The user’s symptoms data we store in the local server and the Context Monitoring app we have built as part of Project 1 is equivalent to the assessment application component of bHealthy where we capture the user’s vital signs and symptoms. Based on this assessment, the app could suggest an action, such as a guided meditation if the user’s stress rating is too high or our novel training app. Like “Forest: Focus for Productivity” app, we can gamify the user’s health monitoring to make it fun and motivate the user to keep a healthy score. Based on the user’s vitals and symptoms logging each day, a new tree can be planted. If the user reports healthy vital signs and symptoms, a healthy green tree is grown for the day. These daily trees accumulate over a weekly and monthly period to create a forest. If the user reports poor vitals and high ratings for symptoms on a particular day, the tree would also struggle to thrive.  A simple visual of the week’s or month’s forest would provide feedback to the user about their health.

The main drawback of our app in Project 1 is that we do not capture the user’s physical state, physical environment, and emotional state. Using bHealthy, we can provide additional context to the data we have logged in our local database. Some novel apps to improve context would be 1) Environment Monitor that uses the phone’s microphone and camera (only if the user provide additional permissions) to capture the environment the user is in while logging their vitals and symptoms and 2) Voice and Sentiment Analyzer that requires the user to record an audio about how they are feeling, how their day was, etc. to analyze their emotional and mental state (this would obviously require the use of AI).

Along with the vital signs and symptoms rating data that is stored in our local database, we can use the newly captured data from our Forest: Health training app, Environment Monitor, and Voice and Sentiment Analyzer to generate a user model with much richer context. We can simply use bHealthy Wellness Report and convert health data into a score. We can analyze the data from the wellness report. For example, the user is having frequent headaches on Monday morning because the user is travelling in roads with heavy traffic. This provides actionable insights to the user.

## QUESTION 3:

A common assumption is mobile computing is mostly about app development. After completing Project 1 and reading both papers, have your views changed? If yes, what do you think mobile computing is about and why? If no, please explain why you still think mobile computing is mostly about app development, providing examples to support your viewpoint (10 points)

### ANSWER: 

Almost everyone would say “Yes” and that their views have changed and mobile computing and app development are very different. But to be honest, I would still say “No”. My views have not changed. After completing project 1 and reading the papers on bHealthy and Health-Dev, I would side with the assumption that mobile computing is mostly about app development. I understand that app development is a higher level of abstraction than mobile computing and that a lot of the behind-the-scenes system is hidden from a traditional app development perspective. The gap between modern-day app development and mobile computing is blurring. A good app developer must think deeper than what the UI looks like. App devs must take the system’s limitations and capabilities into concern. But at the end of the day, the app is key. Without a good app (UI and UX), a user is discouraged from using even the most sophisticated of systems. All the value of the mobile computing system is delivered through the app. In bHealthy, PETPeeves is a UI element of the app and every training application, which is key for user feedback and wellness report generation. Poor user experience i.e., poor app development equals low user retention and inability to generate accurate wellness scores. In Health-Dev, seemingly the entire process of providing specifications using AADL to generate code that can run on a smart phone aka app development. Surely mobile computing consists of more detail compared to app development but “mobile computing is mostly about app development”. “Perception is reality” in business and app development is the showman that attracts users to a mobile computing system.






