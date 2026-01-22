package e5;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f8387a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Object> f8388b;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f8389a;

        /* renamed from: b  reason: collision with root package name */
        private Map<Class<?>, Object> f8390b = null;

        b(String str) {
            this.f8389a = str;
        }

        public c a() {
            return new c(this.f8389a, this.f8390b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f8390b)));
        }

        public <T extends Annotation> b b(T t9) {
            if (this.f8390b == null) {
                this.f8390b = new HashMap();
            }
            this.f8390b.put(t9.annotationType(), t9);
            return this;
        }
    }

    private c(String str, Map<Class<?>, Object> map) {
        this.f8387a = str;
        this.f8388b = map;
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.emptyMap());
    }

    public String b() {
        return this.f8387a;
    }

    public <T extends Annotation> T c(Class<T> cls) {
        return (T) this.f8388b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f8387a.equals(cVar.f8387a) && this.f8388b.equals(cVar.f8388b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f8387a.hashCode() * 31) + this.f8388b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f8387a + ", properties=" + this.f8388b.values() + "}";
    }
}
