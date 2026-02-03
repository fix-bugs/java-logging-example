## java logging 相关

### slf4j vs log4j vs logback

SLF4J is a logging facade (an abstraction layer), 
while Log4j (versions 1 and 2) and Logback are actual logging implementations

门面（抽象）: slf4j / slf4j2

实现：log4j / log4j2 / logback

### 为什么有了 log4j，又出来个 logback？

因为对 Log4j 的性能不满意，有人就搞了 Logback

### 日志打印对比

> https://liaoxuefeng.com/books/java/exception/slf4j-logback/index.html

- Commons Logging

在Commons Logging中，我们要打印日志，有时候得这么写：
```java
int score = 99;
p.setScore(score);
log.info("Set score " + score + " for Person " + p.getName() + " ok.");
```

拼字符串是一个非常麻烦的事情，所以SLF4J的日志接口改进成这样了：

```java
int score = 99;
p.setScore(score);
logger.info("Set score {} for Person {} ok.", score, p.getName());
```

如何使用SLF4J？它的接口实际上和Commons Logging几乎一模一样：

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class Main {
final Logger logger = LoggerFactory.getLogger(getClass());
}
```

### 依赖库

如果依赖了 slf4j-api，不能同时再依赖 log4j 和 logback，否则会警告⚠️：
```bash
SLF4J(W): Class path contains multiple SLF4J providers.
SLF4J(W): Found provider [org.apache.logging.slf4j.SLF4JServiceProvider@4534b60d]
SLF4J(W): Found provider [ch.qos.logback.classic.spi.LogbackServiceProvider@3fa77460]
SLF4J(W): See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.
SLF4J(I): Actual provider is of type [org.apache.logging.slf4j.SLF4JServiceProvider@4534b60d]
```