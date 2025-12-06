Real-Time Chat Application - Full-Stack Project
This project implements a secure, real-time chat service using a traditional full-stack approach. 
The application leverages Spring Boot for a robust server-side foundation and uses WebSockets with the STOMP protocol to facilitate instant,
bi-directional communication between users, with the UI rendered by Thymeleaf and modern JavaScript.
🎯 Overview
The system is designed for high-speed, persistent messaging:

Backend Focus: Utilizes Java/Spring Boot to manage WebSocket connections and message routing via the STOMP protocol.

Frontend Focus: A server-rendered UI (Thymeleaf) enhanced with JavaScript libraries (SockJS and STOMP.js) to handle real-time connection and message exchange.

Key Protocols:
WebSockets: Provides the fundamental full-duplex communication channel.

STOMP (Simple Text Oriented Messaging Protocol): Adds structure and addressing capabilities over the raw WebSocket transport, making message routing cleaner.
Feature,Technology,Description
✅ Real-Time Communication,Spring WebSocket,"Handles the underlying WebSocket connection lifecycle (connect, disconnect)."
✅ Structured Messaging,Spring Messaging (STOMP),"Routes messages to specific endpoints (e.g., topics, users) using STOMP frames."
✅ Server-Side Rendering,Thymeleaf,Used to process and serve the initial dynamic HTML views to the client.
✅ Core Application,Spring Boot,Provides the embedded server and auto-configuration for quick deployment.

Feature,Technology,Description
✅ UI Structure,HTML/CSS & Bootstrap,"Defines the semantic structure and applies responsive, modern styling."
✅ Dynamic Rendering,Thymeleaf,Works with the backend to inject initial dynamic data into the page.
✅ Client Logic,JavaScript (ES6),"Manages user input, message display, and connectivity state."
✅ WebSocket Fallback,SockJS,Provides compatibility across various browsers and networks by offering fallback mechanisms.
✅ STOMP Handling,STOMP.js,Manages the subscription and sending of STOMP messages to and from the server.

Backend
Framework,Spring Boot,Application container and configuration.
Messaging,Spring WebSocket,Server-side WebSocket implementation.
Protocol,Spring Messaging (STOMP),High-level message routing layer.
Templating,Thymeleaf,Server-side template engine for HTML views.

Fronend
Core,HTML/CSS,Page structure and styling.
Styling,Bootstrap,Responsive component library.
Logic,JavaScript (ES6),Client-side scripting and DOM manipulation.
Transport,SockJS,Reliable cross-browser WebSocket emulation/fallback.
Messaging,STOMP.js,Client implementation of the STOMP protocol.




