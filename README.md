# Network Programming Projects

## Overview

A collection of networking applications developed during the Computer Networks course at Babeș-Bolyai University. The projects explore client-server communication using TCP and UDP sockets, with a focus on communication between applications written in different programming languages.

## 1. TCP Mini Chat

A chat application that uses TCP sockets to establish a reliable connection between a client and a server. The Java client provides a graphical interface for exchanging messages over the network.

### Main Features

- Client-server communication using TCP sockets
- Graphical user interface for sending and receiving messages
- Reliable and ordered message transmission
- Connection establishment and management
- Communication between Java and Python applications

### Communication Flow

The client establishes a TCP connection with the server. Once connected, messages can be exchanged through the established connection without reconnecting for each message.

## 2. UDP Guess the Word

An interactive word-guessing game based on connectionless communication using UDP sockets. The client communicates with a server that manages the game logic and validates the submitted guesses.

### Main Features

- Client-server communication using UDP datagrams
- Random word selection on the server side
- Interactive word guessing with a limited number of attempts
- Server responses based on the submitted guesses
- Communication between Java and Python applications

### Communication Flow

The client sends a guess to the server through a UDP datagram. The server processes the request and returns a response indicating whether the guess is correct or whether the game should continue.

## TCP vs. UDP

| TCP | UDP |
|---|---|
| Connection-oriented | Connectionless |
| Reliable delivery | Delivery is not guaranteed |
| Ordered message transmission | Independent datagrams |
| Used for the chat application | Used for the word-guessing game |

## Technologies & Concepts

- Java
- Python
- Spring Boot
- Java Socket Programming
- TCP/IP and UDP
- Client-Server Architecture
- Graphical User Interfaces
- Gradle

## What I Learned

Through these projects, I gained practical experience in network programming, communication between different programming languages, socket management and application-level message exchange. I also explored the differences between TCP and UDP and how each protocol can be used depending on the application's requirements.

## Repository Contents

This repository currently contains the Java client implementations for both applications. The Python server implementations are not included.
