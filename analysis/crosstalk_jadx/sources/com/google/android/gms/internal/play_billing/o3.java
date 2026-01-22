package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class o3 {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f6868a;

    static {
        char[] cArr = new char[80];
        f6868a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(m3 m3Var, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        d(m3Var, sb, 0);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(StringBuilder sb, int i10, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                b(sb, i10, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                b(sb, i10, str, entry);
            }
        } else {
            sb.append('\n');
            c(i10, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i11 = 1; i11 < str.length(); i11++) {
                    char charAt = str.charAt(i11);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                sb.append(m4.a(new b1(((String) obj).getBytes(o2.f6863b))));
                sb.append('\"');
            } else if (obj instanceof f1) {
                sb.append(": \"");
                sb.append(m4.a((f1) obj));
                sb.append('\"');
            } else if (obj instanceof g2) {
                sb.append(" {");
                d((g2) obj, sb, i10 + 2);
                sb.append("\n");
                c(i10, sb);
                sb.append("}");
            } else if (!(obj instanceof Map.Entry)) {
                sb.append(": ");
                sb.append(obj);
            } else {
                int i12 = i10 + 2;
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                b(sb, i12, "key", entry2.getKey());
                b(sb, i12, "value", entry2.getValue());
                sb.append("\n");
                c(i10, sb);
                sb.append("}");
            }
        }
    }

    private static void c(int i10, StringBuilder sb) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb.append(f6868a, 0, i11);
            i10 -= i11;
        }
    }

    private static void d(m3 m3Var, StringBuilder sb, int i10) {
        int i11;
        Object obj;
        Method method;
        String substring;
        Object r9;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = m3Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        hashMap.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String substring2 = ((String) entry.getKey()).substring(i11);
            if (substring2.endsWith("List") && !substring2.endsWith("OrBuilderList") && !substring2.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                substring = substring2.substring(0, substring2.length() - 4);
                r9 = g2.r(method2, m3Var, new Object[0]);
            } else if (!substring2.endsWith("Map") || substring2.equals("Map") || (method = (Method) entry.getValue()) == null || !method.getReturnType().equals(Map.class) || method.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method.getModifiers())) {
                if (hashSet.contains("set".concat(substring2)) && (!substring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(substring2.substring(0, substring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) hashMap.get("has".concat(substring2));
                    if (method4 != null) {
                        Object r10 = g2.r(method4, m3Var, new Object[0]);
                        if (method5 != null) {
                            if (!((Boolean) g2.r(method5, m3Var, new Object[0])).booleanValue()) {
                            }
                            b(sb, i10, substring2, r10);
                        } else if (r10 instanceof Boolean) {
                            if (!((Boolean) r10).booleanValue()) {
                            }
                            b(sb, i10, substring2, r10);
                        } else if (r10 instanceof Integer) {
                            if (((Integer) r10).intValue() == 0) {
                            }
                            b(sb, i10, substring2, r10);
                        } else if (r10 instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) r10).floatValue()) == 0) {
                            }
                            b(sb, i10, substring2, r10);
                        } else if (r10 instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) r10).doubleValue()) == 0) {
                            }
                            b(sb, i10, substring2, r10);
                        } else {
                            if (r10 instanceof String) {
                                obj = "";
                            } else if (r10 instanceof f1) {
                                obj = f1.f6798f;
                            } else if (r10 instanceof m3) {
                                if (r10 == ((m3) r10).e()) {
                                }
                                b(sb, i10, substring2, r10);
                            } else {
                                if ((r10 instanceof Enum) && ((Enum) r10).ordinal() == 0) {
                                }
                                b(sb, i10, substring2, r10);
                            }
                            if (r10.equals(obj)) {
                            }
                            b(sb, i10, substring2, r10);
                        }
                    }
                }
                i11 = 3;
            } else {
                substring = substring2.substring(0, substring2.length() - 3);
                r9 = g2.r(method, m3Var, new Object[0]);
            }
            b(sb, i10, substring, r9);
            i11 = 3;
        }
        if (m3Var instanceof e2) {
            e2 e2Var = (e2) m3Var;
            throw null;
        }
        p4 p4Var = ((g2) m3Var).zzc;
        if (p4Var != null) {
            p4Var.i(sb, i10);
        }
    }
}
