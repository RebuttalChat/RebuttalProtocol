# RebuttalProtocol

A shared data structure for communication between client and server.

use `yarn run build` to create runtime checkers of the interface which are used by both client and server to ensure packets are valid

## Documentation

use `yarn run docs` to regenerate the protocol README files from sources

## Overview

This project describes communications over a websocket between a server and multiple clients.

Clients wishing to join a voice channel also need WebRTC capabilities, and the server only brokers the direct communication between clients, it does not accept video or audio streams at all.

All clients and the server **MUST** start each connection speaking v0.