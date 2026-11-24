# Multi-user secure chat service
# Description
A simple text-based interface chatting service that provides secure communication using Java's Secure Socket Extension API (JSSE) with Transport Layer Security (TLS) protocol for encrypting data over the network communication

## Installation
Open a new terminal session and clone the project using run the following command:
```bash
git clone https://github.com/NabilS6169/Secure-Chat-Service.git
```
You can then navigate to the project directory and open it inside your IDE by calling its executable 
```bash
cd Secure-Chat-Service
idea64.exe
```
You can open the project in the IDE of your choosing for example IntelliJ Ultimate

### Requirements
**Note:** This project has been tested and operated on **JDK 25**, use of any older **JDK** version may be **incompatible** 

## Configuration

`keyool` custom 

```bash
cd src/main/resources
```

```bash
keytool -genkeypair -alias <insert-your-alias> -keyalg RSA -keysize 2048 -validity 365 -keystore $PWD/<insert-file-name>.p12
```
Navigate to ```src/main/java/org/SecureLink/server/ServerMain.java``` and replace the parameters that are passed to the cryptography instance with your own

## **Authors**
