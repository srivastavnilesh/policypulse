.PHONY: tools db-up db-down db-reset db-psql

tools:
	java -version 2>&1 | head -1
	mvn -version | head -1
	node --version
	docker --version

db-up:
	docker compose -f db/docker-compose.yml up -d

db-down:
	docker compose -f db/docker-compose.yml down

db-reset:
	docker compose -f db/docker-compose.yml down -v
	docker compose -f db/docker-compose.yml up -d

db-psql:
	docker exec -it policypulse_db psql -U policypulse -d policypulse