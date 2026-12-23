package cn.imaginary.toolkit.object;

import cn.imaginary.toolkit.object.json.JsonArray;
import cn.imaginary.toolkit.object.json.JsonObject;

import java.util.*;
import java.util.Map.Entry;

public class Json {
    public static String Close_Brace = "}";
    public static String Close_Bracket = "]";
    public static String Colon = ":";
    public static String Comma = ",";
    public static String Open_Brace = "{";
    public static String Open_Bracket = "[";
    public static String Quotation = "\"";
    public static String Space = " ";
    public static String Apostrophe = "'";
    public static String Null_Json = "null";
    public static String True_Json = "true";
    public static String False_Json = "false";

    private LinkedHashMap map;

    JsonObject jsonObject = new JsonObject();

    public Json() {
    }

    public Json(String key, Object value) {
        add(key, value);
    }

    public void add(String key, Object value) {
        if (null != key) {
//            System.out.println("j31:" + key + "/" + value);
            getMap().put(key, jsonObject.toJsonObject(value));
        }
    }

    public void remove(String key) {
        getMap().remove(key);
    }

    public void remove(String key, Object value) {
        getMap().remove(key, value);
    }

    public void replace(String key, Object value) {
        getMap().replace(key, value);
    }

    public void replace(String key, Object oldValue, Object newValue) {
        getMap().replace(key, oldValue, newValue);
    }

    public boolean containsKey(String key) {
        return getMap().containsKey(key);
    }

    public boolean containsValue(Object value) {
        return getMap().containsValue(value);
    }

    public void setMap(LinkedHashMap<Object, Object> map) {
        this.map = map;
    }

    public LinkedHashMap<Object, Object> getMap() {
        if (null == map) {
            map = new LinkedHashMap();
        }
        return map;
    }

    public String getKey(Object value) {
        LinkedHashMap<Object, Object> map = getMap();
        if (map.containsValue(value)) {
            Set<Map.Entry<Object, Object>> entrySet = map.entrySet();
            for (Iterator<Map.Entry<Object, Object>> iterator = entrySet.iterator(); iterator.hasNext(); ) {
                Map.Entry<Object, Object> entry = iterator.next();
                Object object = entry.getKey();
                String k;
                if (null != object) {
                    k = object.toString();
                } else {
                    k = null;
                }
                Object v = entry.getValue();
                if (Objects.equals(value, v)) {
                    return k;
                }
            }
        }
        return null;
    }

    public Object getValue(String key) {
        return getMap().get(key);
    }

    public int getSize() {
        return getMap().size();
    }

    @Override
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Open_Brace);
        Set<Entry<Object, Object>> enSet = getMap().entrySet();
        int p = 0;
        Entry<Object, Object> entry;
        Object key;
        Object value;
        String hex = "(0x)?\\p{XDigit}+";
        for (Iterator<Entry<Object, Object>> iterator = enSet.iterator(); iterator.hasNext(); ) {
            entry = iterator.next();
            if (null != entry) {
                if (p != 0) {
                    stringBuffer.append(Comma);
                    stringBuffer.append(Space);
                }
                p++;
                key = entry.getKey();
                stringBuffer.append(Quotation);
                stringBuffer.append(key);
                stringBuffer.append(Quotation);
                stringBuffer.append(Colon);
                value = entry.getValue();
                if (null != value) {
                    if (value instanceof Character) {
                        stringBuffer.append(Apostrophe);
                        stringBuffer.append(value);
                        stringBuffer.append(Apostrophe);
                    } else if (value instanceof String) {
                        if (value.equals(Null_Json) || value.toString().matches(hex)) {
                            stringBuffer.append(value);
                        } else {
                            stringBuffer.append(Quotation);
                            stringBuffer.append(value);
                            stringBuffer.append(Quotation);
                        }
                    } else if (value instanceof JsonObject) {
                        stringBuffer.append(value.toString());
                    } else if (value instanceof JsonArray) {
                        stringBuffer.append(value.toString());
                    } else if (value.getClass().isArray()) {
                        JsonArray jsonArray = new JsonArray();
                        jsonArray.add(value);
                        stringBuffer.append(jsonArray.toString());
                    } else {
                        stringBuffer.append(value);
                    }
                }
            }
        }
        stringBuffer.append(Close_Brace);
        return stringBuffer.toString();
    }
}