package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import w1.c;
import y1.b;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    private static volatile a f5170d;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f5171e = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Context f5174c;

    /* renamed from: b  reason: collision with root package name */
    final Set<Class<? extends w1.a<?>>> f5173b = new HashSet();

    /* renamed from: a  reason: collision with root package name */
    final Map<Class<?>, Object> f5172a = new HashMap();

    a(Context context) {
        this.f5174c = context.getApplicationContext();
    }

    private <T> T d(Class<? extends w1.a<?>> cls, Set<Class<?>> set) {
        T t9;
        if (b.h()) {
            try {
                b.c(cls.getSimpleName());
            } finally {
                b.f();
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f5172a.containsKey(cls)) {
            t9 = (T) this.f5172a.get(cls);
        } else {
            set.add(cls);
            w1.a<?> newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            List<Class<? extends w1.a<?>>> a10 = newInstance.a();
            if (!a10.isEmpty()) {
                for (Class<? extends w1.a<?>> cls2 : a10) {
                    if (!this.f5172a.containsKey(cls2)) {
                        d(cls2, set);
                    }
                }
            }
            t9 = (T) newInstance.b(this.f5174c);
            set.remove(cls);
            this.f5172a.put(cls, t9);
        }
        return t9;
    }

    public static a e(Context context) {
        if (f5170d == null) {
            synchronized (f5171e) {
                if (f5170d == null) {
                    f5170d = new a(context);
                }
            }
        }
        return f5170d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        try {
            try {
                b.c("Startup");
                b(this.f5174c.getPackageManager().getProviderInfo(new ComponentName(this.f5174c.getPackageName(), InitializationProvider.class.getName()), RecognitionOptions.ITF).metaData);
            } catch (PackageManager.NameNotFoundException e10) {
                throw new c(e10);
            }
        } finally {
            b.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b(Bundle bundle) {
        String string = this.f5174c.getString(w1.b.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (w1.a.class.isAssignableFrom(cls)) {
                            this.f5173b.add(cls);
                        }
                    }
                }
                for (Class<? extends w1.a<?>> cls2 : this.f5173b) {
                    d(cls2, hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    <T> T c(Class<? extends w1.a<?>> cls) {
        T t9;
        synchronized (f5171e) {
            t9 = (T) this.f5172a.get(cls);
            if (t9 == null) {
                t9 = (T) d(cls, new HashSet());
            }
        }
        return t9;
    }

    public <T> T f(Class<? extends w1.a<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(Class<? extends w1.a<?>> cls) {
        return this.f5173b.contains(cls);
    }
}
