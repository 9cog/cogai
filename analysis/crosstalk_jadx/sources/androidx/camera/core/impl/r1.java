package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class r1<T> {

    /* renamed from: a  reason: collision with root package name */
    final androidx.lifecycle.r<a<T>> f2394a = new androidx.lifecycle.r<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Object, Object> f2395b = new HashMap();

    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f2396a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f2397b;

        private a(T t9, Throwable th) {
            this.f2396a = t9;
            this.f2397b = th;
        }

        static <T> a<T> b(T t9) {
            return new a<>(t9, null);
        }

        public boolean a() {
            return this.f2397b == null;
        }

        public String toString() {
            StringBuilder sb;
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                sb = new StringBuilder();
                sb.append("Value: ");
                obj = this.f2396a;
            } else {
                sb = new StringBuilder();
                sb.append("Error: ");
                obj = this.f2397b;
            }
            sb.append(obj);
            sb2.append(sb.toString());
            sb2.append(">]");
            return sb2.toString();
        }
    }

    public void a(T t9) {
        this.f2394a.l(a.b(t9));
    }
}
