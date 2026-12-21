package cn.imaginary.toolkit.object.json;

import cn.imaginary.toolkit.object.Json;

import java.util.ArrayList;

public class JsonArray {
    private ArrayList<Object> list;

    private JsonObject jsonObject = new JsonObject();

    public void setList(ArrayList<Object> arrayList) {
        list = arrayList;
    }

    public ArrayList<Object> getList() {
        if (null == list) {
            list = new ArrayList<>();
        }
        return list;
    }

    public void add(Object item) {
        add(-1, item);
    }

    public void add(int index, Object item) {
        if (null != item) {
            if (item instanceof Object[]) {
                if (index == -1) {
                    add((Object[]) item);
                } else {
                    add(index, (Object[]) item);
                }
            } else if (item instanceof int[]) {
                if (index == -1) {
                    add((int[]) item);
                } else {
                    add(index, (int[]) item);
                }
            } else if (item instanceof long[]) {
                if (index == -1) {
                    add((long[]) item);
                } else {
                    add(index, (long[]) item);
                }
            } else if (item instanceof double[]) {
                if (index == -1) {
                    add((double[]) item);
                } else {
                    add(index, (double[]) item);
                }
            } else if (item instanceof float[]) {
                if (index == -1) {
                    add((float[]) item);
                } else {
                    add(index, (float[]) item);
                }
            } else if (item instanceof char[]) {
                if (index == -1) {
                    add((char[]) item);
                } else {
                    add(index, (char[]) item);
                }
            } else if (item instanceof byte[]) {
                if (index == -1) {
                    add((byte[]) item);
                } else {
                    add(index, (byte[]) item);
                }
            } else if (item instanceof short[]) {
                if (index == -1) {
                    add((short[]) item);
                } else {
                    add(index, (short[]) item);
                }
            } else if (item instanceof boolean[]) {
                if (index == -1) {
                    add((boolean[]) item);
                } else {
                    add(index, (boolean[]) item);
                }
            } else {
                item = jsonObject.toJsonObject(item);
                if (index == -1) {
                    getList().add(item);
                } else {
                    getList().add(index, item);
                }
            }
        }
    }

    public void add(ArrayList<Object> arrayList) {
        add(-1, arrayList);
    }

    public void add(int index, ArrayList<Object> arrayList) {
        if (null != arrayList) {
            if (index == -1) {
                add(arrayList.toArray());
            } else {
                add(index, arrayList.toArray());
            }
        }
    }

    public void add(Object[] array) {
        add(-1, array);
    }

    public void add(int index, Object[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(int[] array) {
        add(-1, array);
    }

    public void add(int index, int[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(long[] array) {
        add(-1, array);
    }

    public void add(int index, long[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(double[] array) {
        add(-1, array);
    }

    public void add(int index, double[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(float[] array) {
        add(-1, array);
    }

    public void add(int index, float[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(char[] array) {
        add(-1, array);
    }

    public void add(int index, char[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(byte[] array) {
        add(-1, array);
    }

    public void add(int index, byte[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(short[] array) {
        add(-1, array);
    }

    public void add(int index, short[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public void add(boolean[] array) {
        add(-1, array);
    }

    public void add(int index, boolean[] array) {
        if (null != array) {
            for (int i = 0; i < array.length; i++) {
                add(index, array[i]);
            }
        }
    }

    public boolean contains(Object item) {
        return getList().contains(item);
    }

    public Object get(int index) {
        return getList().get(index);
    }

    public int indexOf(Object item) {
        return getList().indexOf(item);
    }

    public int lastIndexOf(Object item) {
        return getList().lastIndexOf(item);
    }

    public void remove(int index) {
        getList().remove(index);
    }

    public void remove(Object item) {
        getList().remove(item);
    }

    @Override
    public String toString() {
        ArrayList<Object> list = getList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Json.Open_Bracket);
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                stringBuilder.append(Json.Comma).append(Json.Space);
            }
            stringBuilder.append(list.get(i));
        }
        stringBuilder.append(Json.Close_Bracket);
        return stringBuilder.toString();
    }
}
