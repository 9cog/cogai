package s2;

import android.content.Context;
/* loaded from: classes.dex */
public final class u0 implements m2.b<t0> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f15362a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<String> f15363b;

    /* renamed from: c  reason: collision with root package name */
    private final n7.a<Integer> f15364c;

    public u0(n7.a<Context> aVar, n7.a<String> aVar2, n7.a<Integer> aVar3) {
        this.f15362a = aVar;
        this.f15363b = aVar2;
        this.f15364c = aVar3;
    }

    public static u0 a(n7.a<Context> aVar, n7.a<String> aVar2, n7.a<Integer> aVar3) {
        return new u0(aVar, aVar2, aVar3);
    }

    public static t0 c(Context context, String str, int i10) {
        return new t0(context, str, i10);
    }

    @Override // n7.a
    /* renamed from: b */
    public t0 get() {
        return c(this.f15362a.get(), this.f15363b.get(), this.f15364c.get().intValue());
    }
}
