#!/bin/bash

# Movie Suggestion App - Quick Start Script

echo "🎬 Movie Suggestion App - Quick Start"
echo "====================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Check prerequisites
echo "${BLUE}Checking prerequisites...${NC}"

if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed"
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed"
    exit 1
fi

if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed"
    exit 1
fi

echo "${GREEN}✓ All prerequisites found${NC}"
echo ""

# Build Backend
echo "${BLUE}Building Backend Services...${NC}"
cd backend
mvn clean install -DskipTests
if [ $? -ne 0 ]; then
    echo "❌ Backend build failed"
    exit 1
fi
cd ..
echo "${GREEN}✓ Backend built successfully${NC}"
echo ""

# Build Frontend
echo "${BLUE}Installing Frontend Dependencies...${NC}"
cd frontend
npm install
if [ $? -ne 0 ]; then
    echo "❌ Frontend dependency installation failed"
    exit 1
fi
cd ..
echo "${GREEN}✓ Frontend dependencies installed${NC}"
echo ""

echo "${GREEN}✓ Setup completed successfully!${NC}"
echo ""
echo "Next steps:"
echo "1. Start Movies Service:       cd backend/movies-service && mvn spring-boot:run"
echo "2. Start Preferences Service:  cd backend/preferences-service && mvn spring-boot:run"
echo "3. Start Gateway:              cd backend/gateway && mvn spring-boot:run"
echo "4. Start Frontend:             cd frontend && npm start"
echo ""
echo "Then open http://localhost:3000 in your browser"
