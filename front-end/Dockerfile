FROM node:25-alpine3.22 AS build
WORKDIR /weather_sport/frontend

COPY package*.json .
RUN npm ci

COPY . .
RUN npm run build

FROM node:22-alpine
WORKDIR /weather_sport/frontend
RUN npm install -g serve
COPY --from=build /weather_sport/frontend/dist ./dist
EXPOSE 5173
CMD ["serve", "-s", "dist", "-l", "5173"]