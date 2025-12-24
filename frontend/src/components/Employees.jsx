import {useState, useEffect} from "react";

function Employee(){
    const [employees, setemployees] = useState([]);
    const [filter, setFilter] = useState("");

    const filterEmployees = filter ? employees.filter(employee => employee.email.includes(filter)) 
                            : employees;
    

    useEffect(
        () => {
            fetch("http://localhost:8080/employee")
            .then(res => res.json())
            .then(data => setemployees(data))
        }
    , [])

    return (
        <div>
            <h1>LIST EMPLOYEES</h1>
            <input type="text" value={filter} onChange={e => setFilter(e.target.value)}/>
            <ul>
                {
                filterEmployees.map(
                    employee => (
                    <li key={employee.id}>{employee.firstName} - {employee.lastName} - {employee.email}</li>
                ))
                }
            
            </ul>
        
            
        </div>
    )
}
export default Employee;