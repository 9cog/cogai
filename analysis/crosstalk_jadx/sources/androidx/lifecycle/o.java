package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public static final o f4633a = new o();

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<?>, Integer> f4634b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final Map<Class<?>, List<Constructor<? extends e>>> f4635c = new HashMap();

    private o() {
    }

    private final e a(Constructor<? extends e> constructor, Object obj) {
        try {
            e newInstance = constructor.newInstance(obj);
            kotlin.jvm.internal.k.d(newInstance, "{\n            constructo…tance(`object`)\n        }");
            return newInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor<? extends e> b(Class<?> cls) {
        try {
            Package r02 = cls.getPackage();
            String name = cls.getCanonicalName();
            String fullPackage = r02 != null ? r02.getName() : "";
            kotlin.jvm.internal.k.d(fullPackage, "fullPackage");
            if (!(fullPackage.length() == 0)) {
                kotlin.jvm.internal.k.d(name, "name");
                name = name.substring(fullPackage.length() + 1);
                kotlin.jvm.internal.k.d(name, "this as java.lang.String).substring(startIndex)");
            }
            kotlin.jvm.internal.k.d(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c10 = c(name);
            if (!(fullPackage.length() == 0)) {
                c10 = fullPackage + '.' + c10;
            }
            Class<?> cls2 = Class.forName(c10);
            kotlin.jvm.internal.k.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String className) {
        String n10;
        kotlin.jvm.internal.k.e(className, "className");
        StringBuilder sb = new StringBuilder();
        n10 = h8.n.n(className, ".", "_", false, 4, null);
        sb.append(n10);
        sb.append("_LifecycleAdapter");
        return sb.toString();
    }

    private final int d(Class<?> cls) {
        Map<Class<?>, Integer> map = f4634b;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g10 = g(cls);
        map.put(cls, Integer.valueOf(g10));
        return g10;
    }

    private final boolean e(Class<?> cls) {
        return cls != null && k.class.isAssignableFrom(cls);
    }

    public static final j f(Object object) {
        kotlin.jvm.internal.k.e(object, "object");
        boolean z9 = object instanceof j;
        boolean z10 = object instanceof DefaultLifecycleObserver;
        if (z9 && z10) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, (j) object);
        }
        if (z10) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, null);
        }
        if (z9) {
            return (j) object;
        }
        Class<?> cls = object.getClass();
        o oVar = f4633a;
        if (oVar.d(cls) == 2) {
            List<Constructor<? extends e>> list = f4635c.get(cls);
            kotlin.jvm.internal.k.b(list);
            List<Constructor<? extends e>> list2 = list;
            if (list2.size() == 1) {
                return new SingleGeneratedAdapterObserver(oVar.a(list2.get(0), object));
            }
            int size = list2.size();
            e[] eVarArr = new e[size];
            for (int i10 = 0; i10 < size; i10++) {
                eVarArr[i10] = f4633a.a(list2.get(i10), object);
            }
            return new CompositeGeneratedAdaptersObserver(eVarArr);
        }
        return new ReflectiveGenericLifecycleObserver(object);
    }

    private final int g(Class<?> cls) {
        List<Constructor<? extends e>> b10;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends e> b11 = b(cls);
        if (b11 != null) {
            Map<Class<?>, List<Constructor<? extends e>>> map = f4635c;
            b10 = p7.m.b(b11);
            map.put(cls, b10);
            return 2;
        } else if (b.f4581c.d(cls)) {
            return 1;
        } else {
            Class<? super Object> superclass = cls.getSuperclass();
            ArrayList arrayList = null;
            if (e(superclass)) {
                kotlin.jvm.internal.k.d(superclass, "superclass");
                if (d(superclass) == 1) {
                    return 1;
                }
                List<Constructor<? extends e>> list = f4635c.get(superclass);
                kotlin.jvm.internal.k.b(list);
                arrayList = new ArrayList(list);
            }
            Class<?>[] interfaces = cls.getInterfaces();
            kotlin.jvm.internal.k.d(interfaces, "klass.interfaces");
            for (Class<?> intrface : interfaces) {
                if (e(intrface)) {
                    kotlin.jvm.internal.k.d(intrface, "intrface");
                    if (d(intrface) == 1) {
                        return 1;
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    List<Constructor<? extends e>> list2 = f4635c.get(intrface);
                    kotlin.jvm.internal.k.b(list2);
                    arrayList.addAll(list2);
                }
            }
            if (arrayList != null) {
                f4635c.put(cls, arrayList);
                return 2;
            }
            return 1;
        }
    }
}
