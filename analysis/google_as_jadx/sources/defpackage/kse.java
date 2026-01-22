package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: kse  reason: default package */
/* loaded from: classes.dex */
public final class kse {
    public static final Boolean a;
    public static final String b;
    public static final Character c;
    public static final Byte d;
    public static final Short e;
    public static final Integer f;
    public static final Float g;
    public static final Long h;
    public static final Double i;
    public static final BigInteger j;
    public static final BigDecimal k;
    public static final ksj l;
    private static final ConcurrentHashMap m;

    static {
        Boolean bool = new Boolean(true);
        a = bool;
        String str = new String();
        b = str;
        Character ch = new Character((char) 0);
        c = ch;
        Byte b2 = new Byte((byte) 0);
        d = b2;
        Short sh = new Short((short) 0);
        e = sh;
        Integer num = new Integer(0);
        f = num;
        Float f2 = new Float(0.0f);
        g = f2;
        Long l2 = new Long(0L);
        h = l2;
        Double d2 = new Double(0.0d);
        i = d2;
        BigInteger bigInteger = new BigInteger("0");
        j = bigInteger;
        BigDecimal bigDecimal = new BigDecimal("0");
        k = bigDecimal;
        ksj ksjVar = new ksj();
        l = ksjVar;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        m = concurrentHashMap;
        concurrentHashMap.put(Boolean.class, bool);
        concurrentHashMap.put(String.class, str);
        concurrentHashMap.put(Character.class, ch);
        concurrentHashMap.put(Byte.class, b2);
        concurrentHashMap.put(Short.class, sh);
        concurrentHashMap.put(Integer.class, num);
        concurrentHashMap.put(Float.class, f2);
        concurrentHashMap.put(Long.class, l2);
        concurrentHashMap.put(Double.class, d2);
        concurrentHashMap.put(BigInteger.class, bigInteger);
        concurrentHashMap.put(BigDecimal.class, bigDecimal);
        concurrentHashMap.put(ksj.class, ksjVar);
    }

    public static Object a(Object obj) {
        Object r;
        if (obj != null && !d(obj.getClass())) {
            if (obj instanceof kso) {
                return ((kso) obj).clone();
            }
            Class<?> cls = obj.getClass();
            if (cls.isArray()) {
                r = Array.newInstance(cls.getComponentType(), Array.getLength(obj));
            } else if (obj instanceof ksa) {
                r = ((ksa) obj).clone();
            } else if ("java.util.Arrays$ArrayList".equals(cls.getName())) {
                Object[] array = ((List) obj).toArray();
                b(array, array);
                return Arrays.asList(array);
            } else {
                r = kjt.r(cls);
            }
            b(obj, r);
            return r;
        }
        return obj;
    }

    public static void b(Object obj, Object obj2) {
        boolean z;
        ksd a2;
        Class<?> cls = obj.getClass();
        boolean z2 = true;
        int i2 = 0;
        if (cls == obj2.getClass()) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        if (cls.isArray()) {
            if (Array.getLength(obj) != Array.getLength(obj2)) {
                z2 = false;
            }
            hgz.aa(z2);
            for (Object obj3 : kjt.q(obj)) {
                Array.set(obj2, i2, a(obj3));
                i2++;
            }
        } else if (Collection.class.isAssignableFrom(cls)) {
            Collection<Object> collection = (Collection) obj;
            if (ArrayList.class.isAssignableFrom(cls)) {
                ((ArrayList) obj2).ensureCapacity(collection.size());
            }
            Collection collection2 = (Collection) obj2;
            for (Object obj4 : collection) {
                collection2.add(a(obj4));
            }
        } else {
            boolean isAssignableFrom = kso.class.isAssignableFrom(cls);
            if (!isAssignableFrom && Map.class.isAssignableFrom(cls)) {
                if (ksa.class.isAssignableFrom(cls)) {
                    ksa ksaVar = (ksa) obj2;
                    ksa ksaVar2 = (ksa) obj;
                    int i3 = ksaVar2.a;
                    while (i2 < i3) {
                        ksaVar.d(i2, a(ksaVar2.b(i2)));
                        i2++;
                    }
                    return;
                }
                Map map = (Map) obj2;
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    map.put((String) entry.getKey(), a(entry.getValue()));
                }
                return;
            }
            if (isAssignableFrom) {
                a2 = ((kso) obj).b;
            } else {
                a2 = ksd.a(cls);
            }
            for (String str : a2.b) {
                ksk c2 = a2.c(str);
                if (!Modifier.isFinal(c2.b.getModifiers()) && (!isAssignableFrom || !c2.a)) {
                    Object d2 = c2.d(obj);
                    if (d2 != null) {
                        c2.e(obj2, a(d2));
                    }
                }
            }
        }
    }

    public static boolean c(Object obj) {
        if (obj == m.get(obj.getClass())) {
            return true;
        }
        return false;
    }

    public static boolean d(Type type) {
        if (!(type instanceof Class)) {
            return false;
        }
        if (!((Class) type).isPrimitive() && type != Character.class && type != String.class && type != Integer.class && type != Long.class && type != Short.class && type != Byte.class && type != Float.class && type != Double.class && type != BigInteger.class && type != BigDecimal.class && type != ksj.class && type != Boolean.class) {
            return false;
        }
        return true;
    }

    public static void e(Class cls) {
        Object r;
        if (m.get(cls) == null) {
            if (cls.isArray()) {
                int i2 = 0;
                Class<?> cls2 = cls;
                do {
                    i2++;
                    cls2 = cls2.getComponentType();
                } while (cls2.isArray());
                r = Array.newInstance(cls2, new int[i2]);
            } else if (cls.isEnum()) {
                ksk c2 = ksd.a(cls).c(null);
                Object[] objArr = {cls};
                if (c2 != null) {
                    Field field = c2.b;
                    r = Enum.valueOf(field.getDeclaringClass(), field.getName());
                } else {
                    throw new NullPointerException(hgz.X("enum missing constant with @NullValue annotation: %s", objArr));
                }
            } else {
                r = kjt.r(cls);
            }
            m.putIfAbsent(cls, r);
        }
    }
}
