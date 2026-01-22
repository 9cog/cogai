package defpackage;

import androidx.lifecycle.OnLifecycleEvent;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
@Deprecated
/* renamed from: aao  reason: default package */
/* loaded from: classes.dex */
final class aao {
    static final aao a = new aao();
    private final Map c = new HashMap();
    public final Map b = new HashMap();

    private static final void d(Map map, aan aanVar, aax aaxVar, Class cls) {
        aax aaxVar2 = (aax) map.get(aanVar);
        if (aaxVar2 != null && aaxVar != aaxVar2) {
            Method method = aanVar.b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aaxVar2 + ", new value " + aaxVar);
        } else if (aaxVar2 == null) {
            map.put(aanVar, aaxVar);
        }
    }

    public final aam a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null) {
            hashMap.putAll(b(superclass).b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : b(cls2).b.entrySet()) {
                d(hashMap, (aan) entry.getKey(), (aax) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                int length = parameterTypes.length;
                if (length > 0) {
                    if (abc.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i = 0;
                }
                aax a2 = onLifecycleEvent.a();
                if (length > 1) {
                    if (aax.class.isAssignableFrom(parameterTypes[1])) {
                        if (a2 == aax.ON_ANY) {
                            i = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (length <= 2) {
                    d(hashMap, new aan(i, method), a2, cls);
                    z = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        aam aamVar = new aam(hashMap);
        this.c.put(cls, aamVar);
        this.b.put(cls, Boolean.valueOf(z));
        return aamVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final aam b(Class cls) {
        aam aamVar = (aam) this.c.get(cls);
        if (aamVar != null) {
            return aamVar;
        }
        return a(cls, null);
    }

    public final Method[] c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }
}
