#dockerfile / frontend
FROM node:20-alpine
WORKDIR /app
COPY package.json .
RUN npm install
COPY . .
#CMD excutes when container is started..
CMD ["node","server.js"]  
