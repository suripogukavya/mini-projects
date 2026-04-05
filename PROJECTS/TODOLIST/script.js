let tasks = JSON.parse(localStorage.getItem("tasks")) || [];

function showTasks(){
  let list = document.getElementById("taskList");
  list.innerHTML = "";

  tasks.forEach((task, index)=>{
    let li = document.createElement("li");

    li.innerHTML = `
      <span onclick="toggleTask(${index})" class="${task.done ? 'completed' : ''}">
        ${task.text}
      </span>
      <button class="delete" onclick="deleteTask(${index})">X</button>
    `;

    list.appendChild(li);
  });
}

function addTask(){
  let input = document.getElementById("taskInput");

  if(input.value === "") return;

  tasks.push({text: input.value, done:false});
  input.value = "";

  localStorage.setItem("tasks", JSON.stringify(tasks));
  showTasks();
}

function deleteTask(index){
  tasks.splice(index,1);
  localStorage.setItem("tasks", JSON.stringify(tasks));
  showTasks();
}

function toggleTask(index){
  tasks[index].done = !tasks[index].done;
  localStorage.setItem("tasks", JSON.stringify(tasks));
  showTasks();
}

showTasks();