import { useEffect, useState } from "react";

export default function TaskList({ endpoint, title }) {
  const [tasks, setTasks] = useState([]);

  const fetchTasks = async () => {
    const res = await fetch(`http://localhost:8080${endpoint}`);
    const data = await res.json();
    setTasks(data);
  };

  const markComplete = async (id) => {
    await fetch(`http://localhost:8080/tasks/${id}/complete`, { method: "PUT" });
    fetchTasks();
  };

  useEffect(() => { fetchTasks(); }, [endpoint]);

  return (
    <div>
      <h3>{title}</h3>
      <ul>
        {tasks.map((task) => (
          <li key={task.id}>
            <span style={{ textDecoration: task.completed ? "line-through" : "none" }}>
              {task.title} - {task.description}
            </span>
            {!task.completed && (
              <button onClick={() => markComplete(task.id)}>Done</button>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
}
