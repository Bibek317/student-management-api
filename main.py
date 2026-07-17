from faker import Faker
import requests
import random

fake = Faker("en_IN")

for i in range(100):
    data = {
        "name": fake.name(),
        "rollNo": i + 100,
        "age": random.randint(18, 30),
        "email": fake.email(),
        "subject": fake.random_element([
            "Math", "Physics", "CS", "Biology",
            "Spring Boot", "Django", "FastAPI", "Rust"
        ]),
    }

    response = requests.post(
        "http://localhost:8080/students",
        json=data
    )

    print(response.status_code)
    print(response.text)