package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: ksk  reason: default package */
/* loaded from: classes.dex */
public final class ksk {
    private static final Map d = new WeakHashMap();
    public final boolean a;
    public final Field b;
    public final String c;
    private final Method[] e;

    public ksk(Field field, String str) {
        String intern;
        Method[] declaredMethods;
        this.b = field;
        if (str == null) {
            intern = null;
        } else {
            intern = str.intern();
        }
        this.c = intern;
        this.a = kse.d(field.getType());
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(knj.t(field.getName().substring(0, 1)));
        int length = field.getName().length();
        String concat = "set".concat(valueOf);
        concat = length > 1 ? concat.concat(String.valueOf(field.getName().substring(1))) : concat;
        for (Method method : field.getDeclaringClass().getDeclaredMethods()) {
            if (method.getParameterTypes().length == 1) {
                if (method.getName().equals(concat)) {
                    arrayList.add(0, method);
                } else if (knj.s(method.getName()).equals(knj.s(concat))) {
                    arrayList.add(method);
                }
            }
        }
        this.e = (Method[]) arrayList.toArray(new Method[0]);
    }

    public static ksk a(Enum r3) {
        boolean z;
        try {
            ksk b = b(r3.getClass().getField(r3.name()));
            if (b != null) {
                z = true;
            } else {
                z = false;
            }
            hgz.ag(z, "enum constant missing @Value or @NullValue annotation: %s", r3);
            return b;
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }

    public static ksk b(Field field) {
        String str = null;
        if (field == null) {
            return null;
        }
        Map map = d;
        synchronized (map) {
            ksk kskVar = (ksk) map.get(field);
            boolean isEnumConstant = field.isEnumConstant();
            if (kskVar == null) {
                if (!isEnumConstant) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        ksp kspVar = (ksp) field.getAnnotation(ksp.class);
                        if (kspVar == null) {
                            return null;
                        }
                        str = kspVar.a();
                        field.setAccessible(true);
                    }
                } else {
                    ksu ksuVar = (ksu) field.getAnnotation(ksu.class);
                    if (ksuVar != null) {
                        str = ksuVar.a();
                    } else if (((ksq) field.getAnnotation(ksq.class)) == null) {
                        return null;
                    }
                }
                if ("##default".equals(str)) {
                    str = field.getName();
                }
                kskVar = new ksk(field, str);
                map.put(field, kskVar);
            }
            return kskVar;
        }
    }

    public static Object c(Field field, Object obj) {
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final Object d(Object obj) {
        return c(this.b, obj);
    }

    public final void e(Object obj, Object obj2) {
        Method[] methodArr;
        for (Method method : this.e) {
            if (obj2 == null || method.getParameterTypes()[0].isAssignableFrom(obj2.getClass())) {
                try {
                    method.invoke(obj, obj2);
                    return;
                } catch (IllegalAccessException | InvocationTargetException unused) {
                    continue;
                }
            }
        }
        Field field = this.b;
        if (Modifier.isFinal(field.getModifiers())) {
            Object c = c(field, obj);
            if (obj2 == null) {
                if (c == null) {
                    return;
                }
            } else if (obj2.equals(c)) {
                return;
            }
            throw new IllegalArgumentException("expected final value <" + String.valueOf(c) + "> but was <" + String.valueOf(obj2) + "> on " + field.getName() + " field in " + obj.getClass().getName());
        }
        try {
            field.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        } catch (SecurityException e2) {
            throw new IllegalArgumentException(e2);
        }
    }
}
