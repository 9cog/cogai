package o7;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class n<A, B, C> implements Serializable {

    /* renamed from: e  reason: collision with root package name */
    private final A f12375e;

    /* renamed from: f  reason: collision with root package name */
    private final B f12376f;

    /* renamed from: g  reason: collision with root package name */
    private final C f12377g;

    public n(A a10, B b10, C c10) {
        this.f12375e = a10;
        this.f12376f = b10;
        this.f12377g = c10;
    }

    public final A a() {
        return this.f12375e;
    }

    public final B b() {
        return this.f12376f;
    }

    public final C c() {
        return this.f12377g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return kotlin.jvm.internal.k.a(this.f12375e, nVar.f12375e) && kotlin.jvm.internal.k.a(this.f12376f, nVar.f12376f) && kotlin.jvm.internal.k.a(this.f12377g, nVar.f12377g);
        }
        return false;
    }

    public int hashCode() {
        A a10 = this.f12375e;
        int hashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b10 = this.f12376f;
        int hashCode2 = (hashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        C c10 = this.f12377g;
        return hashCode2 + (c10 != null ? c10.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f12375e + ", " + this.f12376f + ", " + this.f12377g + ')';
    }
}
