package q3;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class m1 implements Map, Serializable {

    /* renamed from: e  reason: collision with root package name */
    private transient n1 f13292e;

    /* renamed from: f  reason: collision with root package name */
    private transient n1 f13293f;

    /* renamed from: g  reason: collision with root package name */
    private transient f1 f13294g;

    public static m1 c(Object obj, Object obj2) {
        q0.b("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return e2.g(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    abstract f1 a();

    @Override // java.util.Map
    /* renamed from: b */
    public final f1 values() {
        f1 f1Var = this.f13294g;
        if (f1Var == null) {
            f1 a10 = a();
            this.f13294g = a10;
            return a10;
        }
        return f1Var;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract n1 d();

    abstract n1 e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    /* renamed from: f */
    public final n1 entrySet() {
        n1 n1Var = this.f13292e;
        if (n1Var == null) {
            n1 d10 = d();
            this.f13292e = d10;
            return d10;
        }
        return n1Var;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return g2.a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        n1 n1Var = this.f13293f;
        if (n1Var == null) {
            n1 e10 = e();
            this.f13293f = e10;
            return e10;
        }
        return n1Var;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        q0.a(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z9 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z9) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z9 = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
