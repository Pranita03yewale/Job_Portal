// Connect to WebSocket for Real-Time Updates
function connectWebSocket() {
    let socket = new SockJS("http://localhost:8080/ws");
    let stompClient = Stomp.over(socket);

    stompClient.connect({}, function () {
        stompClient.subscribe("/jobs/recommended", function (message) {
            let job = JSON.parse(message.body);
            displayJob(job); // Show new job dynamically
        });
    });
}

// Fetch Initial Recommended Jobs from Backend API
async function fetchRecommendedJobs() {
    try {
        let response = await fetch("http://localhost:8080/api/jobs/recommended");
        let jobs = await response.json();
        jobs.forEach(displayJob);
    } catch (error) {
        console.error("Error fetching recommended jobs:", error);
    }
}

// Function to Display Jobs in "Recommended Jobs" Section
function displayJob(job) {
    let jobList = document.getElementById("recommended-jobs");
    let jobCard = document.createElement("div");
    jobCard.classList.add("job-card");
    jobCard.innerHTML = `
        <h3>${job.title}</h3>
        <p><strong>Company:</strong> ${job.company}</p>
        <p><strong>Location:</strong> ${job.location}</p>
        <button class="apply-button" onclick="applyJob('${job.link}')">Apply Now</button>
    `;
    jobList.appendChild(jobCard);
}

// Redirect to Job Application Page
function applyJob(link) { 
    alert("Redirecting to job application...");
    window.location.href = link;
}

// Load Initial Recommended Jobs & Enable Real-Time Updates
document.addEventListener("DOMContentLoaded", fetchRecommendedJobs);
connectWebSocket();
