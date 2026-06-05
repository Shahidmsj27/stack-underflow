package com.stackunderflow.service;

import com.stackunderflow.model.Question;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    private final List<Question> questions = new ArrayList<>();

    @PostConstruct
    void init() {
        // ── DSA (12) ──
        questions.add(new Question("d1", "dsa",
            "What is the time complexity of binary search on a sorted array?",
            List.of("O(n)", "O(log n)", "O(n log n)", "O(n\u00b2)"), 1,
            "Binary search repeatedly divides the search space in half, giving O(log n) time."));

        questions.add(new Question("d2", "dsa",
            "Which data structure operates on a Last-In-First-Out (LIFO) principle?",
            List.of("Queue", "Stack", "Heap", "Hash Table"), 1,
            "A stack follows LIFO \u2014 the last element pushed is the first popped."));

        questions.add(new Question("d3", "dsa",
            "What is the worst-case time complexity of quicksort?",
            List.of("O(n log n)", "O(n)", "O(n\u00b2)", "O(log n)"), 2,
            "Quicksort has O(n\u00b2) worst case (e.g., already sorted array with poor pivot choice), but average is O(n log n)."));

        questions.add(new Question("d4", "dsa",
            "What is the time complexity of inserting an element at the beginning of a linked list?",
            List.of("O(1)", "O(log n)", "O(n)", "O(n log n)"), 0,
            "Inserting at the head of a linked list is O(1) \u2014 just update the head pointer."));

        questions.add(new Question("d5", "dsa",
            "Which data structure is best for implementing a priority queue?",
            List.of("Stack", "Binary Heap", "Linked List", "Hash Table"), 1,
            "A binary heap provides O(log n) insertion and O(log n) removal of the min/max element."));

        questions.add(new Question("d6", "dsa",
            "What is the space complexity of a depth-first search on a graph with V vertices and E edges?",
            List.of("O(V)", "O(E)", "O(V + E)", "O(V \u00d7 E)"), 0,
            "DFS uses O(V) space in the worst case for the recursion stack or explicit stack."));

        questions.add(new Question("d7", "dsa",
            "Which traversal visits a binary tree's nodes in sorted order?",
            List.of("Pre-order", "Post-order", "In-order", "Level-order"), 2,
            "In-order traversal (left, root, right) of a BST visits nodes in ascending order."));

        questions.add(new Question("d8", "dsa",
            "What is the amortized time complexity of a hash table insertion with good hash function?",
            List.of("O(1)", "O(log n)", "O(n)", "O(n\u00b2)"), 0,
            "With a good hash function and load factor, hash table operations average O(1)."));

        questions.add(new Question("d9", "dsa",
            "Which algorithm finds the shortest path in an unweighted graph?",
            List.of("Dijkstra's", "Kruskal's", "BFS", "DFS"), 2,
            "BFS explores level by level, guaranteeing the shortest path in an unweighted graph."));

        questions.add(new Question("d10", "dsa",
            "What is the time complexity of merging two sorted arrays of sizes n and m?",
            List.of("O(n + m)", "O(n log m)", "O(n \u00d7 m)", "O(log n + log m)"), 0,
            "Merging takes linear time proportional to the total number of elements."));

        questions.add(new Question("d11", "dsa",
            "Which data structure would you use to implement an LRU cache?",
            List.of("Array", "HashMap + Doubly Linked List", "Binary Tree", "Priority Queue"), 1,
            "A HashMap gives O(1) lookups and a doubly linked list enables O(1) eviction of the least recently used item."));

        questions.add(new Question("d12", "dsa",
            "What is a topological ordering of a directed graph?",
            List.of("An order where every edge goes from later to earlier",
                    "An order where every edge goes from earlier to later",
                    "A sorted list of vertex degrees",
                    "An order minimizing total edge weight"), 1,
            "Topological ordering ensures for every directed edge u \u2192 v, u appears before v."));

        // ── OS (12) ──
        questions.add(new Question("o1", "os",
            "What is a deadlock in operating systems?",
            List.of("A process that never terminates",
                    "Two or more processes waiting indefinitely for resources held by each other",
                    "A crash caused by insufficient memory",
                    "A race condition in thread scheduling"), 1,
            "Deadlock occurs when each process in a set holds a resource and waits for another resource held by another process."));

        questions.add(new Question("o2", "os",
            "Which scheduling algorithm gives the shortest job the highest priority?",
            List.of("Round Robin", "First-Come-First-Serve", "Shortest Job First", "Priority Scheduling"), 2,
            "SJF selects the process with the smallest execution time next."));

        questions.add(new Question("o3", "os",
            "What is a page fault?",
            List.of("An error in the page table",
                    "When a program accesses a page not currently in physical memory",
                    "A crash caused by invalid memory access",
                    "When the TLB overflows"), 1,
            "A page fault occurs when a referenced page is not in physical memory and must be loaded from disk."));

        questions.add(new Question("o4", "os",
            "Which of the following is NOT a necessary condition for deadlock?",
            List.of("Mutual exclusion", "Hold and wait", "No preemption", "Starvation"), 3,
            "The four necessary conditions are: mutual exclusion, hold and wait, no preemption, and circular wait."));

        questions.add(new Question("o5", "os",
            "What is the purpose of a system call?",
            List.of("To call a function within the same program",
                    "To request a service from the operating system kernel",
                    "To synchronize threads",
                    "To allocate memory on the heap"), 1,
            "System calls provide the interface between a user process and the operating system kernel."));

        questions.add(new Question("o6", "os",
            "What is virtual memory?",
            List.of("Memory that exists only on the GPU",
                    "A technique that uses disk space to simulate additional physical memory",
                    "A type of RAM that is faster than DDR",
                    "Memory shared between processes"), 1,
            "Virtual memory abstracts physical memory and uses disk as backing store to run programs larger than physical RAM."));

        questions.add(new Question("o7", "os",
            "Which page replacement algorithm suffers from Belady's anomaly?",
            List.of("LRU", "Optimal", "FIFO", "Clock"), 2,
            "FIFO can exhibit Belady's anomaly \u2014 increasing the number of frames can increase page faults."));

        questions.add(new Question("o8", "os",
            "What is a race condition?",
            List.of("A condition where two processes compete for CPU time",
                    "When the outcome of a program depends on the order of execution of concurrent threads",
                    "A deadlock between two threads",
                    "An error in a race car simulation"), 1,
            "A race condition occurs when multiple threads access shared data without proper synchronization."));

        questions.add(new Question("o9", "os",
            "What is the difference between a process and a thread?",
            List.of("Threads share memory, processes have separate memory spaces",
                    "Processes are faster than threads",
                    "Threads cannot be scheduled independently",
                    "There is no difference"), 0,
            "Threads share the same address space within a process, while each process has its own separate memory space."));

        questions.add(new Question("o10", "os",
            "What is thrashing?",
            List.of("A dance performed by the OS",
                    "Excessive paging caused by too many active processes",
                    "A type of deadlock",
                    "When a process terminates unexpectedly"), 1,
            "Thrashing occurs when the system spends more time paging than executing, due to insufficient memory for active processes."));

        questions.add(new Question("o11", "os",
            "What is the role of the TLB (Translation Lookaside Buffer)?",
            List.of("It stores frequently used files",
                    "It caches recent virtual-to-physical address translations",
                    "It buffers network packets",
                    "It manages thread scheduling"), 1,
            "The TLB is a hardware cache that accelerates virtual address translation by caching recent page table entries."));

        questions.add(new Question("o12", "os",
            "Which of the following is a preemptive scheduling algorithm?",
            List.of("FCFS", "SJF (non-preemptive)", "Round Robin", "Multilevel Queue (non-preemptive)"), 2,
            "Round Robin is preemptive \u2014 each process gets a fixed time slice before being forcibly context-switched."));

        // ── Networks (10) ──
        questions.add(new Question("n1", "networks",
            "Which protocol resolves domain names to IP addresses?",
            List.of("HTTP", "TCP", "DNS", "DHCP"), 2,
            "The Domain Name System (DNS) translates human-readable domain names into IP addresses."));

        questions.add(new Question("n2", "networks",
            "What layer of the OSI model does TCP operate at?",
            List.of("Physical", "Network", "Transport", "Application"), 2,
            "TCP is a transport-layer protocol responsible for reliable data delivery between hosts."));

        questions.add(new Question("n3", "networks",
            "What is the difference between TCP and UDP?",
            List.of("TCP is faster than UDP",
                    "TCP is connection-oriented and reliable; UDP is connectionless and faster",
                    "UDP guarantees delivery; TCP does not",
                    "TCP is only used for streaming; UDP is only used for web"), 1,
            "TCP provides reliable, ordered delivery with error checking; UDP is lightweight and best-effort."));

        questions.add(new Question("n4", "networks",
            "What does HTTP status code 404 mean?",
            List.of("Internal Server Error", "Forbidden", "Not Found", "Unauthorized"), 2,
            "HTTP 404 indicates the requested resource could not be found on the server."));

        questions.add(new Question("n5", "networks",
            "What is a subnet mask used for?",
            List.of("Encrypting network traffic",
                    "Determining which part of an IP address is the network and which is the host",
                    "Assigning IP addresses to devices",
                    "Routing packets between networks"), 1,
            "A subnet mask separates an IP address into network and host portions for routing."));

        questions.add(new Question("n6", "networks",
            "Which protocol is used for sending email?",
            List.of("FTP", "SMTP", "HTTP", "SNMP"), 1,
            "SMTP (Simple Mail Transfer Protocol) is used to send and relay outgoing email."));

        questions.add(new Question("n7", "networks",
            "What is the purpose of a firewall?",
            List.of("To speed up network connections",
                    "To monitor and control incoming and outgoing network traffic",
                    "To assign IP addresses to devices",
                    "To translate domain names to IP addresses"), 1,
            "A firewall enforces security rules to filter traffic based on IP, port, or protocol."));

        questions.add(new Question("n8", "networks",
            "What is the maximum number of IP addresses in a /24 IPv4 subnet?",
            List.of("24", "128", "254", "256"), 2,
            "A /24 subnet has 256 total addresses, with 254 usable host addresses (minus network and broadcast)."));

        questions.add(new Question("n9", "networks",
            "What is a MAC address?",
            List.of("A unique identifier assigned to a network interface card",
                    "An IP address assigned by DHCP",
                    "A type of network protocol",
                    "An encryption key for Wi-Fi"), 0,
            "A MAC (Media Access Control) address is a hardware identifier burned into a NIC at manufacturing time."));

        questions.add(new Question("n10", "networks",
            "Which protocol is used to automatically assign IP addresses on a network?",
            List.of("DNS", "HTTP", "DHCP", "ARP"), 2,
            "DHCP (Dynamic Host Configuration Protocol) automatically assigns IP addresses and network configuration."));

        // ── Databases (8) ──
        questions.add(new Question("db1", "databases",
            "What does SQL stand for?",
            List.of("Structured Query Language", "Simple Query Language",
                    "Standardized Question Language", "Sequential Query Logic"), 0,
            "SQL stands for Structured Query Language, used to manage relational databases."));

        questions.add(new Question("db2", "databases",
            "Which SQL clause is used to filter rows?",
            List.of("HAVING", "WHERE", "FILTER", "MATCH"), 1,
            "The WHERE clause filters rows based on specified conditions."));

        questions.add(new Question("db3", "databases",
            "What is a primary key?",
            List.of("A key used to encrypt the database",
                    "A column that uniquely identifies each row in a table",
                    "A key that links two tables together",
                    "The first column in a table"), 1,
            "A primary key uniquely identifies each row and enforces entity integrity."));

        questions.add(new Question("db4", "databases",
            "What is a foreign key?",
            List.of("A key from another database",
                    "A column that refers to the primary key of another table",
                    "An encrypted column",
                    "A secondary index"), 1,
            "A foreign key establishes a relationship between two tables by referencing the primary key of another table."));

        questions.add(new Question("db5", "databases",
            "Which of the following is a NoSQL database?",
            List.of("PostgreSQL", "MySQL", "MongoDB", "SQLite"), 2,
            "MongoDB is a document-oriented NoSQL database; the others are relational databases."));

        questions.add(new Question("db6", "databases",
            "What does the JOIN clause do in SQL?",
            List.of("It merges two tables into one",
                    "It combines rows from two or more tables based on a related column",
                    "It duplicates rows in a table",
                    "It creates an index"), 1,
            "JOIN combines columns from different tables based on a related column between them."));

        questions.add(new Question("db7", "databases",
            "What is a database index?",
            List.of("A list of all tables in the database",
                    "A data structure that speeds up data retrieval",
                    "A backup of the database",
                    "A type of query"), 1,
            "An index is a data structure (like a B-tree) that speeds up SELECT queries at the cost of slower writes."));

        questions.add(new Question("db8", "databases",
            "What is the difference between DELETE and TRUNCATE?",
            List.of("They are identical",
                    "DELETE removes rows one by one and can use WHERE; TRUNCATE removes all rows at once and cannot use WHERE",
                    "TRUNCATE is slower than DELETE",
                    "DELETE cannot be rolled back"), 1,
            "DELETE is a DML operation that removes rows individually and can be filtered; TRUNCATE is DDL that removes all rows instantly."));

        // ── General (10) ──
        questions.add(new Question("g1", "general",
            "What does CPU stand for?",
            List.of("Central Processing Unit", "Computer Personal Unit",
                    "Central Program Utility", "Core Process Unit"), 0,
            "CPU stands for Central Processing Unit \u2014 the brain of the computer."));

        questions.add(new Question("g2", "general",
            "What is the binary representation of decimal 42?",
            List.of("101010", "110101", "100110", "111000"), 0,
            "42 in binary is 101010 (32 + 8 + 2)."));

        questions.add(new Question("g3", "general",
            "What is a compiler?",
            List.of("A program that runs other programs",
                    "A program that translates source code to machine code all at once",
                    "A program that executes code line by line",
                    "A tool for managing memory"), 1,
            "A compiler translates an entire source program into machine code before execution."));

        questions.add(new Question("g4", "general",
            "What is the difference between HTTP and HTTPS?",
            List.of("HTTPS is faster than HTTP",
                    "HTTPS uses TLS/SSL encryption; HTTP does not",
                    "HTTP uses TCP; HTTPS uses UDP",
                    "There is no difference"), 1,
            "HTTPS adds a layer of TLS/SSL encryption on top of HTTP, providing secure communication."));

        questions.add(new Question("g5", "general",
            "What does RAM stand for?",
            List.of("Read-Only Memory", "Random Access Memory",
                    "Rapid Access Module", "Real-time Memory Allocation"), 1,
            "RAM stands for Random Access Memory \u2014 volatile memory used for temporary data storage."));

        questions.add(new Question("g6", "general",
            "What is the time complexity of accessing an element in an array by index?",
            List.of("O(1)", "O(log n)", "O(n)", "O(n\u00b2)"), 0,
            "Accessing an array element by index is O(1) \u2014 direct memory addressing."));

        questions.add(new Question("g7", "general",
            "What is the purpose of a version control system?",
            List.of("To track changes to files over time",
                    "To compile source code",
                    "To deploy applications",
                    "To monitor system performance"), 0,
            "Version control systems (like Git) track changes, enable collaboration, and maintain history."));

        questions.add(new Question("g8", "general",
            "What is Big O notation used for?",
            List.of("Measuring the physical size of a program",
                    "Describing the performance or complexity of an algorithm",
                    "Calculating the exact runtime of a function",
                    "Determining the number of lines of code"), 1,
            "Big O notation describes how an algorithm's runtime or space grows relative to input size."));

        questions.add(new Question("g9", "general",
            "What is an API?",
            List.of("A type of processor",
                    "A set of rules allowing software components to communicate",
                    "A programming language",
                    "A database management system"), 1,
            "API (Application Programming Interface) defines how different software components should interact."));

        questions.add(new Question("g10", "general",
            "What does the grep command do in Unix?",
            List.of("Lists files in a directory",
                    "Searches text using patterns",
                    "Copies files between directories",
                    "Displays system information"), 1,
            "grep searches input files for lines matching a pattern and prints matching lines."));

        // ── Java (12) ──
        questions.add(new Question("j1", "java",
            "What is the JVM?",
            List.of("A tool for compiling Java code",
                    "A virtual machine that executes Java bytecode",
                    "A library of Java classes",
                    "A development environment"), 1,
            "The Java Virtual Machine (JVM) executes compiled Java bytecode, providing platform independence."));

        questions.add(new Question("j2", "java",
            "What is the difference between JDK and JRE?",
            List.of("JDK includes development tools; JRE only runs Java programs",
                    "JRE is for developers; JDK is for users",
                    "They are the same thing",
                    "JDK runs faster than JRE"), 0,
            "JDK (Java Development Kit) includes compilers and tools for development. JRE (Java Runtime Environment) only runs bytecode."));

        questions.add(new Question("j3", "java",
            "What is the purpose of the final keyword in Java?",
            List.of("Makes a class abstract",
                    "Prevents a class from being subclassed, a method from being overridden, or a variable from being reassigned",
                    "Increases performance",
                    "Marks something for garbage collection"), 1,
            "final on a class prevents inheritance, on a method prevents overriding, on a variable makes it a constant."));

        questions.add(new Question("j4", "java",
            "What is the difference between an abstract class and an interface?",
            List.of("Abstract classes can have constructors; interfaces cannot",
                    "Interfaces can have constructors; abstract classes cannot",
                    "They are identical",
                    "Abstract classes support multiple inheritance"), 0,
            "Abstract classes can have constructors, fields, and both abstract and concrete methods. Interfaces were historically pure contracts; since Java 8 they can have default methods."));

        questions.add(new Question("j5", "java",
            "What is polymorphism in Java?",
            List.of("The ability to write code without classes",
                    "The ability of an object to take many forms through inheritance and interfaces",
                    "The ability to change variable types at runtime",
                    "The ability to compile code faster"), 1,
            "Polymorphism allows a reference of a parent type to hold a child object, enabling dynamic method dispatch at runtime."));

        questions.add(new Question("j6", "java",
            "How does garbage collection work in Java?",
            List.of("The programmer manually frees memory",
                    "The JVM automatically deallocates objects no longer reachable",
                    "Objects are never removed from memory",
                    "Garbage collection happens at compile time"), 1,
            "The GC identifies unreachable objects (no active references) and reclaims their memory automatically. Common collectors: G1, ZGC, Shenandoah."));

        questions.add(new Question("j7", "java",
            "What is a checked exception in Java?",
            List.of("An exception checked by the programmer at runtime",
                    "An exception that must be declared or handled at compile time",
                    "An exception that never occurs",
                    "An exception that only occurs in debug mode"), 1,
            "Checked exceptions (like IOException, SQLException) must be caught or declared with throws. Unchecked exceptions (RuntimeException) do not require handling."));

        questions.add(new Question("j8", "java",
            "What is the Java Memory Model?",
            List.of("A specification for how files are stored on disk",
                    "A specification describing how threads interact through memory and when values become visible",
                    "A tool for measuring memory usage",
                    "A design pattern for memory management"), 1,
            "The JMM defines rules for visibility and ordering of memory operations across threads, including the happens-before relationship."));

        questions.add(new Question("j9", "java",
            "What does the synchronized keyword guarantee?",
            List.of("Faster execution of a method",
                    "Mutual exclusion and visibility across threads",
                    "A method can only be called once",
                    "Automatic parallelization"), 1,
            "synchronized ensures that only one thread executes a block at a time, and that changes are visible to other threads."));

        questions.add(new Question("j10", "java",
            "What are generics in Java?",
            List.of("A way to create generic documentation",
                    "A feature that enables types (classes and methods) to be parameterized",
                    "A library of generic functions",
                    "A replacement for inheritance"), 1,
            "Generics enable compile-time type safety by allowing classes and methods to operate on type parameters (e.g., List<String>)."));

        questions.add(new Question("j11", "java",
            "What is the difference between == and equals() in Java?",
            List.of("== compares references; equals() compares object content (overridable)",
                    "Both compare references",
                    "Both compare content",
                    "== is for primitives only"), 0,
            "== checks reference equality (same object). equals() is a method that can be overridden to compare logical equality (content)."));

        questions.add(new Question("j12", "java",
            "What is a lambda expression in Java?",
            List.of("A way to define anonymous functions with a concise syntax",
                    "A type of loop",
                    "A mathematical function for numbers",
                    "A replacement for classes"), 0,
            "Lambdas (introduced in Java 8) provide a concise way to implement functional interfaces using -> syntax, e.g., (x, y) -> x + y."));

        questions.add(new Question("j13", "java",
            "What is the difference between String, StringBuilder, and StringBuffer?",
            List.of("String is immutable; StringBuilder is mutable and not thread-safe; StringBuffer is mutable and thread-safe",
                    "String is for numbers; StringBuilder is for text",
                    "They are all the same",
                    "StringBuilder is immutable"), 0,
            "String objects cannot be changed. StringBuilder is mutable and faster for concatenation but not thread-safe. StringBuffer is synchronized (thread-safe) but slower."));

        questions.add(new Question("j14", "java",
            "What does the volatile keyword do in Java?",
            List.of("Makes a variable read-only",
                    "Ensures visibility of changes across threads (reads/writes go directly to main memory)",
                    "Increases the variable's priority",
                    "Makes a variable static"), 1,
            "volatile ensures that a write to a variable is immediately visible to all threads by bypassing CPU caches."));
    }

    public List<Question> getAllQuestions() {
        return List.copyOf(questions);
    }

    public List<Question> getByCategory(String category) {
        if (category == null || category.isBlank() || "all".equalsIgnoreCase(category)) {
            return getAllQuestions();
        }
        return questions.stream()
                .filter(q -> q.category().equalsIgnoreCase(category))
                .toList();
    }

    public List<String> getCategories() {
        return questions.stream()
                .map(Question::category)
                .distinct()
                .sorted()
                .toList();
    }
}
