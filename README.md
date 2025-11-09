# Sudoku

## Description
Api REST following Jakarta specifications, build with Maven, deployed on payara/micro:6.2025.10 in Docker.

### Build and Run with Docker
docker build -t sudoku . && docker run -d -p 8080:8080 sudoku

### Test the API
- Using `curl`:
  curl -X GET http://localhost:8080/api/game
- Open in your browser: http://localhost:8080/api/game

## Purpose
- Training to Jakarta EE Web Profile (Peristence, CDI, REST) implementations
- Java Collections