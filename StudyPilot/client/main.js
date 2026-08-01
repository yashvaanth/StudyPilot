let tasks = JSON.parse(localStorage.getItem("studyTasks")) || [];

document.getElementById("taskForm").addEventListener("submit", function (event) {

    event.preventDefault();

    const subject = document.getElementById("subject").value.trim();
    const topic = document.getElementById("topic").value.trim();
    const examDate = document.getElementById("examDate").value;
    const difficulty = Number(document.getElementById("difficulty").value);
    const progress = Number(document.getElementById("progress").value);
    const studyTime = Number(document.getElementById("studyTime").value);

    const task = {
        id: Date.now(),
        subject,
        topic,
        examDate,
        difficulty,
        progress,
        studyTime
    };

    tasks.push(task);

    localStorage.setItem("studyTasks", JSON.stringify(tasks));

    alert("Study task added successfully!");

    document.getElementById("taskForm").reset();

    generatePlan();
});


function calculatePriority(task) {

    const today = new Date();
    const exam = new Date(task.examDate);

    const difference = exam - today;

    const daysLeft = Math.max(
        1,
        Math.ceil(difference / (1000 * 60 * 60 * 24))
    );

    const urgency = 30 / daysLeft;
    const difficultyScore = task.difficulty * 2;
    const remaining = (100 - task.progress) / 10;

    return urgency + difficultyScore + remaining;
}


function generatePlan() {

    const planStatus = document.getElementById("planStatus");
    const studyPlan = document.getElementById("studyPlan");

    if (tasks.length === 0) {

        planStatus.textContent = "No study tasks yet";
        studyPlan.innerHTML = "";

        return;
    }

    tasks.sort(function (a, b) {

        return calculatePriority(b) - calculatePriority(a);

    });

    studyPlan.innerHTML = "";

    tasks.forEach(function (task, index) {

        let priority;
        let priorityClass;

        if (index === 0) {

            priority = "HIGH";
            priorityClass = "high";

        } else if (index === 1) {

            priority = "MEDIUM";
            priorityClass = "medium";

        } else {

            priority = "LOW";
            priorityClass = "low";
        }

        const div = document.createElement("div");

        div.className = `task ${priorityClass}`;

        div.innerHTML = `
            <div class="priority">${priority}</div>

            <div class="task-info">
                <h3>${task.subject}</h3>
                <p>${task.topic}</p>
            </div>

            <div class="duration">
                ${task.studyTime} min
            </div>
        `;

        studyPlan.appendChild(div);
    });

    planStatus.textContent = "Plan Generated";
}


// Load saved tasks when the page opens
generatePlan();