package a3;

import z2.a;
import z2.a.d;
/* loaded from: classes.dex */
public final class b<O extends a.d> {

    /* renamed from: a  reason: collision with root package name */
    private final int f41a;

    /* renamed from: b  reason: collision with root package name */
    private final z2.a f42b;

    /* renamed from: c  reason: collision with root package name */
    private final a.d f43c;

    /* renamed from: d  reason: collision with root package name */
    private final String f44d;

    private b(z2.a aVar, a.d dVar, String str) {
        this.f42b = aVar;
        this.f43c = dVar;
        this.f44d = str;
        this.f41a = b3.q.b(aVar, dVar, str);
    }

    public static <O extends a.d> b<O> a(z2.a<O> aVar, O o10, String str) {
        return new b<>(aVar, o10, str);
    }

    public final String b() {
        return this.f42b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return b3.q.a(this.f42b, bVar.f42b) && b3.q.a(this.f43c, bVar.f43c) && b3.q.a(this.f44d, bVar.f44d);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41a;
    }
}
