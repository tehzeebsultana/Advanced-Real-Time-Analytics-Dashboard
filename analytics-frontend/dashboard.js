
import React, { useEffect, useState } from "react";

function Dashboard(){
  const [metrics,setMetrics] = useState([]);

  useEffect(()=>{
    const interval=setInterval(()=>{
      setMetrics(prev=>[...prev,Math.random()*100]);
    },1000);

    return ()=>clearInterval(interval);
  },[]);

  return (
    <div>
      <h2>Real-time Analytics Dashboard</h2>
      <ul>
        {metrics.map((m,i)=>(<li key={i}>{m.toFixed(2)}</li>))}
      </ul>
    </div>
  )
}

export default Dashboard;
