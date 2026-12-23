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

    private Object get(String key, Object value, boolean isJson) {
        return get(this, key, value, isJson);
    }

    private Object get(Json json, String key, Object value, boolean isJson) {
        if (null != json) {
            Set<Entry<Object, Object>> entrySet = json.getMap().entrySet();
            for (Iterator<Entry<Object, Object>> iterator = entrySet.iterator(); iterator.hasNext(); ) {
                Entry<Object, Object> entry = iterator.next();
                Object object = entry.getKey();
                String k;
                if (null != object) {
                    k = object.toString();
                } else {
                    k = null;
                }
                Object v = entry.getValue();
//                System.out.println("j82:" + k + "/" + v);
                if (Objects.equals(key, k)) {
                    if (isJson) {
                        return json;
                    } else {
//                        System.out.println("j87:" + v);
                        return v;
                    }
                } else {
                    if (v instanceof Json) {
                        Json j = (Json) v;
//                        System.out.println("j93:" + j);
                        return get(j, key, value, isJson);
                    } else if (v instanceof JsonArray) {
                        JsonArray jsonArray = (JsonArray) v;
                        if (jsonArray.getList().contains(value)) {
                            if (isJson) {
                                return json;
                            } else {
                                return jsonArray;
                            }
                        }
                    } else {
                        if (Objects.equals(value, v)) {
                            if (isJson) {
                                return json;
                            } else {
//                                System.out.println("j109:" + v);
                                return v;
                            }
                        }
                    }
                }
            }
        }
        return null;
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
        Object object = get(null, value, false);
        if (object instanceof String) {
            return object.toString();
        }
        return null;
    }

    public Object getValue(String key) {
        return get(key, null, false);
    }

    public Json getJsonFromValue(Object value) {
        return toJson(get(null, value, true));
    }

    public Json getJson(String key) {
        return toJson(get(key, null, true));
    }

    public JsonArray getJsonArrayFromValue(Object value) {
        return toJsonArray(get(null, value, false));
    }

    public JsonArray getJsonArray(String key) {
        return toJsonArray(get(key, null, false));
    }

    public int getSize() {
        return getMap().size();
    }

    public Json toJson(Object object) {
        if (object instanceof Json) {
            return (Json) object;
        }
        return null;
    }

    public JsonArray toJsonArray(Object object) {
        if (object instanceof JsonArray) {
            return (JsonArray) object;
        }
        return null;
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
