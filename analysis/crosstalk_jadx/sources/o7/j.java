package o7;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class j<A, B> implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private final A f12368e;

    /* renamed from: f  reason: collision with root package name */
    private final B f12369f;

    public j(A a10, B b10) {
        this.f12368e = a10;
        this.f12369f = b10;
    }

    public final A a() {
        return this.f12368e;
    }

    public final B b() {
        return this.f12369f;
    }

    public final A c() {
        return this.f12368e;
    }

    public final B d() {
        return this.f12369f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return kotlin.jvm.internal.k.a(this.f12368e, jVar.f12368e) && kotlin.jvm.internal.k.a(this.f12369f, jVar.f12369f);
        }
        return false;
    }

    public int hashCode() {
        A a10 = this.f12368e;
        int hashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f12369f;
        return hashCode + (b10 != null ? b10.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f12368e + ", " + this.f12369f + ')';
    }
}
