package androidx.camera.core.impl;

import androidx.camera.core.impl.t0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class d<T> extends t0.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f2277a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<T> f2278b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f2279c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f2277a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f2278b = cls;
        this.f2279c = obj;
    }

    @Override // androidx.camera.core.impl.t0.a
    public String c() {
        return this.f2277a;
    }

    @Override // androidx.camera.core.impl.t0.a
    public Object d() {
        return this.f2279c;
    }

    @Override // androidx.camera.core.impl.t0.a
    public Class<T> e() {
        return this.f2278b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0.a) {
            t0.a aVar = (t0.a) obj;
            if (this.f2277a.equals(aVar.c()) && this.f2278b.equals(aVar.e())) {
                Object obj2 = this.f2279c;
                Object d10 = aVar.d();
                if (obj2 == null) {
                    if (d10 == null) {
                        return true;
                    }
                } else if (obj2.equals(d10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.f2277a.hashCode() ^ 1000003) * 1000003) ^ this.f2278b.hashCode()) * 1000003;
        Object obj = this.f2279c;
        return hashCode ^ (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Option{id=" + this.f2277a + ", valueClass=" + this.f2278b + ", token=" + this.f2279c + "}";
    }
}
