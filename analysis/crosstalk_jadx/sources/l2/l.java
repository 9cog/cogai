package l2;

import android.content.Context;
/* loaded from: classes.dex */
public final class l implements m2.b<k> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f11572a;

    /* renamed from: b  reason: collision with root package name */
    private final n7.a<i> f11573b;

    public l(n7.a<Context> aVar, n7.a<i> aVar2) {
        this.f11572a = aVar;
        this.f11573b = aVar2;
    }

    public static l a(n7.a<Context> aVar, n7.a<i> aVar2) {
        return new l(aVar, aVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // n7.a
    /* renamed from: b */
    public k get() {
        return c(this.f11572a.get(), this.f11573b.get());
    }
}
