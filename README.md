# Multi-user secure chat service
# Description
A simple text-based interface chatting service that provides secure communication using Java's Secure Socket Extension API (JSSE) with Transport Layer Security (TLS) protocol for encrypting data over the network communication.

## Installation
Open a new terminal session and clone the project using run the following command:
```bash
git clone https://github.com/NabilS6169/Secure-Chat-Service.git
```
Navigate to the project directory
```bash
cd Secure-Chat-Service
```
You can open the project in the IDE of your choosing for example e.g. IntelliJ Ultimate (What was used for the project)

### Requirements
**Note:** This project requires **JDK 25** to work, using any older **JDK** version may be **incompatible** 

## Configuration

For the project you will need to create keystore files, One is needed for the server to authenticate itself and one for the client to store a list of trusted parties. There are various tools that can be used to create a keystore files for the project **keytool** is recommended because it is built into java.

Navigate to your resources folder
```bash
cd src/main/resources
```

### Server

Generate a self-signed certificate with a set of keys for the server using the following command 

```bash
keytool -genkeypair -alias <insert-your-alias> -keyalg RSA -keysize 2048 -validity 365 -keystore $PWD/<insert-file-name>.p12
```
Navigate to ```src/main/java/org/SecureLink/server/ServerMain.java``` and replace the keyStoreName and password with your own

### Client 

1. Export your server's certificate

```bash
keytool -exportcert -keystore <server-keystore-name> -storepass <server-keystore-password> -file $PWD/<insert-truststore-name>.crt
```

2. Import the server's certificate to the client's truststore 

```bash
keytool -importcert -alias <insert-alias> -storepass <insert-password> -file <insert-truststore-name> -keystore <insert-new-keystore-name>.p12
```

### **Firewall**

If you are connecting the client code and server code from different machines you will need to configure your machine's firewall to allow traffic to the server's listening port.

## **Authors**

[Nabil](https://github.com/NabilS6169)

[Ellis](https://github.com/EllisHannaAston)