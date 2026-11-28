# Level 3 – Advanced Java Applications

## 1. Overview

This folder contains four advanced Java programming tasks completed as part of my **Java Development Internship at Cognifyz Technologies**.

These tasks helped me gain practical experience in networking, multithreading, file handling, GUI development, and working with external APIs.

## 2. Technologies Used

- **Java:** Core programming language.
- **Java Swing:** Developing graphical user interfaces.
- **Java AWT:** GUI components and event handling.
- **Socket Programming:** Communication between client and server.
- **Multithreading:** Executing multiple tasks concurrently.
- **HTTPURLConnection:** Connecting to an external API.
- **JSON:** Parsing API responses.
- **File Handling:** Reading, creating, deleting, and renaming files.

## 3. Tasks Completed

### Task 1: Chat Application

**Description:**

Developed a client-server chat application using Java Socket Programming. The server accepts multiple client connections and broadcasts messages to all connected users. Each client connects to the server using a username and can exchange messages with other connected clients.

**Features:**
- Establishes communication between server and clients.
- Supports multiple client connections.
- Allows users to connect using unique usernames.
- Checks whether a username is already in use.
- Broadcasts messages to all connected clients.
- Displays notifications when users join or leave the chat.
- Allows users to disconnect using `/exit`.

**Concepts Used:**
- Socket Programming.
- ServerSocket and Socket.
- Client-server architecture.
- Multithreading.
- ConcurrentHashMap.
- ExecutorService.
- Input and output streams.

**Source Files:**
- `ChatServer.java`
- `ChatClient.java`

**How to Run:**

First, start the server:

```bash
javac ChatServer.java
java ChatServer
```

Then open separate terminals for clients:

```bash
javac ChatClient.java
java ChatClient
```

Run the client command in multiple terminals to connect multiple users to the same server.

**Output Screenshots:**

<img width="975" height="289" alt="image" src="https://github.com/user-attachments/assets/6cb28b36-3b7d-49fb-99ae-eaf7fbc9ceb0" />
<img width="975" height="289" alt="image" src="https://github.com/user-attachments/assets/eee66a4c-22a5-45f1-866d-c2f7ff774d4c" />


<img width="975" height="169" alt="image" src="https://github.com/user-attachments/assets/f871e2ce-f6c0-451d-8267-1de7feb4b5a3" />

---

### Task 2: Currency Converter

**Description:**

Developed a Java-based currency converter that retrieves exchange-rate information from an external API and converts an entered amount from one currency to another.

**Features:**
- Accepts the base currency from the user.
- Accepts the target currency from the user.
- Takes the amount to be converted.
- Retrieves exchange-rate information from an external API.
- Parses the JSON response to obtain the exchange rate.
- Calculates and displays the converted amount.
- Handles errors while fetching exchange-rate information.

**Concepts Used:**
- HTTPURLConnection.
- API integration.
- JSON parsing.
- URL and network communication.
- BufferedReader.
- StringBuilder.
- Exception handling.
- Arithmetic operations.

**Source File:** `CurrencyConverter.java`

**External Library:**

- `org.json` – Used to parse the JSON response received from the exchange-rate API.

**How to Run:**

Make sure the required JSON library is available in your Java classpath.

```bash
javac -cp ".;json.jar" CurrencyConverter.java
java -cp ".;json.jar" CurrencyConverter
```

Replace `json.jar` with the actual name or path of the JSON library JAR file. The commands above use Windows classpath syntax.

An active internet connection is required to retrieve exchange-rate information.

**Output Screenshot:**

<img width="971" height="367" alt="image" src="https://github.com/user-attachments/assets/ceb0f8e1-8a5f-438e-92b8-220d543466ae" />

---

### Task 3: File Manager

**Description:**

Developed a desktop-based File Manager application using Java Swing. The application provides a graphical interface for selecting folders, viewing files, opening file contents, creating new files, deleting files, and renaming files.

**Features:**
- Provides a graphical user interface.
- Allows users to select a folder.
- Displays files and folders in a list.
- Opens and displays text file contents.
- Supports double-clicking to open selected files or folders.
- Creates new files.
- Deletes selected files.
- Renames selected files.
- Displays messages for successful and unsuccessful operations.

**Concepts Used:**
- Java Swing.
- Java AWT.
- JFrame and JPanel-related GUI components.
- JList and DefaultListModel.
- JFileChooser.
- JTextArea.
- JSplitPane.
- Event handling.
- File handling.
- IOException.

**Source File:** `FileManager.java`

**How to Run:**

```bash
javac FileManager.java
java FileManager
```

**Output Screenshots:**

<img width="975" height="613" alt="image" src="https://github.com/user-attachments/assets/d330a2b8-bdc4-4f27-8a34-72b83fbde816" />

<img width="975" height="483" alt="image" src="https://github.com/user-attachments/assets/be14faf6-333e-4ee7-b020-274301e4d353" />

---

### Task 4: Multithreading Application

**Description:**

Developed a Java application demonstrating multithreading through a shared bank account. Multiple threads perform deposit and withdrawal operations on the same account. Synchronization and locking mechanisms are used to manage concurrent access to the shared balance.

**Features:**
- Creates a shared bank account with an initial balance.
- Creates multiple transaction threads.
- Performs deposit operations.
- Performs withdrawal operations.
- Uses synchronization for deposit operations.
- Uses ReentrantLock for withdrawal operations.
- Checks the available balance before withdrawal.
- Displays transaction details and updated balances.

**Concepts Used:**
- Multithreading.
- Thread class.
- Shared resources.
- Synchronization.
- ReentrantLock.
- Lock and unlock mechanisms.
- Race condition prevention.
- Concurrent execution.

**Source File:** `MultiThreadApp.java`

**How to Run:**

```bash
javac MultiThreadApp.java
java MultiThreadApp
```

**Output Screenshot:**

<img width="975" height="311" alt="image" src="https://github.com/user-attachments/assets/06ec69fa-7279-4f9d-aba1-1a350b552293" />

---

## 4. Project Folder Structure

```text
Level-3-Advanced/
│
├── Task-1-Chat-Application/
│   ├── ChatServer.java
│   ├── ChatClient.java
│
├── Task-2-Currency-Converter/
│   ├── CurrencyConverter.java
│
├── Task-3-File-Manager/
│   ├── FileManager.java
│
├── Task-4-Multithreading-Application/
│   ├── MultiThreadApp.java
│
└── README.md
```

## 5. Prerequisites

- Java Development Kit (JDK) installed.
- Java-compatible IDE or terminal.
- Internet connection for the Currency Converter.
- Required `org.json` library for the Currency Converter.
- Multiple terminal windows for testing the Chat Application.

## 6. Learning Outcomes

Through these tasks, I gained practical experience in:

- Developing client-server applications using Java Socket Programming.
- Understanding communication between multiple clients and a server.
- Working with Java threads and concurrent execution.
- Implementing synchronization and locking mechanisms.
- Integrating external APIs into Java applications.
- Parsing JSON responses.
- Developing desktop applications using Java Swing.
- Performing file operations using Java I/O.
- Handling exceptions and managing resources.

## 7. Conclusion

Completing these advanced Java programming tasks helped me strengthen my understanding of Java concepts beyond basic programming. These projects provided practical exposure to networking, API integration, GUI development, file management, and multithreading.

**Internship Organization:** Cognifyz Technologies

**Internship Domain:** Java Development
