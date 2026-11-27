FROM nginx:1.29-alpine
COPY dist/ /usr/share/nginx/html/
COPY local-parallel.conf /etc/nginx/conf.d/default.conf
