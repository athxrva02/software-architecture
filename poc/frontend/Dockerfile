# Development Dockerfile for React + Vite Frontend
# Hot Module Replacement (HMR) enabled

FROM node:18-alpine

# Set working directory
WORKDIR /app

# Copy package files for dependency installation
COPY package.json package-lock.json* ./

# Install dependencies
RUN npm install

# Copy source code
COPY . .

# Expose Vite dev server port
EXPOSE 5173

# Run Vite dev server with host binding for Docker network access
# --host 0.0.0.0 allows external connections from host machine
CMD ["npm", "run", "dev", "--", "--host", "0.0.0.0"]
