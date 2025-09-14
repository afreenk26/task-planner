import { useState } from "react";
import TaskForm from "./components/TaskForm";
import TaskList from "./components/TaskList";

function App() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div style={{ padding: "20px" }}>
      <h1>Task Planner</h1>
      <TaskForm onTaskAdded={() => setRefresh(!refresh)} />

      <div style={{ display: "flex", gap: "40px" }}>
        <TaskList key={refresh + "all"} endpoint="/tasks" title="All Tasks" />
        <TaskList key={refresh + "incomplete"} endpoint="/tasks/incomplete" title="Incomplete Tasks" />
        <TaskList key={refresh + "completed"} endpoint="/tasks/completed" title="Completed Tasks" />
      </div>
    </div>
  );
}

export default App;
