document.addEventListener("DOMContentLoaded", function () {
    let editButton = document.getElementById("editProfileBtn");
    let saveButton = document.getElementById("saveProfileBtn");

    editButton.addEventListener("click", function () {
        toggleEditMode(true);
    });

    saveButton.addEventListener("click", function () {
        saveProfile();
    });

    loadSkills();
});

function toggleEditMode(enable) {
    document.getElementById("email").disabled = !enable;
    document.getElementById("location").disabled = !enable;
    document.getElementById("about").disabled = !enable;

    document.getElementById("editProfileBtn").style.display = enable ? "none" : "inline-block";
    document.getElementById("saveProfileBtn").style.display = enable ? "inline-block" : "none";
}

function saveProfile() {
    let profileData = {
        email: document.getElementById("email").value,
        location: document.getElementById("location").value,
        about: document.getElementById("about").value
    };

    fetch("/profile/update", {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(profileData)
    })
    .then(response => response.json())
    .then(data => {
        alert("Profile updated successfully!");
        toggleEditMode(false);
    })
    .catch(error => console.error("Error updating profile:", error));
}

// Skills List (Predefined)
//const predefinedSkills = ["Java", "Python", "JavaScript", "SQL", "Spring Boot", "React"];

function loadSkills() {
    let skillsContainer = document.getElementById("skills-list");
    predefinedSkills.forEach(skill => {
        let skillChip = document.createElement("div");
        skillChip.className = "skill-chip";
        skillChip.textContent = skill;
        skillChip.onclick = () => addSkill(skill);
        skillsContainer.appendChild(skillChip);
    });
}

function addSkill(skill) {
    let skillsList = document.getElementById("skills-list");
    let newSkill = document.createElement("div");
    newSkill.className = "skill-chip";
    newSkill.textContent = skill;
    skillsList.appendChild(newSkill);
}

function addCustomSkill() {
    let newSkillInput = document.getElementById("custom-skill");
    let skill = newSkillInput.value.trim();
    if (skill !== "") {
        addSkill(skill);
        newSkillInput.value = "";
    }
}

// Add Certification
function addCertification() {
    let certInput = document.getElementById("new-cert");
    let certText = certInput.value.trim();
    if (certText !== "") {
        let certList = document.getElementById("certifications-list");
        let newCert = document.createElement("li");
        newCert.textContent = certText;
        certList.appendChild(newCert);
        certInput.value = "";
    }
}


function saveProfile() {
    let profileData = {
        email: document.getElementById("email").value,
        location: document.getElementById("location").value,
        about: document.getElementById("about").value,
        skills: Array.from(document.querySelectorAll(".skill-chip")).map(s => s.textContent),
        certifications: Array.from(document.querySelectorAll("#certifications-list li")).map(li => li.textContent)
    };

    fetch("/profile/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(profileData)
    })
    .then(response => response.json())
    .then(data => {
        alert("Profile saved successfully!");
    })
    .catch(error => console.error("Error saving profile:", error));
}