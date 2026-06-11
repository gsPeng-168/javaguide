package com.javaguide.config;

import com.javaguide.entity.Knowledge;
import com.javaguide.entity.InterviewQuestion;
import com.javaguide.entity.User;
import com.javaguide.repository.KnowledgeRepository;
import com.javaguide.repository.InterviewQuestionRepository;
import com.javaguide.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final KnowledgeRepository knowledgeRepository;
    private final InterviewQuestionRepository interviewQuestionRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, KnowledgeRepository knowledgeRepository, 
                          InterviewQuestionRepository interviewQuestionRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.knowledgeRepository = knowledgeRepository;
        this.interviewQuestionRepository = interviewQuestionRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // 创建管理员账号
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@javaguide.com");
            admin.setRole("ADMIN");
            userRepository.save(admin);
            System.out.println("管理员账号已创建: admin / admin123");
        }

        // 初始化知识点数据（如果数量少于15条，则添加更多）
        if (knowledgeRepository.count() < 15) {
            initKnowledgeData();
        }

        // 初始化面试题数据（如果数量少于5条，则添加更多）
        if (interviewQuestionRepository.count() < 5) {
            initInterviewData();
        }
    }

    private void initKnowledgeData() {
        // Java基础知识点
        saveKnowledge("Java多线程基础", 
            "多线程是Java并发编程的核心内容。\n\n核心概念：\n- 线程：程序执行的最小单位\n- 进程：操作系统资源分配的基本单位\n- 并行：多个线程同时执行\n- 并发：多个线程交替执行\n\n创建线程方式：\n1. 继承Thread类\n2. 实现Runnable接口\n3. 实现Callable接口（有返回值）\n4. 使用线程池\n", 
            "Java基础", "多线程,并发,Thread,Runnable");

        saveKnowledge("Java线程同步机制", 
            "线程同步是保证多线程安全访问共享资源的关键。\n\n同步方式：\n- synchronized关键字：内置锁，可修饰方法或代码块\n- ReentrantLock：可重入锁，更灵活\n- volatile：保证可见性，不保证原子性\n- Atomic类：原子操作类\n\nsynchronized使用：\n- 同步方法：锁对象为当前实例\n- 同步代码块：可指定锁对象\n- 静态同步方法：锁对象为Class对象\n", 
            "并发编程", "synchronized,Lock,volatile,线程安全");

        saveKnowledge("Java线程池详解", 
            "线程池是管理线程的工具，提高性能和资源利用率。\n\n核心线程池类型：\n- FixedThreadPool：固定大小线程池\n- CachedThreadPool：可缓存线程池\n- SingleThreadExecutor：单线程执行器\n- ScheduledThreadPool：定时任务线程池\n\n核心参数：\n- corePoolSize：核心线程数\n- maximumPoolSize：最大线程数\n- keepAliveTime：空闲线程存活时间\n- workQueue：工作队列\n", 
            "并发编程", "线程池,ThreadPool,Executor");

        saveKnowledge("Java集合框架详解", 
            "Java集合框架提供了一套性能优良的数据结构。\n\n主要接口：\n- Collection：List、Set、Queue\n- Map：键值对映射\n\nList实现：\n- ArrayList：动态数组，查询快\n- LinkedList：链表，插入删除快\n- Vector：线程安全的ArrayList\n\nSet实现：\n- HashSet：基于HashMap，无序\n- TreeSet：基于TreeMap，有序\n- LinkedHashSet：保持插入顺序\n", 
            "Java基础", "集合,List,Set,ArrayList,HashMap");

        saveKnowledge("HashMap底层原理", 
            "HashMap是Java最常用的Map实现。\n\n底层结构：\n- JDK1.7：数组+链表\n- JDK1.8：数组+链表+红黑树\n\n关键参数：\n- initialCapacity：初始容量（默认16）\n- loadFactor：负载因子（默认0.75）\n- threshold：扩容阈值\n\n重要特性：\n- 线程不安全，多线程用ConcurrentHashMap\n- 允许null键和null值\n- 扩容时重新计算hash\n", 
            "Java基础", "HashMap,哈希表,红黑树");

        saveKnowledge("Spring IoC容器", 
            "IoC（控制反转）是Spring的核心思想。\n\n核心概念：\n- IoC容器：管理Bean的生命周期\n- DI（依赖注入）：自动注入依赖对象\n\n注入方式：\n- 构造器注入\n- Setter注入\n- 字段注入（@Autowired）\n\nBean作用域：\n- singleton：单例（默认）\n- prototype：多例\n- request/session：Web作用域\n", 
            "Spring", "IoC,DI,Bean,Spring容器");

        saveKnowledge("Spring AOP面向切面编程", 
            "AOP将横切关注点与业务逻辑分离。\n\n核心概念：\n- 切面（Aspect）：横切关注点模块化\n- 连接点（JoinPoint）：程序执行点\n- 切入点（Pointcut）：匹配连接点\n- 通知（Advice）：在切入点执行的动作\n\n通知类型：\n- @Before：前置通知\n- @After：后置通知\n- @Around：环绕通知\n- @AfterReturning：返回后通知\n- @AfterThrowing：异常通知\n", 
            "Spring", "AOP,切面,代理,Aspect");

        saveKnowledge("Spring事务管理", 
            "Spring提供了强大的事务管理能力。\n\n事务特性（ACID）：\n- 原子性：要么全做要么全不做\n- 一致性：事务前后状态一致\n- 隔离性：事务之间互不影响\n- 持久性：事务提交后永久保存\n\n事务传播行为：\n- REQUIRED：有事务则加入，无则新建\n- REQUIRES_NEW：总是新建事务\n- SUPPORTS：有事务则加入\n- NOT_SUPPORTED：以非事务方式运行\n", 
            "Spring", "事务,Transaction,ACID");

        saveKnowledge("MySQL索引优化", 
            "索引是数据库性能优化的关键。\n\n索引类型：\n- 主键索引：唯一标识记录\n- 唯一索引：字段值唯一\n- 普通索引：加速查询\n- 组合索引：多字段组合\n\n索引优化原则：\n- 选择区分度高的字段\n- 遵循最左前缀原则\n- 避免索引失效场景\n- 控制索引数量\n\n索引失效场景：\n- 使用OR条件\n- LIKE '%xxx'\n- 类型转换\n- 函数操作\n", 
            "数据库", "MySQL,索引,优化,B+树");

        saveKnowledge("MySQL事务与锁", 
            "MySQL通过事务和锁保证数据一致性。\n\n事务隔离级别：\n- 读未提交：可能读到脏数据\n- 读已提交：避免脏读\n- 可重复读：避免脏读和不可重复读\n- 串行化：最高隔离级别\n\n锁类型：\n- 表锁：锁定整张表\n- 行锁：锁定单行记录\n- 间隙锁：锁定记录间隙\n- 临键锁：行锁+间隙锁\n", 
            "数据库", "MySQL,事务,锁,隔离级别");

        saveKnowledge("JVM内存模型", 
            "JVM内存模型是理解Java性能的关键。\n\n内存区域：\n- 堆：存储对象实例\n- 方法区：存储类信息、常量\n- 虚拟机栈：方法调用栈\n- 本地方法栈：Native方法栈\n- 程序计数器：记录执行位置\n\n堆内存划分：\n- 新生代：Eden + Survivor\n- 老年代：长期存活对象\n- 元空间：JDK8后取代永久代\n", 
            "JVM", "JVM,内存,堆,GC");

        saveKnowledge("JVM垃圾回收", 
            "垃圾回收是JVM自动内存管理的核心。\n\nGC算法：\n- 标记-清除：效率低，有碎片\n- 标记-整理：无碎片，效率适中\n- 复制算法：无碎片，效率高\n- 分代收集：不同代用不同算法\n\n常见GC器：\n- Serial：单线程GC器\n- Parallel：多线程GC器\n- CMS：并发低停顿GC器\n- G1：区域化GC器\n- ZGC：超低延迟GC器\n", 
            "JVM", "JVM,GC,垃圾回收,垃圾收集器");

        saveKnowledge("单例设计模式", 
            "单例模式确保一个类只有一个实例。\n\n实现方式：\n- 饿汉式：类加载时创建实例\n- 懒汉式：首次使用时创建\n- 双重检查锁：线程安全的懒汉式\n- 静态内部类：利用类加载机制\n- 枚举：最佳实现方式\n\n应用场景：\n- 配置管理器\n- 日志记录器\n- 数据库连接池\n- 线程池\n", 
            "设计模式", "单例,设计模式,Singleton");

        saveKnowledge("工厂设计模式", 
            "工厂模式用于创建对象，隐藏创建逻辑。\n\n三种类型：\n- 简单工厂：一个工厂创建所有产品\n- 工厂方法：每个产品有专门工厂\n- 抽象工厂：创建产品家族\n\n优点：\n- 解耦客户端和创建逻辑\n- 扩展性好\n- 符合开闭原则\n\n应用场景：\n- 日志记录器\n- 数据库连接\n- 消息发送器\n", 
            "设计模式", "工厂,设计模式,Factory");
    }

    private void initInterviewData() {
        saveInterview("Java中==和equals的区别是什么？", 
            "==比较的是引用（内存地址），equals比较的是内容。\n\n对于基本类型，==比较值。\n对于引用类型，==比较内存地址。\n\nObject类的equals默认使用==比较。\nString类重写了equals，比较字符串内容。\n\n示例：\nString s1 = new String(\"hello\");\nString s2 = new String(\"hello\");\ns1 == s2; // false\ns1.equals(s2); // true", 
            "Java基础", "简单", "==,equals,对象比较");

        saveInterview("HashMap和ConcurrentHashMap的区别？", 
            "HashMap是线程不安全的，ConcurrentHashMap是线程安全的。\n\nHashMap：\n- 单线程环境下性能好\n- 多线程环境下可能导致数据丢失或死循环\n\nConcurrentHashMap：\n- JDK1.7使用分段锁\n- JDK1.8使用CAS+synchronized锁单个节点\n- 读操作完全无锁\n- 性能接近HashMap\n\n选择建议：\n- 单线程用HashMap\n- 多线程用ConcurrentHashMap", 
            "Java基础", "中等", "HashMap,ConcurrentHashMap,线程安全");

        saveInterview("Spring Bean的生命周期？", 
            "Spring Bean生命周期包含多个阶段：\n\n1. 实例化：创建Bean对象\n2. 属性赋值：注入依赖\n3. 初始化前：执行BeanPostProcessor前置处理\n4. 初始化：执行init-method\n5. 初始化后：执行BeanPostProcessor后置处理\n6. 使用：Bean正常工作\n7. 销毁前：执行DestructionAwareBeanPostProcessor\n8. 销毁：执行destroy-method\n\n关键接口：\n- BeanPostProcessor\n- InitializingBean\n- DisposableBean", 
            "Spring", "中等", "Spring,Bean,生命周期");

        saveInterview("如何优化MySQL查询性能？", 
            "MySQL查询优化方法：\n\n1. 使用索引：\n- 为高频查询字段添加索引\n- 遵循最左前缀原则\n- 避免索引失效\n\n2. 优化SQL：\n- 避免SELECT *\n- 使用LIMIT限制结果\n- 避免在WHERE中使用函数\n\n3. 表结构优化：\n- 选择合适的数据类型\n- 避免过多字段\n- 合理分表\n\n4. 使用缓存：\n- 查询缓存\n- Redis缓存热点数据", 
            "数据库", "中等", "MySQL,优化,索引,性能");

        saveInterview("JVM内存溢出如何排查？", 
            "JVM内存溢出排查步骤：\n\n1. 确定溢出类型：\n- java.lang.OutOfMemoryError: Java heap space\n- java.lang.OutOfMemoryError: Metaspace\n- java.lang.OutOfMemoryError: GC overhead limit exceeded\n\n2. 分析dump文件：\n- 使用jmap生成dump：jmap -dump:format=b,file=heap.hprof pid\n- 使用MAT或JVisualVM分析\n\n3. 定位问题代码：\n- 查找大对象\n- 分析对象引用链\n\n4. 解决方案：\n- 修复代码bug\n- 调整JVM参数\n- 增加内存\n", 
            "JVM", "困难", "JVM,OOM,内存溢出,排查");

        saveInterview("ArrayList和LinkedList的区别？", 
            "ArrayList和LinkedList的主要区别：\n\n数据结构：\n- ArrayList：基于动态数组\n- LinkedList：基于双向链表\n\n性能对比：\n- 随机访问：ArrayList快（O(1)），LinkedList慢（O(n)）\n- 插入/删除头部：\n  - 头部插入：LinkedList快（O(1)），ArrayList慢（O(n)）\n  - 尾部插入：两者相同（O(1)）\n  - 中间插入：两者都是O(n)\n\n内存占用：\n- ArrayList：需要预留空间，扩容时会浪费内存\n- LinkedList：每个元素都需要额外存储前后指针\n\n使用场景：\n- 频繁查询用ArrayList\n- 频繁插入删除用LinkedList", 
            "Java基础", "简单", "ArrayList,LinkedList,集合");

        saveInterview("什么是线程死锁？如何避免？", 
            "线程死锁是指多个线程互相持有对方需要的资源，导致所有线程都阻塞的状态。\n\n死锁产生的4个必要条件：\n1. 互斥：资源只能被一个线程持有\n2. 占有且等待：线程占有资源的同时等待其他资源\n3. 不可剥夺：资源不能被强制剥夺\n4. 循环等待：线程之间形成等待环路\n\n避免方法：\n1. 按固定顺序获取锁（破坏循环等待）\n2. 使用超时机制（破坏占有且等待）\n3. 一次性申请所有资源（破坏占有且等待）\n4. 使用可重入锁（帮助避免某些死锁）\n\n检测死锁：\n- 使用jstack查看线程状态\n- 使用jconsole或visualvm监控", 
            "并发编程", "困难", "死锁,多线程,同步");

        saveInterview("Spring Boot自动配置原理？", 
            "Spring Boot自动配置基于条件注解和SPI机制：\n\n核心组件：\n1. @SpringBootApplication：组合注解\n   - @Configuration：配置类\n   - @EnableAutoConfiguration：启用自动配置\n   - @ComponentScan：组件扫描\n\n2. @EnableAutoConfiguration：\n   - 导入AutoConfigurationImportSelector\n   - 读取META-INF/spring.factories中的配置类\n\n3. 条件注解：\n   - @ConditionalOnClass：类存在时生效\n   - @ConditionalOnBean：Bean存在时生效\n   - @ConditionalOnProperty：配置存在时生效\n   - @ConditionalOnMissingBean：Bean不存在时生效\n\n工作流程：\n1. 启动时扫描spring.factories\n2. 加载所有AutoConfiguration类\n3. 根据条件注解判断是否生效\n4. 自动注入所需的Bean", 
            "Spring", "中等", "Spring Boot,自动配置,原理");

        saveInterview("MySQL索引失效的常见场景？", 
            "MySQL索引失效的常见情况：\n\n1. 函数操作：WHERE YEAR(date) = 2024\n2. 类型转换：隐式类型转换导致索引失效\n3. 模糊查询：LIKE '%xxx' 或 LIKE '%xxx%'\n4. OR条件：OR前后字段没有同时建立索引\n5. 最左前缀：使用组合索引时未从最左列开始\n6. 范围查询：范围查询后的列无法使用索引\n7. !=或<>操作：不等于操作通常不使用索引\n8. IS NULL / IS NOT NULL：取决于数据分布\n\n优化建议：\n- 避免在索引列上做运算\n- 使用覆盖索引\n- 合理设计组合索引\n- 分析慢查询日志", 
            "数据库", "中等", "MySQL,索引,性能优化");

        saveInterview("Redis缓存穿透、击穿、雪崩的区别？", 
            "这三种是缓存常见问题：\n\n缓存穿透（Cache Penetration）：\n- 查询不存在的数据，导致请求直接打到数据库\n- 解决方案：布隆过滤器、缓存空值\n\n缓存击穿（Cache Breakdown）：\n- 热点key失效瞬间，大量请求直接访问数据库\n- 解决方案：互斥锁、热点数据永不过期、定时预热\n\n缓存雪崩（Cache Avalanche）：\n- 大量key同时失效，或Redis宕机\n- 解决方案：\n  - 过期时间加随机值\n  - 使用Redis集群\n  - 服务降级\n  - 熔断限流\n\n防御策略：\n1. 多级缓存架构\n2. 限流与熔断\n3. 缓存预热\n4. 实时监控告警", 
            "数据库", "困难", "Redis,缓存,穿透,击穿,雪崩");

        saveInterview("Java中创建线程的方式？", 
            "Java中有多种创建线程的方式：\n\n1. 继承Thread类：\n   - 重写run()方法\n   - 调用start()启动\n\n2. 实现Runnable接口：\n   - 实现run()方法\n   - 作为参数传给Thread构造器\n\n3. 实现Callable接口（有返回值）：\n   - 实现call()方法\n   - 配合FutureTask使用\n   - 可抛出异常\n\n4. 使用线程池（推荐）：\n   - Executors.newFixedThreadPool()\n   - Executors.newCachedThreadPool()\n   - 手动创建ThreadPoolExecutor（更灵活）\n\n最佳实践：\n- 优先使用线程池\n- 避免创建大量线程\n- 合理设置线程池参数", 
            "Java基础", "简单", "线程,Thread,Runnable,Callable");

        saveInterview("Spring事务传播行为有哪些？", 
            "Spring定义了7种事务传播行为：\n\n1. REQUIRED（默认）：\n   - 有事务则加入，无则新建\n\n2. REQUIRES_NEW：\n   - 总是新建事务\n   - 挂起当前事务\n\n3. SUPPORTS：\n   - 有事务则加入，无则非事务执行\n\n4. NOT_SUPPORTED：\n   - 以非事务方式执行\n   - 挂起当前事务\n\n5. MANDATORY：\n   - 必须在事务中执行\n   - 否则抛出异常\n\n6. NEVER：\n   - 必须非事务执行\n   - 有事务则抛出异常\n\n7. NESTED：\n   - 嵌套事务\n   - 使用保存点\n   - 外层回滚影响内层，反之不成立\n\n使用建议：根据业务场景合理选择", 
            "Spring", "中等", "事务,传播行为,Spring");

        saveInterview("Git中merge和rebase的区别？", 
            "merge和rebase是两种常用的分支合并方式：\n\nMerge（合并）：\n- 保留完整的提交历史\n- 产生额外的merge commit\n- 适用于公共分支\n- 命令：git merge feature\n\nRebase（变基）：\n- 将当前分支的提交移到目标分支之后\n- 形成线性历史，更清晰\n- 改写提交历史\n- 命令：git rebase main\n\n选择建议：\n- 多人协作的公共分支用merge\n- 个人开发分支用rebase\n- 不要在已推送的分支上rebase\n- rebase -i可整理提交历史\n\n冲突处理：\n- merge：冲突后git merge --continue\n- rebase：冲突后git rebase --continue/skip/abort", 
            "其他", "简单", "Git,版本控制,merge,rebase");

        saveInterview("HTTP和HTTPS的区别？", 
            "HTTP和HTTPS的主要区别：\n\n1. 安全性：\n- HTTP：明文传输，易被窃听和篡改\n- HTTPS：SSL/TLS加密，数据安全\n\n2. 端口：\n- HTTP：80端口\n- HTTPS：443端口\n\n3. 证书：\n- HTTP：无需证书\n- HTTPS：需要CA颁发的SSL证书\n\n4. 性能：\n- HTTP：无加密开销，速度快\n- HTTPS：有加密解密开销\n\nHTTPS工作流程：\n1. 客户端发起请求\n2. 服务器返回证书\n3. 客户端验证证书\n4. 协商对称加密密钥\n5. 使用对称密钥加密通信\n\n现代网站都应该使用HTTPS", 
            "其他", "简单", "HTTP,HTTPS,网络安全");

        saveInterview("设计模式：观察者模式？", 
            "观察者模式（Observer Pattern）是一种行为型设计模式。\n\n核心思想：\n- 一个对象（主题/Subject）维护一组依赖于它的对象（观察者/Observer）\n- 当主题状态变化时，自动通知所有观察者\n\n组成角色：\n- Subject：主题，管理观察者列表\n- Observer：观察者，定义更新接口\n- ConcreteSubject：具体主题\n- ConcreteObserver：具体观察者\n\n应用场景：\n- 事件监听系统\n- 消息订阅发布\n- UI事件处理\n- 监控告警系统\n\n优点：\n- 松耦合\n- 支持广播通信\n- 易于扩展\n\n缺点：\n- 观察者过多可能影响性能\n- 可能导致循环依赖\n\nJava中：java.util.Observable和Observer", 
            "设计模式", "中等", "观察者,设计模式,Observer");
    }

    private void saveKnowledge(String title, String content, String category, String tags) {
        Knowledge knowledge = new Knowledge();
        knowledge.setTitle(title);
        knowledge.setContent(content);
        knowledge.setCategory(category);
        knowledge.setTags(tags);
        knowledgeRepository.save(knowledge);
    }

    private void saveInterview(String question, String answer, String category, String difficulty, String tags) {
        InterviewQuestion iq = new InterviewQuestion();
        iq.setQuestion(question);
        iq.setAnswer(answer);
        iq.setCategory(category);
        iq.setDifficulty(difficulty);
        iq.setTags(tags);
        interviewQuestionRepository.save(iq);
    }
}
