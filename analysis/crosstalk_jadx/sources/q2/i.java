package q2;

import android.content.Context;
import r2.x;
/* loaded from: classes.dex */
public final class i implements m2.b<x> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f12787a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<s2.d> f12788b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<r2.f> f12789c;

    /* renamed from: d  reason: collision with root package name */
    private final n7.a<u2.a> f12790d;

    public i(n7.a<Context> aVar, n7.a<s2.d> aVar2, n7.a<r2.f> aVar3, n7.a<u2.a> aVar4) {
        this.f12787a = aVar;
        this.f12788b = aVar2;
        this.f12789c = aVar3;
        this.f12790d = aVar4;
    }

    public static i a(n7.a<Context> aVar, n7.a<s2.d> aVar2, n7.a<r2.f> aVar3, n7.a<u2.a> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static x c(Context context, s2.d dVar, r2.f fVar, u2.a aVar) {
        return (x) m2.d.c(h.a(context, dVar, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: b */
    public x get() {
        return c(this.f12787a.get(), this.f12788b.get(), this.f12789c.get(), this.f12790d.get());
    }
}
