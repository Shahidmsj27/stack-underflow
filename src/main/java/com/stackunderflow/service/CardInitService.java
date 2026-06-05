package com.stackunderflow.service;

import com.stackunderflow.model.Card;
import com.stackunderflow.model.CardRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class CardInitService {

    private final CardRepository repo;

    public CardInitService(CardRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    void init() {
        if (repo.countBySeeded(true) > 0) return;

        var batch = java.util.List.of(
            // dsa
            new Card("c1","Big O Notation","How algorithms scale","Big O describes how runtime or memory grows as input size increases.","O(1) = constant, O(log n) = logarithmic, O(n) = linear, O(n²) = quadratic. Always analyze the worst case.","dsa","⏳",true),
            new Card("c2","Hash Tables","Key-value storage with O(1) lookups","Hash tables map keys to values using a hash function for near-instant access.","A hash function converts a key into an array index. Collisions are handled via chaining or open addressing. Load factor determines when to resize.","dsa","🔑",true),
            new Card("c3","Binary Search Trees","Sorted data, fast searches","A BST keeps data sorted: left child < parent < right child.","Search, insert, delete average O(log n). Worst case O(n) when unbalanced. Self-balancing trees fix the worst case.","dsa","🌳",true),
            new Card("c4","Linked Lists","Dynamic sequential data","Each element (node) points to the next. Insertion/deletion at head is O(1).","Singly linked: each node has a next pointer. Doubly linked: nodes also have a prev pointer. No random access — search is O(n).","dsa","🔗",true),
            new Card("c5","BFS vs DFS","Two ways to traverse graphs","BFS explores level by level (queue). DFS goes deep first (stack/recursion).","BFS finds shortest path in unweighted graphs. DFS uses less memory for deep graphs.","dsa","🗺️",true),
            // os
            new Card("c6","Process vs Thread","Heavyweight vs lightweight execution","Processes have separate memory. Threads share memory within a process.","Creating a process is expensive (fork + copy memory). Threads are lightweight and share the heap, but need synchronization.","os","⚙️",true),
            new Card("c7","Deadlock","When processes wait forever","Four conditions: mutual exclusion, hold & wait, no preemption, circular wait.","Break any one condition to prevent deadlock. Techniques: resource ordering, timeout, or kill-and-retry.","os","💀",true),
            new Card("c8","Virtual Memory","RAM illusion using disk","Virtual memory maps virtual addresses to physical RAM, using disk as backing.","Pages (4KB) are swapped between RAM and disk. Page faults trigger disk I/O. Thrashing = too much paging.","os","🧠",true),
            new Card("c9","Scheduling Algorithms","Which process runs next?","FCFS, SJF, Round Robin, Priority — each has tradeoffs in fairness and throughput.","Round Robin gives each process a time slice. SJF minimizes average wait time but can cause starvation.","os","🔄",true),
            new Card("c10","Mutex vs Semaphore","Thread synchronization primitives","Mutex = binary lock. Semaphore = counter for N resources.","A mutex can be held by only one thread. A semaphore with count N allows N concurrent accesses.","os","🔒",true),
            // networks
            new Card("c11","How DNS Works","Domain names to IP addresses","DNS translates human-readable names to machine IPs.","Your computer asks a recursive resolver, which queries root → TLD → authoritative nameservers.","networks","🔐",true),
            new Card("c12","TCP vs UDP","Reliable vs fast delivery","TCP guarantees delivery with retransmission. UDP is fire-and-forget.","TCP: connection setup, sequence numbers, ACKs. UDP: no handshake, no ordering. TCP for web, UDP for streaming.","networks","📦",true),
            new Card("c13","HTTP & HTTPS","The language of the web","HTTP is the protocol for web requests. HTTPS adds TLS encryption.","Methods: GET, POST, PUT, DELETE. Status: 2xx success, 3xx redirect, 4xx client error, 5xx server error.","networks","🌐",true),
            new Card("c14","OSI Model","7 layers of networking","Physical → Data Link → Network → Transport → Session → Presentation → Application.","Each layer serves the layer above. TCP = Transport, IP = Network, Ethernet = Data Link.","networks","🔍",true),
            new Card("c15","Subnetting","Dividing networks efficiently","A subnet mask separates IP into network and host portions for routing.","/24 = 255.255.255.0 = 256 addresses (254 usable). CIDR notation is standard.","networks","🛡️",true),
            // databases
            new Card("c16","ACID","Database transaction guarantees","Atomicity, Consistency, Isolation, Durability — the four pillars.","Atomic = all or nothing. Consistent = valid before → valid after. Isolated = no interference. Durable = survives crashes.","databases","⚗️",true),
            new Card("c17","SQL Joins","Combining tables","INNER JOIN: matching rows only. LEFT JOIN: all from left, matched from right.","INNER JOIN returns rows where both tables match. FULL OUTER JOIN keeps all rows from both.","databases","🔲",true),
            new Card("c18","Indexing","Speed up queries, slow down writes","An index is a B-tree that allows fast lookups by column value.","Indexes make SELECT fast (O(log n)) but slow INSERT/UPDATE/DELETE. Use on columns you filter by frequently.","databases","📋",true),
            new Card("c19","SQL vs NoSQL","Tables vs Documents","SQL: rigid schemas, relations, joins. NoSQL: flexible schemas, scale horizontally.","SQL is great for complex queries and transactions. NoSQL excels at high-volume simple read/write.","databases","📊",true),
            new Card("c20","Normalization","Eliminating data redundancy","Normal forms (1NF, 2NF, 3NF) organize data to reduce duplication.","1NF = atomic columns. 2NF = no partial dependencies. 3NF = no transitive dependencies.","databases","🛢️",true),
            // general
            new Card("c21","Compiler vs Interpreter","Two ways to run code","Compiler translates all at once. Interpreter runs line by line.","Compiled → machine code, faster execution. Interpreted → more flexibility, slower. JIT blends both.","general","🔧",true),
            new Card("c22","Git Basics","Tracking changes over time","Git is a distributed version control system. Each commit is a snapshot.","Basic flow: working directory → staging (git add) → commit (git commit). Branches enable parallel work.","general","🗄️",true),
            new Card("c23","REST APIs","Building web services","REST uses HTTP methods to create, read, update, and delete resources.","Resources identified by URLs. Stateless: each request is independent.","general","🏗️",true),
            new Card("c24","OOP Basics","Organizing code with objects","Encapsulation, Inheritance, Polymorphism, Abstraction — the four pillars.","Objects bundle data and behavior. Inheritance enables code reuse. Polymorphism lets one interface serve many implementations.","general","🤖",true),
            new Card("c25","Stack vs Heap","Where variables live","Stack = function-local, fast, limited. Heap = dynamic, slower, flexible.","Stack: LIFO, automatic. Heap: manually allocated, garbage-collected in managed languages.","general","🖥️",true),
            // java
            new Card("c26","JVM Internals","How Java runs your code","Java source → bytecode → JVM interprets or JIT-compiles to native code.","The JVM has a classloader, runtime data areas, and an execution engine with JIT and GC.","java","⚙️",true),
            new Card("c27","Garbage Collection","Automatic memory management","The JVM reclaims memory from unreachable objects automatically.","Generational GC divides heap into Young and Old generations. Algorithms: G1, ZGC.","java","🗑️",true),
            new Card("c28","Java Memory Model","Thread safety foundation","The JMM defines when one thread's writes become visible to another.","Key concepts: happens-before, volatile, synchronized, atomic variables.","java","🧪",true),
            new Card("c29","OOP in Java","Encapsulation, Inheritance, Polymorphism, Abstraction","Java's type system revolves around classes, interfaces, and inheritance.","private/protected/public control access. extends for inheritance. Override for polymorphism.","java","🏬",true),
            new Card("c30","Exceptions","Robust error handling","Checked exceptions must be handled. Unchecked extend RuntimeException.","Checked: IOException. Unchecked: NullPointerException. try-with-resources auto-closes.","java","⚠️",true),
            new Card("c31","Generics & Type Erasure","Type-safe collections","Generics provide compile-time type safety. Type erasure removes generic type info at runtime.","List<String> becomes List at runtime. Bounds: <T extends Comparable>. Wildcards: ? extends T.","java","🔍",true),
            new Card("c32","Functional Programming","Lambdas, Streams, Optionals","Java 8+ introduced lambdas, streams, and Optional for functional-style programming.","Lambdas: (args) -> body. Streams: map, filter, reduce. Optional avoids null checks.","java","🎯",true),
            new Card("c33","Concurrency","Threads, Locks, Executors","Java provides Thread, synchronized, Lock, and high-level concurrency utilities.","ExecutorService manages thread pools. CompletableFuture chains async tasks.","java","🤝",true),
            new Card("c34","Collections Framework","Data structures built-in","List, Set, Queue, Map interfaces with multiple implementations.","ArrayList vs LinkedList. HashMap vs TreeMap. PriorityQueue.","java","📂",true),
            new Card("c35","Reflection","Runtime introspection","Reflection allows inspecting classes, methods, and fields at runtime.","Class.forName(), getMethod(), invoke(). Custom annotations with @Retention and @Target.","java","🔍",true)
        );
        repo.saveAll(batch);
    }
}
