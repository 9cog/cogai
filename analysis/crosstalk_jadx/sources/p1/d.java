package p1;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import p1.a;
/* loaded from: classes.dex */
public final class d extends a {
    public d() {
        this(null, 1, null);
    }

    public d(a initialExtras) {
        k.e(initialExtras, "initialExtras");
        b().putAll(initialExtras.b());
    }

    public /* synthetic */ d(a aVar, int i10, g gVar) {
        this((i10 & 1) != 0 ? a.C0189a.f12515b : aVar);
    }

    @Override // p1.a
    public <T> T a(a.b<T> key) {
        k.e(key, "key");
        return (T) b().get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void c(a.b<T> key, T t9) {
        k.e(key, "key");
        b().put(key, t9);
    }
}
