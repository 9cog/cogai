package l2;

import android.content.Context;
/* loaded from: classes.dex */
public final class j implements m2.b<i> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f11564a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<u2.a> f11565b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<u2.a> f11566c;

    public j(n7.a<Context> aVar, n7.a<u2.a> aVar2, n7.a<u2.a> aVar3) {
        this.f11564a = aVar;
        this.f11565b = aVar2;
        this.f11566c = aVar3;
    }

    public static j a(n7.a<Context> aVar, n7.a<u2.a> aVar2, n7.a<u2.a> aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, u2.a aVar, u2.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // n7.a
    /* renamed from: b */
    public i get() {
        return c(this.f11564a.get(), this.f11565b.get(), this.f11566c.get());
    }
}
