package cn.imaginary.toolkit.object.json;

import cn.imaginary.toolkit.object.Json;

public class JsonObject {
    public Object toJsonObject(Object value) {
//        System.out.println("jo22:" + value);
        if (null != value) {
            if (value instanceof Boolean || value instanceof Number || value instanceof Json) {
                return value;
            } else if (value.getClass().isArray()) {
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(value);
                return jsonArray;
            } else {
                return value;
            }
        } else {
            return Json.Null_Json;
        }
    }
}
