# RebuttalProtocol

A shared data structure for communication between client and server.

The `main` branch and each team PR will auto-generate ${BRANCH}-${LANG} branch commits for language bindings. Currently these are:

- Java
- Rust
- Typescript

## Documentation

use `yarn run docs` to regenerate the protocol README files from sources

## Overview

This project describes communications over a websocket between a server and multiple clients, it also formalises the [Client-to-Client communication over WebRTC](CLIENT.md).

Clients wishing to join a voice channel need WebRTC capabilities, and the server only brokers the direct communication between clients, it does not accept video or audio streams at all.

All clients and the server **MUST** start each connection speaking v0.


## Terminology

Throughout this specification the following terms have strict meanings:
• User: An authenticated account on the server. A User may have zero, one, or multiple active Connections simultaneously.
• Connection: A single authenticated WebSocket session belonging to a User, identified privately by a persistent Connection UUID. A Connection can be active in at most one voice room at a time.
• Peer: Ephemeral public session identifier assigned to each Connection upon switching to v1. Every Connection has a Peer ID, but not every Connection is **A Peer**
	• Inside a voice room, every active Connection is a Peer identified by its PeerUUID (including the local Connection itself).
	• Another Connection outside that voice room (idle or in a different voice room) is not a Peer.
	• When not in a voice room, a Connection has no Peers.

## Socket close codes

While servers **MAY** send other websocket close codes, these ones have defined meaning

### 3001 Invalid protocol packet

Client sent a packet that was not valid. This may mean:
- The `type` is not known
- The `type` is not valid for the protocol currently being used
- `type` is correct but some required fields are missing
- `type` is correct but some extraneous fields exist

### 3002 Authentication error

Client has supplied credentials that are invalid. This is only sent as a fatal error, not for challenges

### 3003 Session replaced

This session has been disconnected because it reconnected elsewhere. This should only happen to roaming sessions and it is unexpected for a live connection to receive this close code.

### 3004 Session revoked

This session has been revoked by the user on another session.

### 3005 Server error

The server has encountered an unrecoverable error.