from faker import Faker
import requests
import random

fake = Faker()

for i in range(100):
    data = {
        "name": fake.name(),
        "rollNo": i + 1,
        "age": random.randint(18, 30),
        "email": fake.email(),
        "subject": fake.random_element(["Math", "Physics", "CS", "Biology","spring boot","django","fastapi","rust"]),
    }

    requests.post("http://localhost:8080/students", json=data)
