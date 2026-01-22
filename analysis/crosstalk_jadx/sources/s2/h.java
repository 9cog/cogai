package s2;

import android.content.Context;
/* loaded from: classes.dex */
public final class h implements m2.b<String> {

    /* renamed from: a  reason: collision with root package name */
    private final n7.a<Context> f15312a;

    public h(n7.a<Context> aVar) {
        this.f15312a = aVar;
    }

    public static h a(n7.a<Context> aVar) {
        return new h(aVar);
    }

    public static String c(Context context) {
        return (String) m2.d.c(f.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // n7.a
    /* renamed from: b */
    public String get() {
        return c(this.f15312a.get());
    }
}
