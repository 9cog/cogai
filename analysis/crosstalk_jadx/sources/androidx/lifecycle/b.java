package androidx.lifecycle;

import androidx.lifecycle.g;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Deprecated
/* loaded from: classes.dex */
final class b {

    /* renamed from: c  reason: collision with root package name */
    static b f4581c = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, a> f4582a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Boolean> f4583b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<g.a, List<C0054b>> f4584a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Map<C0054b, g.a> f4585b;

        a(Map<C0054b, g.a> map) {
            this.f4585b = map;
            for (Map.Entry<C0054b, g.a> entry : map.entrySet()) {
                g.a value = entry.getValue();
                List<C0054b> list = this.f4584a.get(value);
                if (list == null) {
                    list = new ArrayList<>();
                    this.f4584a.put(value, list);
                }
                list.add(entry.getKey());
            }
        }

        private static void b(List<C0054b> list, l lVar, g.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).a(lVar, aVar, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(l lVar, g.a aVar, Object obj) {
            b(this.f4584a.get(aVar), lVar, aVar, obj);
            b(this.f4584a.get(g.a.ON_ANY), lVar, aVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: androidx.lifecycle.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0054b {

        /* renamed from: a  reason: collision with root package name */
        final int f4586a;

        /* renamed from: b  reason: collision with root package name */
        final Method f4587b;

        C0054b(int i10, Method method) {
            this.f4586a = i10;
            this.f4587b = method;
            method.setAccessible(true);
        }

        void a(l lVar, g.a aVar, Object obj) {
            try {
                int i10 = this.f4586a;
                if (i10 == 0) {
                    this.f4587b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f4587b.invoke(obj, lVar);
                } else if (i10 != 2) {
                } else {
                    this.f4587b.invoke(obj, lVar, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0054b) {
                C0054b c0054b = (C0054b) obj;
                return this.f4586a == c0054b.f4586a && this.f4587b.getName().equals(c0054b.f4587b.getName());
            }
            return false;
        }

        public int hashCode() {
            return (this.f4586a * 31) + this.f4587b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class<?> cls, Method[] methodArr) {
        int i10;
        a c10;
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c10 = c(superclass)) != null) {
            hashMap.putAll(c10.f4585b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<C0054b, g.a> entry : c(cls2).f4585b.entrySet()) {
                e(hashMap, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z9 = false;
        for (Method method : methodArr) {
            t tVar = (t) method.getAnnotation(t.class);
            if (tVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else if (!l.class.isAssignableFrom(parameterTypes[0])) {
                    throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                } else {
                    i10 = 1;
                }
                g.a value = tVar.value();
                if (parameterTypes.length > 1) {
                    if (!g.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != g.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(hashMap, new C0054b(i10, method), value, cls);
                z9 = true;
            }
        }
        a aVar = new a(hashMap);
        this.f4582a.put(cls, aVar);
        this.f4583b.put(cls, Boolean.valueOf(z9));
        return aVar;
    }

    private Method[] b(Class<?> cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map<C0054b, g.a> map, C0054b c0054b, g.a aVar, Class<?> cls) {
        g.a aVar2 = map.get(c0054b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0054b, aVar);
                return;
            }
            return;
        }
        Method method = c0054b.f4587b;
        throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c(Class<?> cls) {
        a aVar = this.f4582a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Class<?> cls) {
        Boolean bool = this.f4583b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b10 = b(cls);
        for (Method method : b10) {
            if (((t) method.getAnnotation(t.class)) != null) {
                a(cls, b10);
                return true;
            }
        }
        this.f4583b.put(cls, Boolean.FALSE);
        return false;
    }
}
