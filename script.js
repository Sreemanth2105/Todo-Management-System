window.onload = function () {

    loadTasks();
};

function addTask() {

    let taskInput =
        document.getElementById("taskInput");

    let task =
        taskInput.value;

    if(task === "") {

        alert("Enter Task!");

        return;
    }

    createTask(task);

    saveTask(task);

    showNotification(task);

    taskInput.value = "";
}

function createTask(task) {

    let li =
        document.createElement("li");

    li.innerHTML = `

        <span>${task}</span>

        <div>

            <button class="complete-btn"
                    onclick="completeTask(this)">

                Complete
            </button>

            <button class="delete-btn"
                    onclick="deleteTask(this)">

                Delete
            </button>

        </div>
    `;

    document.getElementById("taskList")
        .appendChild(li);
}

function deleteTask(button) {

    button.parentElement.parentElement.remove();

    updateLocalStorage();
}

function completeTask(button) {

    button.parentElement.parentElement
          .classList.toggle("completed");
}

function saveTask(task) {

    let tasks =
        JSON.parse(localStorage.getItem("tasks"))
        || [];

    tasks.push(task);

    localStorage.setItem(
        "tasks",
        JSON.stringify(tasks)
    );
}

function loadTasks() {

    let tasks =
        JSON.parse(localStorage.getItem("tasks"))
        || [];

    tasks.forEach(task => {

        createTask(task);
    });
}

function updateLocalStorage() {

    let taskElements =
        document.querySelectorAll("li");

    let tasks = [];

    taskElements.forEach(li => {

        tasks.push(
            li.querySelector("span").textContent
        );
    });

    localStorage.setItem(
        "tasks",
        JSON.stringify(tasks)
    );
}

function showNotification(task) {

    if(Notification.permission === "granted") {

        new Notification(
            "Task Added",
            {
                body: task
            }
        );
    }
}

Notification.requestPermission();