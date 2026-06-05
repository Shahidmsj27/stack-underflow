package com.stackunderflow.app.data

object ContentRepository {

    private val allCards = listOf(
        // ── DSA ──
        CardContent(
            id = "c1", topic = "Big O Notation", category = "dsa",
            title = "How algorithms scale",
            summary = "Big O describes how runtime or memory grows as input size increases.",
            detail = "O(1) = constant, O(log n) = logarithmic, O(n) = linear, O(n\u00b2) = quadratic. Always analyze the worst case.",
            emoji = "\u23F3"
        ),
        CardContent(
            id = "c2", topic = "Hash Tables", category = "dsa",
            title = "Key-value storage with O(1) lookups",
            summary = "Hash tables map keys to values using a hash function for near-instant access.",
            detail = "A hash function converts a key into an array index. Collisions are handled via chaining or open addressing. Load factor determines when to resize.",
            emoji = "\uD83D\uDD11"
        ),
        CardContent(
            id = "c3", topic = "Binary Search Trees", category = "dsa",
            title = "Sorted data, fast searches",
            summary = "A BST keeps data sorted: left child < parent < right child.",
            detail = "Search, insert, delete average O(log n). Worst case O(n) when unbalanced. Self-balancing trees (AVL, Red-Black) fix the worst case.",
            emoji = "\uD83C\uDF33"
        ),
        CardContent(
            id = "c4", topic = "Linked Lists", category = "dsa",
            title = "Dynamic sequential data",
            summary = "Each element (node) points to the next. Insertion/deletion at head is O(1).",
            detail = "Singly linked: each node has a next pointer. Doubly linked: nodes also have a prev pointer. No random access \u2014 search is O(n).",
            emoji = "\uD83D\uDD17"
        ),
        CardContent(
            id = "c5", topic = "BFS vs DFS", category = "dsa",
            title = "Two ways to traverse graphs",
            summary = "BFS explores level by level (queue). DFS goes deep first (stack/recursion).",
            detail = "BFS finds shortest path in unweighted graphs. DFS uses less memory for deep graphs. BFS uses O(V) space, DFS uses O(h) where h is max depth.",
            emoji = "\uD83D\uDDFA\uFE0F"
        ),

        // ── OS ──
        CardContent(
            id = "c6", topic = "Process vs Thread", category = "os",
            title = "Heavyweight vs lightweight execution",
            summary = "Processes have separate memory. Threads share memory within a process.",
            detail = "Creating a process is expensive (fork + copy memory). Threads are lightweight and share the heap, but need synchronization (mutexes, semaphores).",
            emoji = "\u2699\uFE0F"
        ),
        CardContent(
            id = "c7", topic = "Deadlock", category = "os",
            title = "When processes wait forever",
            summary = "Four conditions: mutual exclusion, hold & wait, no preemption, circular wait.",
            detail = "Break any one condition to prevent deadlock. Techniques: resource ordering, timeout, or kill-and-retry. Ostrich algorithm = ignore it.",
            emoji = "\uD83D\uDC80"
        ),
        CardContent(
            id = "c8", topic = "Virtual Memory", category = "os",
            title = "RAM illusion using disk",
            summary = "Virtual memory maps virtual addresses to physical RAM, using disk as backing.",
            detail = "Pages (4KB) are swapped between RAM and disk. Page faults trigger disk I/O. Thrashing = too much paging, system slows to a crawl.",
            emoji = "\uD83E\uDDE0"
        ),
        CardContent(
            id = "c9", topic = "Scheduling Algorithms", category = "os",
            title = "Which process runs next?",
            summary = "FCFS, SJF, Round Robin, Priority \u2014 each has tradeoffs in fairness and throughput.",
            detail = "Round Robin gives each process a time slice (quantum). SJF minimizes average wait time but can cause starvation. Multi-level queues combine strategies.",
            emoji = "\uD83D\uDD04"
        ),
        CardContent(
            id = "c10", topic = "Mutex vs Semaphore", category = "os",
            title = "Thread synchronization primitives",
            summary = "Mutex = binary lock. Semaphore = counter for N resources.",
            detail = "A mutex can be held by only one thread (ownership). A semaphore with count N allows N concurrent accesses. Both prevent race conditions.",
            emoji = "\uD83D\uDD12"
        ),

        // ── Networks ──
        CardContent(
            id = "c11", topic = "How DNS Works", category = "networks",
            title = "Domain names to IP addresses",
            summary = "DNS translates human-readable names (google.com) to machine IPs (142.250.80.46).",
            detail = "Your computer asks a recursive resolver, which queries root \u2192 TLD \u2192 authoritative nameservers. Results are cached for performance.",
            emoji = "\uD83C\uDD10"
        ),
        CardContent(
            id = "c12", topic = "TCP vs UDP", category = "networks",
            title = "Reliable vs fast delivery",
            summary = "TCP guarantees delivery with retransmission. UDP is fire-and-forget.",
            detail = "TCP: connection setup, sequence numbers, ACKs, flow control. UDP: no handshake, no ordering, no retransmission. TCP for web/email, UDP for streaming/gaming.",
            emoji = "\uD83D\uDCE6"
        ),
        CardContent(
            id = "c13", topic = "HTTP & HTTPS", category = "networks",
            title = "The language of the web",
            summary = "HTTP is the protocol for web requests. HTTPS adds TLS encryption.",
            detail = "HTTP methods: GET (read), POST (create), PUT (update), DELETE. Status codes: 2xx success, 3xx redirect, 4xx client error, 5xx server error.",
            emoji = "\uD83C\uDF10"
        ),
        CardContent(
            id = "c14", topic = "OSI Model", category = "networks",
            title = "7 layers of networking",
            summary = "Physical \u2192 Data Link \u2192 Network \u2192 Transport \u2192 Session \u2192 Presentation \u2192 Application.",
            detail = "Each layer serves the layer above. TCP = Transport, IP = Network, Ethernet = Data Link. Real world: TCP/IP model (4 layers) is more practical.",
            emoji = "\uD83C\uDF09"
        ),
        CardContent(
            id = "c15", topic = "Subnetting", category = "networks",
            title = "Dividing networks efficiently",
            summary = "A subnet mask separates IP into network and host portions for routing.",
            detail = "/24 = 255.255.255.0 = 256 addresses (254 usable). /16 = 65,536 addresses. CIDR notation (e.g., 192.168.1.0/24) is standard.",
            emoji = "\uD83D\uDEE1\uFE0F"
        ),

        // ── Databases ──
        CardContent(
            id = "c16", topic = "ACID", category = "databases",
            title = "Database transaction guarantees",
            summary = "Atomicity, Consistency, Isolation, Durability \u2014 the four pillars of reliable transactions.",
            detail = "Atomic = all or nothing. Consistent = valid state before \u2192 valid state after. Isolated = concurrent transactions don't interfere. Durable = committed data survives crashes.",
            emoji = "\u2697\uFE0F"
        ),
        CardContent(
            id = "c17", topic = "SQL Joins", category = "databases",
            title = "Combining tables",
            summary = "INNER JOIN: matching rows only. LEFT JOIN: all from left, matched from right.",
            detail = "INNER JOIN returns rows where both tables match. LEFT/RIGHT JOIN keeps all rows from one side. FULL OUTER JOIN keeps all rows from both. CROSS JOIN = Cartesian product.",
            emoji = "\uD83D\uDD32"
        ),
        CardContent(
            id = "c18", topic = "Indexing", category = "databases",
            title = "Speed up queries, slow down writes",
            summary = "An index is a B-tree that allows fast lookups by column value.",
            detail = "Indexes make SELECT queries fast (O(log n) instead of O(n)). But they slow down INSERT/UPDATE/DELETE. Use on columns you frequently filter by.",
            emoji = "\uD83D\uDCCB"
        ),
        CardContent(
            id = "c19", topic = "SQL vs NoSQL", category = "databases",
            title = "Tables vs Documents",
            summary = "SQL: rigid schemas, relations, joins. NoSQL: flexible schemas, scale horizontally.",
            detail = "SQL (Postgres, MySQL) is great for complex queries and transactions. NoSQL (MongoDB, Redis) excels at high-volume, simple read/write with flexible schemas.",
            emoji = "\uD83D\uDCCA"
        ),
        CardContent(
            id = "c20", topic = "Normalization", category = "databases",
            title = "Eliminating data redundancy",
            summary = "Normal forms (1NF, 2NF, 3NF) organize data to reduce duplication.",
            detail = "1NF = atomic columns, no repeating groups. 2NF = no partial dependencies. 3NF = no transitive dependencies. Denormalization trades storage for query speed.",
            emoji = "\uD83D\uDEE2\uFE0F"
        ),

        // ── General ──
        CardContent(
            id = "c21", topic = "Compiler vs Interpreter", category = "general",
            title = "Two ways to run code",
            summary = "Compiler translates all at once. Interpreter runs line by line.",
            detail = "Compiled (C, Rust, Go) \u2192 machine code, faster execution. Interpreted (Python, JavaScript) \u2192 more flexibility, slower. JIT (Java) blends both.",
            emoji = "\uD83D\uDD27"
        ),
        CardContent(
            id = "c22", topic = "Git Basics", category = "general",
            title = "Tracking changes over time",
            summary = "Git is a distributed version control system. Each commit is a snapshot.",
            detail = "Basic flow: working directory \u2192 staging (git add) \u2192 commit (git commit). Branches enable parallel work. Merge and rebase integrate changes.",
            emoji = "\uD83D\uDDC4\uFE0F"
        ),
        CardContent(
            id = "c23", topic = "REST APIs", category = "general",
            title = "Building web services",
            summary = "REST uses HTTP methods to create, read, update, and delete resources.",
            detail = "Resources are identified by URLs. GET = read, POST = create, PUT = replace, PATCH = partial update, DELETE = remove. Stateless: each request is independent.",
            emoji = "\uD83C\uDFD7\uFE0F"
        ),
        CardContent(
            id = "c24", topic = "Object-Oriented Programming", category = "general",
            title = "Organizing code with objects",
            summary = "Encapsulation, Inheritance, Polymorphism, Abstraction \u2014 the four pillars.",
            detail = "Objects bundle data (fields) and behavior (methods). Inheritance enables code reuse. Polymorphism lets one interface serve many implementations.",
            emoji = "\uD83E\uDD16"
        ),
        CardContent(
            id = "c25", topic = "Memory: Stack vs Heap", category = "general",
            title = "Where variables live",
            summary = "Stack = function-local, fast, limited. Heap = dynamic, slower, flexible.",
            detail = "Stack: LIFO, automatic allocation/deallocation, per-thread. Heap: manually allocated (new/malloc), garbage-collected in managed languages, shared across threads.",
            emoji = "\uD83D\uDDA5\uFE0F"
        ),

        // ── Java ──
        CardContent(
            id = "c26", topic = "JVM Internals", category = "java",
            title = "How Java runs your code",
            summary = "Java source \u2192 bytecode \u2192 JVM interprets or JIT-compiles to native machine code.",
            detail = "The JVM has a classloader subsystem, runtime data areas (heap, stack, method area, PC registers, native stacks), and an execution engine with JIT compilation and garbage collection.",
            emoji = "\u2699\uFE0F"
        ),
        CardContent(
            id = "c27", topic = "Garbage Collection", category = "java",
            title = "Automatic memory management",
            summary = "The JVM reclaims memory from unreachable objects automatically using various GC algorithms.",
            detail = "Generational GC divides heap into Young (Eden + Survivor) and Old generations. Algorithms: Serial, Parallel, G1, ZGC (ultra-low pause). Tuning flags control behavior.",
            emoji = "\uD83D\uDDD1\uFE0F"
        ),
        CardContent(
            id = "c28", topic = "Java Memory Model", category = "java",
            title = "Thread safety foundation",
            summary = "The JMM defines when one thread's writes become visible to another thread.",
            detail = "Key concepts: happens-before, volatile, synchronized, atomic variables, final fields. Without proper synchronization, threads may see stale values due to CPU caching.",
            emoji = "\uD83E\uDDEA"
        ),
        CardContent(
            id = "c29", topic = "OOP in Java", category = "java",
            title = "Encapsulation, Inheritance, Polymorphism, Abstraction",
            summary = "Java's type system revolves around classes, interfaces, and inheritance hierarchies.",
            detail = "private/protected/public control access (encapsulation). extends for inheritance. Override methods for polymorphism. abstract classes and interfaces define contracts (abstraction).",
            emoji = "\uD83C\uDFEC"
        ),
        CardContent(
            id = "c30", topic = "Exceptions & Try-With-Resources", category = "java",
            title = "Robust error handling",
            summary = "Checked exceptions must be handled. Unchecked extend RuntimeException. Try-with-resources auto-closes resources.",
            detail = "Checked: IOException, SQLException. Unchecked: NullPointerException, IllegalArgumentException. try-with-resources (Java 7) calls AutoCloseable.close() automatically.",
            emoji = "\u26A0\uFE0F"
        ),
        CardContent(
            id = "c31", topic = "Generics & Type Erasure", category = "java",
            title = "Type-safe collections",
            summary = "Generics provide compile-time type safety. Type erasure removes generic type info at runtime.",
            detail = "List<String> becomes List at runtime (erasure). Bounds: <T extends Comparable>. Wildcards: ? extends T (covariant), ? super T (contravariant).",
            emoji = "\uD83D\uDD0D"
        ),
        CardContent(
            id = "c32", topic = "Lambdas & Streams", category = "java",
            title = "Functional programming in Java",
            summary = "Java 8+ introduced lambdas, streams, and Optional for functional-style programming.",
            detail = "Lambdas: (args) -> body. Streams: map, filter, reduce, collect. Optional avoids null checks. Method references: Class::method. Functional interfaces: @FunctionalInterface.",
            emoji = "\uD83C\uDFAF"
        ),
        CardContent(
            id = "c33", topic = "Concurrency", category = "java",
            title = "Threads, Locks, Executors",
            summary = "Java provides Thread, synchronized, Lock, and high-level concurrency utilities.",
            detail = "ExecutorService manages thread pools. CompletableFuture chains async tasks. ConcurrentHashMap for thread-safe maps. ForkJoinPool for parallel decomposition.",
            emoji = "\uD83E\uDD1D"
        ),
        CardContent(
            id = "c34", topic = "Collections Framework", category = "java",
            title = "Data structures built-in",
            summary = "List, Set, Queue, Map interfaces with multiple implementations optimized for different use cases.",
            detail = "ArrayList vs LinkedList. HashSet vs TreeSet. HashMap vs LinkedHashMap vs TreeMap. PriorityQueue. Collections.synchronizedXxx for thread-safe wrappers.",
            emoji = "\uD83D\uDCC2"
        ),
        CardContent(
            id = "c35", topic = "Reflection & Annotations", category = "java",
            title = "Runtime introspection and metadata",
            summary = "Reflection allows inspecting classes, methods, and fields at runtime. Annotations add metadata.",
            detail = "Class.forName(), getMethod(), invoke(). Built-in: @Override, @Deprecated, @SuppressWarnings. Custom annotations with @Retention and @Target. Retention: SOURCE, CLASS, RUNTIME.",
            emoji = "\uD83D\uDD0D"
        ),
    )

    fun getAll(): List<CardContent> = allCards
    fun getByCategory(category: String): List<CardContent> =
        if (category == "all") allCards
        else allCards.filter { it.category == category }
    fun getCategories(): List<String> = allCards.map { it.category }.distinct().sorted()
}
