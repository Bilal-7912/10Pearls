# Assignment No. 4 – API Testing

Functional and basic performance testing for the public **JSONPlaceholder** REST API (`https://jsonplaceholder.typicode.com/`) using **Postman** and **Apache JMeter**.

## Project Structure

```text
assignment-4-api-testing/
├── postman/
│   ├── JSONPlaceholder_API_Tests.postman_collection.json
│   └── JSONPlaceholder.postman_environment.json
├── jmeter/
│   ├── JSONPlaceholder_Load_Test.jmx
│   └── reports/                 # Save generated JMeter HTML reports / screenshots here
├── README.md
└── .gitignore
```

## Part 1: Postman Functional & Automated API Tests

### Endpoints Covered

| Folder | Request | Method & Endpoint | Expected Status | Validations |
|---|---|---|---|---|
| 1. GET Endpoints | GET All Posts | `GET /posts` | `200 OK` | Response time < 2s, JSON array of 100 posts, required keys (`id`, `userId`, `title`, `body`) & types |
| 1. GET Endpoints | GET Single Post by ID | `GET /posts/1` | `200 OK` | Response time < 2s, exact keys & field types, matching `id`, `userId`, non-empty `title` & `body` |
| 1. GET Endpoints | GET Posts by User ID | `GET /posts?userId=1` | `200 OK` | Every returned post matches `userId = 1` |
| 1. GET Endpoints | GET Non-Existent Post | `GET /posts/9999` | `404 Not Found` | Empty JSON object `{}` |
| 2. POST Endpoints | POST Create New Post | `POST /posts` | `201 Created` | Returned object echoes `title`, `body`, `userId` and generates `id > 100`; saves `createdPostId` |
| 3. PUT Endpoints | PUT Update Existing Post | `PUT /posts/1` | `200 OK` | Returned object matches updated `id`, `title`, `body`, `userId` |
| 4. DELETE Endpoints | DELETE Post by ID | `DELETE /posts/1` | `200 OK` | Response time < 2s, empty JSON object `{}` |

### How to Run in Postman (GUI)

1. Open **Postman**.
2. Click **Import** and select both files from `postman/`:
   - `JSONPlaceholder_API_Tests.postman_collection.json`
   - `JSONPlaceholder.postman_environment.json`
3. Select **JSONPlaceholder Environment** from the environment dropdown in the top-right corner.
4. Click the `...` menu on the **JSONPlaceholder API Tests** collection → **Run collection**.
5. Click **Run JSONPlaceholder API Tests** to execute all requests and view automated test results.

### How to Run with Newman (CLI)

```bash
npm install -g newman
newman run postman/JSONPlaceholder_API_Tests.postman_collection.json \
  -e postman/JSONPlaceholder.postman_environment.json
```

> Note: JSONPlaceholder is a fake REST API. `POST`, `PUT`, and `DELETE` requests are simulated and return realistic responses without persisting changes on the server.

## Part 2: Apache JMeter Load Testing

### Latest CLI Run

The plan was executed with Apache JMeter 5.6.3 in non-GUI mode. It completed **250 samples** (10 threads, 5-second ramp-up, 5 loops), with **0 errors**, **308 ms average**, **102 ms minimum**, and **854 ms maximum**. The raw JTL and generated HTML dashboard are saved in `reports/`.

### Test Plan Configuration (`jmeter/JSONPlaceholder_Load_Test.jmx`)

- **Protocol / Host:** `https://jsonplaceholder.typicode.com`
- **Thread Group:**
  - Number of Threads (Users): **10**
  - Ramp-Up Period: **5 seconds**
  - Loop Count: **5**
- **HTTP Request Samplers (with Response Assertions):**
  - `GET /posts` (Assert HTTP `200`)
  - `GET /posts/1` (Assert HTTP `200`)
  - `POST /posts` (Assert HTTP `201`)
  - `PUT /posts/1` (Assert HTTP `200`)
  - `DELETE /posts/1` (Assert HTTP `200`)
- **Total Samples per Run:** 10 users × 5 loops × 5 samplers = **250 requests**
- **Listeners:**
  - **View Results Tree** (inspect individual request/response details during debugging)
  - **Summary Report** (analyze aggregate metrics)

### How to Run in JMeter (GUI Mode — quick verification & screenshots)

1. Install **Java (JDK 11+)** and **Apache JMeter 5.6.x**.
2. Launch JMeter (`jmeter.bat` on Windows or `jmeter` on macOS/Linux).
3. Go to **File → Open** and choose `jmeter/JSONPlaceholder_Load_Test.jmx`.
4. Click the green **Start** button to execute the load test.
5. Open **View Results Tree** and **Summary Report** to inspect results and capture screenshots for submission.

### How to Run in JMeter (Non-GUI CLI Mode — generates HTML Dashboard Report)

```bash
jmeter -n \
  -t jmeter/JSONPlaceholder_Load_Test.jmx \
  -l jmeter/reports/results.jtl \
  -e -o jmeter/reports/html-report
```

Open `jmeter/reports/html-report/index.html` in a browser to view the full performance dashboard.

### Metrics to Analyze (Submission Checklist)

After running the test plan, capture screenshots of **View Results Tree** and **Summary Report** (or commit `jmeter/reports/html-report/`) and record the observed values below:

| Sampler | Samples | Average (ms) | Min (ms) | Max (ms) | Error % | Throughput (req/s) |
|---|---|---|---|---|---|---|
| GET All Posts | _fill after run_ | — | — | — | — | — |
| GET Single Post | _fill after run_ | — | — | — | — | — |
| POST Create Post | _fill after run_ | — | — | — | — | — |
| PUT Update Post | _fill after run_ | — | — | — | — | — |
| DELETE Post | _fill after run_ | — | — | — | — | — |
| **TOTAL** | **250** | — | — | — | — | — |
