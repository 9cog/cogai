package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.EdgeEffect;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;
/* compiled from: PG */
/* renamed from: yf  reason: default package */
/* loaded from: classes.dex */
public class yf {
    public static float a(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    public static EdgeEffect c(Context context, AttributeSet attributeSet) {
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static float d(float[] fArr, float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        int min = Math.min((int) (200.0f * f), 199);
        float f2 = f - (min * 0.005f);
        float f3 = fArr[min];
        return f3 + ((f2 / 0.005f) * (fArr[min + 1] - f3));
    }

    public static Object e(agh aghVar, String str, oei oeiVar) {
        Object a = aghVar.a(str, ahe.a, oeiVar);
        if (a == oeq.a) {
            return a;
        }
        return ocn.a;
    }

    public static String f(String str) {
        return a.am(str, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '", "')");
    }

    public static /* synthetic */ man g(oeo oeoVar, ofx ofxVar) {
        oki okiVar = oki.a;
        ogo.e(oeoVar, "context");
        ogo.e(okiVar, "start");
        return kr.y(new apl(oeoVar, okiVar, ofxVar, 0));
    }

    public static byte[] h(apa apaVar) {
        int i;
        String str;
        Double d;
        double d2;
        Float f;
        float f2;
        Long l;
        long j;
        Integer num;
        int i2;
        Byte b;
        byte b2;
        Boolean bool;
        boolean z;
        ogo.e(apaVar, "data");
        int i3 = 0;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeShort(-21521);
            int i4 = 1;
            dataOutputStream.writeShort(1);
            dataOutputStream.writeInt(apaVar.b.size());
            for (Map.Entry entry : apaVar.b.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    dataOutputStream.writeByte(i3);
                } else if (value instanceof Boolean) {
                    dataOutputStream.writeByte(i4);
                    dataOutputStream.writeBoolean(((Boolean) value).booleanValue());
                } else if (value instanceof Byte) {
                    dataOutputStream.writeByte(2);
                    dataOutputStream.writeByte(((Number) value).byteValue());
                } else if (value instanceof Integer) {
                    dataOutputStream.writeByte(3);
                    dataOutputStream.writeInt(((Number) value).intValue());
                } else if (value instanceof Long) {
                    dataOutputStream.writeByte(4);
                    dataOutputStream.writeLong(((Number) value).longValue());
                } else if (value instanceof Float) {
                    dataOutputStream.writeByte(5);
                    dataOutputStream.writeFloat(((Number) value).floatValue());
                } else if (value instanceof Double) {
                    dataOutputStream.writeByte(6);
                    dataOutputStream.writeDouble(((Number) value).doubleValue());
                } else if (value instanceof String) {
                    dataOutputStream.writeByte(7);
                    dataOutputStream.writeUTF((String) value);
                } else if (value instanceof Object[]) {
                    Object[] objArr = (Object[]) value;
                    Class<?> cls = objArr.getClass();
                    int i5 = ogx.a;
                    ogj ogjVar = new ogj(cls);
                    int i6 = 11;
                    int i7 = 10;
                    int i8 = 8;
                    if (ogo.i(ogjVar, new ogj(Boolean[].class))) {
                        i = 8;
                    } else if (ogo.i(ogjVar, new ogj(Byte[].class))) {
                        i = 9;
                    } else if (ogo.i(ogjVar, new ogj(Integer[].class))) {
                        i = 10;
                    } else if (ogo.i(ogjVar, new ogj(Long[].class))) {
                        i = 11;
                    } else if (ogo.i(ogjVar, new ogj(Float[].class))) {
                        i = 12;
                    } else if (ogo.i(ogjVar, new ogj(Double[].class))) {
                        i = 13;
                    } else if (ogo.i(ogjVar, new ogj(String[].class))) {
                        i = 14;
                    } else {
                        throw new IllegalArgumentException("Unsupported value type ".concat(String.valueOf(new ogj(objArr.getClass()).b())));
                    }
                    dataOutputStream.writeByte(i);
                    int length = objArr.length;
                    dataOutputStream.writeInt(length);
                    int i9 = 0;
                    while (i9 < length) {
                        Object obj = objArr[i9];
                        if (i == i8) {
                            if (obj instanceof Boolean) {
                                bool = (Boolean) obj;
                            } else {
                                bool = null;
                            }
                            if (bool != null) {
                                z = bool.booleanValue();
                            } else {
                                z = false;
                            }
                            dataOutputStream.writeBoolean(z);
                        } else if (i == 9) {
                            if (obj instanceof Byte) {
                                b = (Byte) obj;
                            } else {
                                b = null;
                            }
                            if (b != null) {
                                b2 = b.byteValue();
                            } else {
                                b2 = 0;
                            }
                            dataOutputStream.writeByte(b2);
                        } else if (i == i7) {
                            if (obj instanceof Integer) {
                                num = (Integer) obj;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                i2 = num.intValue();
                            } else {
                                i2 = 0;
                            }
                            dataOutputStream.writeInt(i2);
                        } else if (i == i6) {
                            if (obj instanceof Long) {
                                l = (Long) obj;
                            } else {
                                l = null;
                            }
                            if (l != null) {
                                j = l.longValue();
                            } else {
                                j = 0;
                            }
                            dataOutputStream.writeLong(j);
                        } else if (i == 12) {
                            if (obj instanceof Float) {
                                f = (Float) obj;
                            } else {
                                f = null;
                            }
                            if (f != null) {
                                f2 = f.floatValue();
                            } else {
                                f2 = 0.0f;
                            }
                            dataOutputStream.writeFloat(f2);
                        } else if (i == 13) {
                            if (obj instanceof Double) {
                                d = (Double) obj;
                            } else {
                                d = null;
                            }
                            if (d != null) {
                                d2 = d.doubleValue();
                            } else {
                                d2 = 0.0d;
                            }
                            dataOutputStream.writeDouble(d2);
                        } else {
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                            }
                            dataOutputStream.writeUTF(str);
                        }
                        i9++;
                        i8 = 8;
                        i6 = 11;
                        i7 = 10;
                    }
                } else {
                    Class<?> cls2 = value.getClass();
                    int i10 = ogx.a;
                    throw new IllegalArgumentException("Unsupported value type ".concat(String.valueOf(new ogj(cls2).c())));
                }
                dataOutputStream.writeUTF(str2);
                i3 = 0;
                i4 = 1;
            }
            dataOutputStream.flush();
            if (dataOutputStream.size() <= 10240) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ogl.B(dataOutputStream, null);
                ogo.d(byteArray, "{\n                ByteAr…          }\n            }");
                return byteArray;
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e) {
            String str3 = apb.a;
            apt.b();
            Log.e(str3, "Error in Data#toByteArray: ", e);
            return new byte[0];
        }
    }
}
