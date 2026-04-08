# Lost and Found Manager App

This is a simple Android application developed using Java in Android Studio for managing lost and found items. The application allows users to report lost items, add found items, search and filter entries, and view contact details of item owners.

## Features
- Report lost items  
- Add found items  
- Search and filter items  
- Contact owner using stored contact details  
- Simple and user-friendly interface  

## Screens
1. Home Screen  
2. Add Item Screen  
3. View Items Screen  

## Technologies Used
- Java  
- Android Studio  
- SQLite Database  
- XML for user interface  

## Data Storage
The application uses SQLite database for local storage. It stores the following details:
- Item name  
- Type (Lost or Found)  
- Place  
- Date  
- Time  
- Contact number  

## Working
The user enters item details through a form. The data is stored in the SQLite database and displayed in a ListView. The user can search and filter items. Clicking on an item shows the contact details.

## How to Run
1. Open the project in Android Studio  
2. Allow Gradle to build the project  
3. Run the application on an emulator or Android device  

## Future Enhancements
- Add direct call option for contacting the owner  
- Improve user interface design  
- Add image upload for items  
- Integrate cloud database such as Firebase  

## Project Objective
The objective of this project is to develop a simple mobile application that helps users manage lost and found items efficiently using local storage and basic Android components.

## License
This project is developed for educational purposes.
