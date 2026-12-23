# JsonTool

Json for java.读写json文件，以及增删改查操作（替代JsonUtils）。


## 项目地址：
  https://github.com/neverever1533/JsonTool


## 特性：
- 支持Json文件的读写；
- 支持Json对象和Json数组的增删改查操作；
- 存储键值对时保持有序。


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

* 5. 从Json中查找数据：

1. 获取键和值：

```java
public ArrayList<Object> getKey(Json json, Object value){}
```

```java
public ArrayList<Object> getValue(Json json, String key){}
```

2. 获取所在Json：

```java
public ArrayList<Object> getJson(Json json, String key){}
```

```java
public ArrayList<Object> getJsonFromValue(Json json, Object value){}
```

3. 获取所在Json数组：

```java
public ArrayList<Object> getJsonArray(Json json, String key){}
```

```java
public ArrayList<Object> getJsonArrayFromValue(Json json, Object value){}
```

查找时，不存在则返回null。
若存在或结果为多个，则返回包含结果的list集合。


## 使用：

```java
String jsonPath = "test.json";
File jsonFile = new File(jsonPath);
JsonTool jsonTool = new JsonTool();
String jsonString = jsonTool.readString(jsonFile);
Json json = jsonTool.parseJson(jsonString);
String key = "name";
ArrayList<Object> valueList = jsonTool.getValue(key);
System.out.println(valueList);
ArrayList<Object> jsonList = jsonTool.getJson(key);
System.out.println(jsonList);
System.out.println(json.size());
System.out.println(json.toString);
```


## 许可（License）：

---

License :
 [Apache License (Version 2.0)](http://www.apache.org/licenses/)

---