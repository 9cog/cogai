package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f4601a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Set<Closeable> f4602b = new LinkedHashSet();

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f4603c = false;

    private static void b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f4603c = true;
        Map<String, Object> map = this.f4601a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f4601a.values()) {
                    b(obj);
                }
            }
        }
        Set<Closeable> set = this.f4602b;
        if (set != null) {
            synchronized (set) {
                for (Closeable closeable : this.f4602b) {
                    b(closeable);
                }
            }
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T c(String str) {
        T t9;
        Map<String, Object> map = this.f4601a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t9 = (T) this.f4601a.get(str);
        }
        return t9;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T e(String str, T t9) {
        Object obj;
        synchronized (this.f4601a) {
            obj = this.f4601a.get(str);
            if (obj == null) {
                this.f4601a.put(str, t9);
            }
        }
        if (obj != null) {
            t9 = obj;
        }
        if (this.f4603c) {
            b(t9);
        }
        return t9;
    }
}
