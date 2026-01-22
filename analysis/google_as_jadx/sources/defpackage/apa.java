package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: apa  reason: default package */
/* loaded from: classes.dex */
public final class apa {
    public static final apa a = xm.d(new LinkedHashMap());
    public final Map b;

    public apa(apa apaVar) {
        ogo.e(apaVar, "other");
        this.b = new HashMap(apaVar.b);
    }

    public static final apa a(byte[] bArr) {
        boolean z;
        Object obj;
        ogo.e(bArr, "bytes");
        int length = bArr.length;
        if (length <= 10240) {
            if (length == 0) {
                return a;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                byte[] bArr2 = new byte[2];
                byteArrayInputStream.read(bArr2);
                if (bArr2[0] == -84 && bArr2[1] == -19) {
                    z = true;
                } else {
                    z = false;
                }
                byteArrayInputStream.reset();
                if (z) {
                    ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    int readInt = objectInputStream.readInt();
                    for (int i = 0; i < readInt; i++) {
                        String readUTF = objectInputStream.readUTF();
                        ogo.d(readUTF, "readUTF()");
                        linkedHashMap.put(readUTF, objectInputStream.readObject());
                    }
                    ogl.B(objectInputStream, null);
                } else {
                    DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                    short readShort = dataInputStream.readShort();
                    if (readShort == -21521) {
                        short readShort2 = dataInputStream.readShort();
                        if (readShort2 == 1) {
                            int readInt2 = dataInputStream.readInt();
                            for (int i2 = 0; i2 < readInt2; i2++) {
                                byte readByte = dataInputStream.readByte();
                                if (readByte == 0) {
                                    obj = null;
                                } else if (readByte == 1) {
                                    obj = Boolean.valueOf(dataInputStream.readBoolean());
                                } else if (readByte == 2) {
                                    obj = Byte.valueOf(dataInputStream.readByte());
                                } else if (readByte == 3) {
                                    obj = Integer.valueOf(dataInputStream.readInt());
                                } else if (readByte == 4) {
                                    obj = Long.valueOf(dataInputStream.readLong());
                                } else if (readByte == 5) {
                                    obj = Float.valueOf(dataInputStream.readFloat());
                                } else if (readByte == 6) {
                                    obj = Double.valueOf(dataInputStream.readDouble());
                                } else if (readByte == 7) {
                                    obj = dataInputStream.readUTF();
                                } else if (readByte == 8) {
                                    int readInt3 = dataInputStream.readInt();
                                    Boolean[] boolArr = new Boolean[readInt3];
                                    for (int i3 = 0; i3 < readInt3; i3++) {
                                        boolArr[i3] = Boolean.valueOf(dataInputStream.readBoolean());
                                    }
                                    obj = (Serializable) boolArr;
                                } else if (readByte == 9) {
                                    int readInt4 = dataInputStream.readInt();
                                    Byte[] bArr3 = new Byte[readInt4];
                                    for (int i4 = 0; i4 < readInt4; i4++) {
                                        bArr3[i4] = Byte.valueOf(dataInputStream.readByte());
                                    }
                                    obj = (Serializable) bArr3;
                                } else if (readByte == 10) {
                                    int readInt5 = dataInputStream.readInt();
                                    Integer[] numArr = new Integer[readInt5];
                                    for (int i5 = 0; i5 < readInt5; i5++) {
                                        numArr[i5] = Integer.valueOf(dataInputStream.readInt());
                                    }
                                    obj = (Serializable) numArr;
                                } else if (readByte == 11) {
                                    int readInt6 = dataInputStream.readInt();
                                    Long[] lArr = new Long[readInt6];
                                    for (int i6 = 0; i6 < readInt6; i6++) {
                                        lArr[i6] = Long.valueOf(dataInputStream.readLong());
                                    }
                                    obj = (Serializable) lArr;
                                } else if (readByte == 12) {
                                    int readInt7 = dataInputStream.readInt();
                                    Float[] fArr = new Float[readInt7];
                                    for (int i7 = 0; i7 < readInt7; i7++) {
                                        fArr[i7] = Float.valueOf(dataInputStream.readFloat());
                                    }
                                    obj = (Serializable) fArr;
                                } else if (readByte == 13) {
                                    int readInt8 = dataInputStream.readInt();
                                    Double[] dArr = new Double[readInt8];
                                    for (int i8 = 0; i8 < readInt8; i8++) {
                                        dArr[i8] = Double.valueOf(dataInputStream.readDouble());
                                    }
                                    obj = (Serializable) dArr;
                                } else if (readByte == 14) {
                                    int readInt9 = dataInputStream.readInt();
                                    String[] strArr = new String[readInt9];
                                    for (int i9 = 0; i9 < readInt9; i9++) {
                                        String readUTF2 = dataInputStream.readUTF();
                                        if (true == ogo.i(readUTF2, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                                            readUTF2 = null;
                                        }
                                        strArr[i9] = readUTF2;
                                    }
                                    obj = (Serializable) strArr;
                                } else {
                                    throw new IllegalStateException(a.ak(readByte, "Unsupported type "));
                                }
                                String readUTF3 = dataInputStream.readUTF();
                                ogo.d(readUTF3, "key");
                                linkedHashMap.put(readUTF3, obj);
                            }
                            ogl.B(dataInputStream, null);
                        } else {
                            throw new IllegalStateException(a.ak(readShort2, "Unsupported version number: "));
                        }
                    } else {
                        throw new IllegalStateException(a.ak(readShort, "Magic number doesn't match: "));
                    }
                }
            } catch (IOException e) {
                String str = apb.a;
                apt.b();
                Log.e(str, "Error in Data#fromByteArray: ", e);
            } catch (ClassNotFoundException e2) {
                String str2 = apb.a;
                apt.b();
                Log.e(str2, "Error in Data#fromByteArray: ", e2);
            }
            return new apa(linkedHashMap);
        }
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    public final String b(String str) {
        Object obj = this.b.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean c(String str, Class cls) {
        Object obj = this.b.get(str);
        if (obj != null && cls.isAssignableFrom(obj.getClass())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean i;
        if (this == obj) {
            return true;
        }
        if (obj == null || !ogo.i(getClass(), obj.getClass())) {
            return false;
        }
        apa apaVar = (apa) obj;
        Map map = this.b;
        Map map2 = apaVar.b;
        Set<String> keySet = map.keySet();
        if (!ogo.i(keySet, map2.keySet())) {
            return false;
        }
        for (String str : keySet) {
            Object obj2 = this.b.get(str);
            Object obj3 = apaVar.b.get(str);
            if (obj2 != null && obj3 != null) {
                if (obj2 instanceof Object[]) {
                    Object[] objArr = (Object[]) obj2;
                    if (obj3 instanceof Object[]) {
                        i = obr.aN(objArr, (Object[]) obj3);
                        if (i) {
                            return false;
                        }
                    }
                }
                i = ogo.i(obj2, obj3);
                if (i) {
                }
            } else if (obj2 != obj3) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i = 0;
        for (Map.Entry entry : this.b.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Object[]) {
                hashCode = Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value);
            } else {
                hashCode = entry.hashCode();
            }
            i += hashCode;
        }
        return i * 31;
    }

    public final String toString() {
        return "Data {" + obr.aE(this.b.entrySet(), null, null, null, 0, null, aoz.a, 31) + "}";
    }

    public apa(Map map) {
        this.b = new HashMap(map);
    }
}
