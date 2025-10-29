package com.question.gpt;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CodingQuestion {
	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(new Employee(101, "Rohit", "HR", 45000, 28, "Pune", "Executive", 4),
				new Employee(104, "Aman", "IT", 90000, 32, "Mumbai", "Developer", 8),
				new Employee(111, "Sakshi", "Finance", 60000, 26, "Delhi", "Analyst", 3),
				new Employee(103, "Neha", "IT", 95000, 29, "Pune", "Developer", 6),
				new Employee(105, "Manoj", "HR", 40000, 35, "Delhi", "Manager", 10),
				new Employee(108, "Kiran", "Admin", 35000, 30, "Bangalore", "Assistant", 5),
				new Employee(109, "Jay", "IT", 85000, 27, "Chennai", "Developer", 5),
				new Employee(108, "Deepa", "Finance", 70000, 31, "Mumbai", "Senior Analyst", 7),
				new Employee(120, "Sneha", "IT", 75000, 25, "Pune", "Tester", 3),
				new Employee(110, "Rahul", "Admin", 37000, 29, "Delhi", "Coordinator", 4));
		
		
		System.out.println("Q 01 ->How do you sort a list of employees by salary using streams//asc//dsc"); 
		//Print only here you not store in anylist
		list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).toList().forEach(System.out::println);
		//Store sorted result for later use
		System.out.println("Store sorted result for later use");
		List<Employee> sortedList = list.stream()
			    .sorted(Comparator.comparingDouble(Employee::getSalary))
			    .toList();

			sortedList.forEach(System.out::println);

		System.out.println("by lambda");
		list.stream().sorted((s1,s2)->Double.compare(s1.getSalary(),s2.getSalary())).toList().forEach(System.out::println);
		System.out.println("desc");
		list.stream()
	    .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
	    .forEach(System.out::println);
		System.out.println("f you want to store the sorted result (not just print)");
		List<Employee> sortedDesc = list.stream()
			    .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
			    .toList();

			sortedDesc.forEach(System.out::println);
		
		//Just print/process items once	✅ .forEach() directly
		//Store or reuse the sorted data	✅ .toList() then operate on it
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q 2-> How to sort employees by multiple fields (e.g., Salary → Name → ID)?");
		list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)
				.thenComparing(Employee::getName)
				.thenComparingInt(Employee::getId)).forEach(System.out::println);
		System.out.println("------------------------------------------------------------------------------------");
		System.out.println("Q 3->How do you get only the names of all employees sorted alphabetically?");
		List<String> sortByNameAlp=list.stream().sorted(Comparator.comparing(Employee::getName))
				.map(x->x.getName()).toList();
		System.out.println(sortByNameAlp);
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q4 How to collect sorted employees into a new list without modifying the original list?");
	
           List<Employee> sortedEmp=list.stream().sorted(Comparator.comparing(Employee::getName))
        .map(x->new Employee(x.getId(),x.getName(),x.getDepartment(),x.getSalary(),x.getAge(),
		x.getCity(),x.getDesignation(),x.getExperience())).toList();
           System.out.println(sortedEmp);
		/*
		 * 🧩 Step 3: .map(x -> new Employee(...)) This is the key part 🔑 map()
		 * transforms each element of the stream. For each x (which is an original
		 * Employee reference), you call the Employee constructor and create a new
		 * Employee object. So effectively: emp3 (old) → new Employee(emp3 data) emp1
		 * (old) → new Employee(emp1 data) emp4 (old) → new Employee(emp4 data) emp2
		 * (old) → new Employee(emp2 data) Each iteration creates a brand-new object in
		 * memory with the same data.
		 */
       	System.out.println("---------------------------------------------------------------------------------");
       	System.out.println("Q 5->How do you find the top 3 highest-paid employees using streams?");
       	list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3).forEach(System.out::println);
       	//If you want to store them in a list (instead of just printing):
     	System.out.println("//If you want to store them in a list (instead of just printing)");
		List<Employee> top3 = list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(3)
				.toList();
		top3.forEach(System.out::println);
		
		System.out.println("---------------------------------------------------------------------------------");
       	System.out.println("Q 6->Filter employees with salary > 60,000 and sort by name?");
       	list.stream().filter(x->x.getSalary()>60000).sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
       	
       	System.out.println("---------------------------------------------------------------------------------");
       	System.out.println("Q 7->Find employees older than 30 and sort by experience (descending)");
       	List<Employee> filterByAgeAndExc=list.stream().filter(x->x.getAge()>30).sorted(Comparator.comparingInt(Employee::getExperience)).toList();
       	System.out.println(filterByAgeAndExc);
       	
       	System.out.println("---------------------------------------------------------------------------------");
       	System.out.println("Q 8->Get names of employees from ‘IT’ department, sorted by salary.");
       	List<String> empName=list.stream().filter(d->d.getDepartment().startsWith("IT"))
       	.sorted(Comparator.comparingDouble(Employee::getSalary)).map(Employee::getName).toList();
       	System.out.println(empName);
       	//map(Employee::getDepartment) converts each Employee into a String (the department name).
        // 	After that, your stream is now a Stream<String>, not Stream<Employee> anymore.

		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q 9->Filter employees whose city is “Pune” and sort by age..");
		list.stream().filter(x -> x.getCity().contains("Pune")).sorted(Comparator.comparingInt(Employee::getAge))
				.forEach(System.out::println);
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q10 -> Find unique cities where employees work (distinct operation)");
		List<String> uniqueCities = list.stream()
		        .map(Employee::getCity)     // extract city names
		        .distinct()                 // remove duplicates
		        .toList();
		System.out.println(uniqueCities);

		
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q 11 Find the employee with the highest salary (max)");
		// Using Stream.max() best way
		Optional<Employee> maxSalary = list.stream().max(Comparator.comparingDouble(Employee::getSalary));
		maxSalary.ifPresent(e -> System.out.println("Highest Salary: " + e.getName() + " - " + e.getSalary()));
        //other ways Using Collectors.maxBy():
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q12 Find the employee with the lowest salary (min).");
		Optional<Employee> minSalary=list.stream().min(Comparator.comparingDouble(Employee::getSalary));
		minSalary.ifPresent(x->System.out.println("Highest Salary: " + x.getName() + " - " + x.getSalary()));
		
		/*
		 *  Intermediate Transforms->
		 * the stream; returns another Stream (lazy — not executed immediately).
		 * filter(), map(), distinct(), sorted(), limit()
		 
		 *  Terminal ->Ends the
		 * stream pipeline; triggers execution. collect(), toList(), forEach(), count(),
		 * max() Non-stream result (e.g., List, Optional, etc.)
		 * 
		 */
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println("Q13.	Calculate the average salary of all employees.");
		Double avgSalary=list.stream().collect(Collectors.averagingDouble(Employee::getSalary));
		System.out.println(avgSalary);
		/*Using mapToDouble().average():
		 * 🔹 2️⃣ .mapToDouble(Employee::getSalary)
		 * mapToDouble() is a specialized mapping method for numeric data.
		 * Converts (maps) each Employee object to a primitive double (salary here).
		 * So now the stream type changes:
		 * Stream<Employee> → DoubleStream 
		 * ✅ Benefit: Primitive streams (IntStream, LongStream, DoubleStream) are
		 * memory-efficient and have numeric methods like:
		 * .sum()
		 * .average() 
		 * .min()
		 * .max()
		 * .summaryStatistics()
		 * 
		 */
			OptionalDouble avg = list.stream()
			        .mapToDouble(Employee::getSalary)
			        .average();
			avg.ifPresent(System.out::println);
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q14.Count how many employees are in each department (groupingBy).");
			
			Map<String, Long> groupingBy	=list.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
			groupingBy.forEach((k,v)-> System.out.println(k+"----"+v));
			
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q13.	Calculate the average salary of all employees.");
			
			
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q13.	Calculate the average salary of all employees.");
			
			
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q13.	Calculate the average salary of all employees.");
			
			
			
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q13.	Calculate the average salary of all employees.");
			
			
			
			System.out.println("---------------------------------------------------------------------------------");
			System.out.println("Q13.	Calculate the average salary of all employees.");
   	
	}

}
class Employee {
	private int id;
	private String name;
	private String department;
	private double salary;
	private int age;
	private String city;
	private String designation;
	private int experience; // in years

	public Employee(int id, String name, String department, double salary, int age, String city, String designation,
			int experience) {
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.age = age;
		this.city = city;
		this.designation = designation;
		this.experience = experience;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public int getAge() {
		return age;
	}

	public String getCity() {
		return city;
	}

	public String getDesignation() {
		return designation;
	}

	public int getExperience() {
		return experience;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + department + " | " + salary + " | " + age + " | " + city + " | "
				+ designation + " | " + experience + " yrs";
	}
}

/*💼 Top Stream API Interview Questions (2–3 Years Experience)
✅ Basic Stream Operations
1.	How do you sort a list of employees by salary using streams?
2.	How to sort employees by multiple fields (e.g., Salary → Name → ID)?
3.	How do you get only the names of all employees sorted alphabetically?
4.	How to collect sorted employees into a new list without modifying the original list?
5.	How do you find the top 3 highest-paid employees using streams?
________________________________________
✅ Filtering + Sorting + Mapping
6.	Filter employees with salary > 60,000 and sort by name.
7.	Find employees older than 30 and sort by experience (descending).
8.	Get names of employees from ‘IT’ department, sorted by salary.
9.	Filter employees whose city is “Pune” and sort by age.
10.	Find unique cities where employees work (distinct operation).
________________________________________
✅ Aggregation / Reduction
11.	Find the employee with the highest salary (max).
12.	Find the employee with the lowest salary (min).
13.	Calculate the average salary of all employees.
14.	Count how many employees are in each department (groupingBy).
15.	Find total salary spent per department.
________________________________________
✅ Advanced / Multi-step Stream Logic
16.	Get the second highest salary using Stream API.
17.	Find all employees whose names start with ‘S’, sorted by name.
18.	Group employees by department and sort each group by salary.
19.	Convert employee list into a Map<Department, List<Employee>> using streams.
20.	Find the oldest employee in the “IT” department.
________________________________________
✅ Mapping & Collecting
21.	Extract list of all employee names (List<String>).
22.	Extract list of employee IDs who earn more than 80,000.
23.	Create a comma-separated string of all employee names.
24.	Find unique designations of all employees.
25.	Sort employees by experience, then map to (name + experience) string list.
________________________________________
✅ Distinct, Limit, Skip, AnyMatch, AllMatch
26.	Find if any employee earns more than 1 lakh.
27.	Check if all employees are older than 20 years.
28.	List first 5 employees sorted by salary.
29.	Skip first 3 employees after sorting by ID.
30.	Get distinct departments from the employee list.
________________________________________
✅ Real-world Stream Practice Questions
31.	Find the average salary of employees per city.
32.	Find employees grouped by designation and count them.
33.	Find youngest employee in each department.
34.	Find top 2 most experienced employees in IT department.
35.	Generate a Map<Name, Salary> for employees with salary > 50,000.
________________________________________
🥇 Top 10 Must-Know (Very High Frequency)
These are asked in almost every interview -
1.	✅ Sort employees by salary using streams.
2.	✅ Sort employees by multiple fields — Salary → Name.
3.	✅ Find the employee with the highest salary.
4.	✅ Find the employee with the lowest salary.
5.	✅ Calculate the average salary of all employees.
6.	✅ Filter employees with salary > 60,000 and sort by name.
7.	✅ Get names of all employees (List<String>).
8.	✅ Count employees in each department (groupingBy).
9.	✅ Get the top 3 highest-paid employees.
10.	✅ Find distinct departments from the employee list.
________________________________________
🥈 Next 10 — Medium Frequency (Asked Often in Round 2 / Technical Test)
These test slightly advanced Stream usage (map, flatMap, groupingBy, etc.)
11.	🔹 Find employees older than 30 and sort by experience (descending).
12.	🔹 Find all employees whose names start with ‘S’, sorted by name.
13.	🔹 Get unique cities where employees work.
14.	🔹 Find the second highest salary using streams.
15.	🔹 Convert list → Map<Department, List<Employee>> using Collectors.groupingBy.
16.	🔹 Find the oldest employee in “IT” department.
17.	🔹 Find total salary per department.
18.	🔹 Create comma-separated string of all employee names.
19.	🔹 Check if any employee earns more than 1 lakh.
20.	🔹 Check if all employees are older than 25.
________________________________________
🥉 Good-to-Know (Occasionally Asked, Often in Written Tests / Coding Round)
These help you stand out and handle real-world scenarios.
21.	💡 Group employees by designation and count them.
22.	💡 Find youngest employee in each department.
23.	💡 Find average salary per city.
24.	💡 Sort employees by experience, then map to name + experience.
25.	💡 Find top 2 most experienced employees in “IT” department.
________________________________________
💬 Bonus (Trick / Conceptual)
26.	⚡ Difference between map() and flatMap() in streams?
27.	⚡ Difference between findFirst() and findAny()?
28.	⚡ Why are streams lazy in Java 8?
29.	⚡ Difference between parallelStream() and stream()?
30.	⚡ What happens if you reuse a stream after a terminal operation?


*/