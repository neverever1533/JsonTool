package cn.imaginary.toolkit;

import cn.imaginary.toolkit.object.Json;
import cn.imaginary.toolkit.object.json.JsonArray;

import javaev.io.StreamTool;

import java.io.*;
import java.util.*;

public class JsonTool {
    public static String Close_Brace_Replace = "&cbrace;";
    public static String Close_Bracket_Replace = "&cbracket;";
    public static String Colon_Replace = "&colon;";
    public static String Comma_Replace = "&comma;";
    public static String Open_Brace_Replace = "&obrace;";
    public static String Open_Bracket_Replace = "&obracket;";
    public static String Quotation_Replace = "&quot;";
    public static String Apostrophe_Replace = "&apos;";

    private String tabs = "\t";
    private String carriageReturn = "\r";
    private String carriageReturn_And_LineFeed = "\r\n";
    private String line_separator = System.lineSeparator();
    private String trim = "";

    private StreamTool streamTool = new StreamTool();

    public String readString(File file) {
        return streamTool.readString(file);
    }

    public void writeString(String string, File file) {
        streamTool.writeString(string, file);
    }

    public String toString(String key) {
        String k = toString(key, Quotation_Replace, Json.Quotation);
        k = toString(k, Colon_Replace, Json.Colon);
        k = toString(k, Comma_Replace, Json.Comma);
        k = toString(k, Open_Brace_Replace, Json.Open_Brace);
        k = toString(k, Open_Bracket_Replace, Json.Open_Bracket);
        k = toString(k, Close_Brace_Replace, Json.Close_Brace);
        k = toString(k, Close_Bracket_Replace, Json.Close_Bracket);
        return k;
    }

    public String toJsonString(String key) {
//        System.out.println("jo39:" + key);
        String k = toString(key, Json.Quotation, Quotation_Replace);
        k = toString(k, Json.Colon, Colon_Replace);
        k = toString(k, Json.Comma, Comma_Replace);
        k = toString(k, Json.Open_Brace, Open_Brace_Replace);
        k = toString(k, Json.Open_Bracket, Open_Bracket_Replace);
        k = toString(k, Json.Close_Brace, Close_Brace_Replace);
        k = toString(k, Json.Close_Bracket, Close_Bracket_Replace);
//        System.out.println("j047:" + k);
        return k;
    }

    private String toString(String key, String regex, String replacement) {
        if (null != key && null != regex && null != replacement) {
            if (key.contains(regex)) {
                return key.replaceAll(regex, replacement);
            }
        }
        return key;
    }

    private void addTabs(StringBuffer stringBuffer, int level) {
        if (null != stringBuffer && level > 0) {
            for (int i = 0; i < level; i++) {
                stringBuffer.append(tabs);
            }
        }
    }

    public String format(String string) {
        if (null != string) {
            StringBuffer stringBuffer = new StringBuffer();
            char sign;
            int level = 0;
            for (int i = 0, iLength = string.length(); i < iLength; i++) {
                sign = string.charAt(i);
                switch (sign) {
                    case '{':
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        level++;
                        stringBuffer.append(sign);
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        break;
                    case '[':
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        level++;
                        stringBuffer.append(sign);
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        break;
                    case ',':
                        stringBuffer.append(sign);
                        stringBuffer.append(Json.Space);
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        break;
                    case ']':
                        level--;
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        stringBuffer.append(sign);
                        break;
                    case '}':
                        level--;
                        stringBuffer.append(carriageReturn_And_LineFeed);
                        addTabs(stringBuffer, level);
                        stringBuffer.append(sign);
                        break;
                    case ':':
                        stringBuffer.append(Json.Space);
                        stringBuffer.append(sign);
                        stringBuffer.append(Json.Space);
                        break;
                    default:
                        stringBuffer.append(sign);
                        break;
                }
            }
            string = stringBuffer.toString();
        }
        return string;
    }

    public String trimJsonString(String string) {
        if (null != string) {
            String regex;
            regex = "\\s*(\\})\\s*";
            String replacement = "$1";
            string = toString(string, regex, replacement);
            regex = "\\s*(\\])\\s*";
            string = toString(string, regex, replacement);
            regex = "\\s*(:)\\s*";
            string = toString(string, regex, replacement);
            regex = "\\s*(,)\\s*";
            string = toString(string, regex, replacement);
            regex = "\\s*(\\{)\\s*";
            string = toString(string, regex, replacement);
            regex = "\\s*(\\[)\\s*";
            string = toString(string, regex, replacement);
        }
        return string;
    }

    public boolean checkJson(String string) {
        if (null != string) {
            ArrayList<Integer> list_brace_open = new ArrayList<>();
            ArrayList<Integer> list_brace_close = new ArrayList<>();
            ArrayList<Integer> list_bracket_open = new ArrayList<>();
            ArrayList<Integer> list_bracket_close = new ArrayList<>();
            for (int i = 0; i < string.length(); i++) {
                String tag = String.valueOf(string.charAt(i));
                if (tag.equals(Json.Open_Brace)) {
                    list_brace_open.add(i);
//                    System.out.println(tag + ":" + i);
                } else if (tag.equals(Json.Close_Brace)) {
                    list_brace_close.add(i);
//                    System.out.println(tag + ":" + i);
                } else if (tag.equals(Json.Open_Bracket)) {
                    list_bracket_open.add(i);
//                    System.out.println(tag + ":" + i);
                } else if (tag.equals(Json.Close_Bracket)) {
                    list_bracket_close.add(i);
//                    System.out.println(tag + ":" + i);
                }
            }
            if (list_brace_open.get(0) < list_bracket_open.get(0)) {
                if (list_brace_open.size() == list_brace_close.size()) {
                    return true;
                }
            } else {
                if (list_bracket_open.size() == list_bracket_close.size()) {
                    return true;
                }
            }
        }
        return false;
    }

    public Json parseJson(String string) {
//        System.out.println("jt219:" + string);
        if (null != string) {
//            string = string.trim();
            if (string.startsWith(Json.Open_Brace) && string.endsWith(Json.Close_Brace)) {
                string = string.substring(1, string.length() - 1);
            } else {
                int prefix_Brace = string.indexOf(Json.Open_Brace);
                int suffix_Brace = string.lastIndexOf(Json.Close_Brace);
                if (prefix_Brace != -1 && suffix_Brace != -1 && prefix_Brace < suffix_Brace) {
                    string = string.substring(prefix_Brace + 1, suffix_Brace);
                } else {
                    return null;
                }
            }
            Json json = new Json();
//            System.out.println("json info:" + string);
            int level_brace = 0;
            int level_bracket = 0;
            for (int i = 0; i < string.length(); i++) {
                String str = string.substring(i);
                if (str.startsWith(Json.Colon)) {
                    int suffix_quotation = string.lastIndexOf(Json.Quotation, i);
                    int prefix_quotation = string.lastIndexOf(Json.Quotation, suffix_quotation - 1);
                    if (prefix_quotation != -1 && suffix_quotation != -1) {
//                        System.out.println("quotation:" + prefix_quotation + "/" + suffix_quotation);
                        String key = string.substring(prefix_quotation, suffix_quotation + 1);
                        key = parseJsonObject(key).toString();
                        String object = str.substring(1);
//                        System.out.println("obj:" + object);
                        String value = trim;
                        for (int j = 0; j < object.length(); j++) {
                            String obj = object.substring(j);
                            if (object.startsWith(Json.Open_Brace)) {
                                if (obj.startsWith(Json.Open_Brace)) {
                                    level_brace++;
                                } else if (obj.startsWith(Json.Close_Brace)) {
                                    level_brace--;
                                }
                                if (level_brace == 0) {
                                    value = object.substring(0, j + 1);
                                    json.add(key, parseJson(value));
//                                    System.out.println("parse json:" + key + "/" + value);
                                    break;
                                }
                            } else if (object.startsWith(Json.Open_Bracket)) {
                                if (obj.startsWith(Json.Open_Bracket)) {
                                    level_bracket++;
                                } else if (obj.startsWith(Json.Close_Bracket)) {
                                    level_bracket--;
                                }
                                if (level_bracket == 0) {
                                    value = object.substring(0, j + 1);
                                    json.add(key, parseJsonArray(value));
//                                    System.out.println("parse json array:" + key + "/" + value);
                                    break;
                                }
                            } else {
                                int index_comma = object.indexOf(Json.Comma);
                                if (index_comma != -1) {
                                    value = object.substring(0, index_comma);
                                } else {
                                    value = object;
                                }
                                json.add(key, parseJsonObject(value));
//                                System.out.println("parse object:" + key + "/" + value);
                                break;
                            }
                        }
                        if (!key.isEmpty() && !value.isEmpty()) {
                            i = string.indexOf(value, string.indexOf(key)) + value.length() + 1;
                        }
                    }
                }
            }
            return json;
        }
        return null;
    }

    public JsonArray parseJsonArray(String string) {
        if (null != string) {
            if (string.startsWith(Json.Open_Bracket) && string.endsWith(Json.Close_Bracket)) {
                string = string.substring(1, string.length() - 1);
            } else {
                int prefix_Bracket = string.indexOf(Json.Open_Bracket);
                int suffix_Bracket = string.lastIndexOf(Json.Close_Bracket);
                if (prefix_Bracket != -1 && suffix_Bracket != -1 && prefix_Bracket < suffix_Bracket) {
                    string = string.substring(prefix_Bracket + 1, suffix_Bracket);
                } else {
                    return null;
                }
            }
//            System.out.println("array info:" + string);
            JsonArray jsonArray = new JsonArray();
            int level_brace = 0;
            int level_bracket = 0;
            for (int i = 0; i < string.length(); i++) {
                String str = string.substring(i);
                String object;
                if (str.startsWith(Json.Comma)) {
                    object = str.substring(1);
                } else {
                    object = str;
                }
//                System.out.println("array:" + object);
                String value = trim;
                for (int j = 0; j < object.length(); j++) {
                    String obj = object.substring(j);
                    if (object.startsWith(Json.Open_Brace)) {
                        if (obj.startsWith(Json.Open_Brace)) {
                            level_brace++;
                        } else if (obj.startsWith(Json.Close_Brace)) {
                            level_brace--;
                        }
                        if (level_brace == 0) {
                            value = object.substring(0, j + 1);
//                            System.out.println("json item:" + value);
                            jsonArray.add(parseJson(value));
                            break;
                        }
                    } else if (object.startsWith(Json.Open_Bracket)) {
                        if (obj.startsWith(Json.Open_Bracket)) {
                            level_bracket++;
                        } else if (obj.startsWith(Json.Close_Bracket)) {
                            level_bracket--;
                        }
                        if (level_bracket == 0) {
                            value = object.substring(0, j + 1);
//                            System.out.println("array item:" + value);
                            jsonArray.add(parseJsonArray(value));
                            break;
                        }
                    } else {
                        int index_comma = object.indexOf(Json.Comma);
                        if (index_comma != -1) {
                            value = object.substring(0, index_comma);
                        } else {
                            value = object;
                        }
                        jsonArray.add(parseJsonObject(value));
                        break;
                    }
                }
                if (!value.isEmpty()) {
//                    System.out.println("item:" + value);
                    i = string.indexOf(value) + value.length();
                }
            }
            return jsonArray;
        }
        return null;
    }

    public Object parseJsonObject(String string) {
        Object object;
        if (null != string) {
            String regex_int = "-*\\d+";
            String regex_float = "-*\\d+\\.\\d+f*";
            if (string.startsWith(Json.Apostrophe) && string.endsWith(Json.Apostrophe) || (string.startsWith(Json.Quotation) && string.endsWith(Json.Quotation))) {
                string = string.substring(1, string.length() - 1);
            }
//            if (string.equalsIgnoreCase(Json.Null_Json)) {
//                object = null;
//            } else if (string.equalsIgnoreCase(Json.True_Json) || string.equalsIgnoreCase(Json.False_Json)) {
            if (string.equalsIgnoreCase(Json.True_Json) || string.equalsIgnoreCase(Json.False_Json)) {
                object = Boolean.parseBoolean(string.toLowerCase());
            } else if (string.matches(regex_float)) {
                object = Float.parseFloat(string);
            } else if (string.matches(regex_int)) {
                long temp = Long.parseLong(string);
                if (temp < Integer.MAX_VALUE && temp > Integer.MIN_VALUE) {
                    object = Integer.parseInt(string);
                } else {
                    object = temp;
                }
            } else {
                object = string;
            }
        } else {
            object = Json.Null_Json;
        }
        return object;
    }

    private ArrayList<Object> get(Json json, String key, Object value, boolean isJson) {
        if (null != json) {
            ArrayList<Object> arrayList = new ArrayList<>();
            Set<Map.Entry<Object, Object>> entrySet = json.getMap().entrySet();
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
//                System.out.println("j82:" + k + "/" + v);
                if (Objects.equals(key, k)) {
                    if (isJson) {
                        arrayList.add(json);
                    } else {
//                        System.out.println("j87:" + v);
                        arrayList.add(v);
                    }
                } else {
                    if (v instanceof Json) {
                        Json j = (Json) v;
//                        System.out.println("j93:" + j);
                        ArrayList<Object> alist = get(j, key, value, isJson);
                        arrayList.addAll(alist);
                    } else if (v instanceof JsonArray) {
                        JsonArray jsonArray = (JsonArray) v;
                        if (jsonArray.getList().contains(value)) {
                            if (isJson) {
                                arrayList.add(json);
                            } else {
                                arrayList.add(jsonArray);
                            }
                        }
                    } else {
                        if (Objects.equals(value, v)) {
                            if (isJson) {
                                arrayList.add(json);
                            } else {
//                                System.out.println("j109:" + v);
                                arrayList.add(v);
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public ArrayList<Object> getKey(Json json, Object value) {
        return get(json, null, value, false);
    }

    public ArrayList<Object> getValue(Json json, String key) {
        return get(json, key, null, false);
    }

    public ArrayList<Object> getJsonFromValue(Json json, Object value) {
        return get(json, null, value, true);
    }

    public ArrayList<Object> getJson(Json json, String key) {
        return get(json, key, null, true);
    }

    public ArrayList<Object> getJsonArrayFromValue(Json json, Object value) {
        return get(json, null, value, false);
    }

    public ArrayList<Object> getJsonArray(Json json, String key) {
        return get(json, key, null, false);
    }
}
