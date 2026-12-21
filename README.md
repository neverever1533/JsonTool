# JsonTool

Json for java.读写json文件，以及增删改查操作（替代JsonUtils）。


## 项目地址：
  https://github.com/neverever1533/JsonTool


## 特性：
- 支持Json文件的读写；
- 支持json obj和json array的增删改查操作；


## tips：
使用查找时，若存在多个相同对象时，则返回包含这些json对象的list集合。


## 方法：
* 1. 解析JSON字符串：

```java
public Json parseJson(String string){}
```

* 2. 解析JSON数组字符串：
```java
public Json parseJsonArray(String string){}
```

* 3. 检查JSON字符串是否完整：
```java
public boolean checkJson(String string){}
```

* 4. JSON字符串规范化：
```java
public String format(String string){}
```


## 使用：

```java
String jsonPath = "test.json";
File jsonFile = new File(jsonPath);
JsonTool jsonTool = new JsonTool();
String jsonString = jsonTool.readString(jsonFile);
Json json = jsonTool.parseJson(jsonString);
System.out.println(json.size());
System.out.println(json.toString);
```


## 许可（License）：

---

License :
 [Apache License (Version 2.0)](http://www.apache.org/licenses/)

---