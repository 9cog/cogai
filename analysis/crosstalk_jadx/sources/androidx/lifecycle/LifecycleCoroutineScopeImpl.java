package androidx.lifecycle;

import androidx.lifecycle.g;
import i8.v1;
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends h implements j {

    /* renamed from: e  reason: collision with root package name */
    private final g f4549e;

    /* renamed from: f  reason: collision with root package name */
    private final q7.g f4550f;

    public g a() {
        return this.f4549e;
    }

    @Override // i8.j0
    public q7.g e() {
        return this.f4550f;
    }

    @Override // androidx.lifecycle.j
    public void g(l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        if (a().b().compareTo(g.b.DESTROYED) <= 0) {
            a().c(this);
            v1.d(e(), null, 1, null);
        }
    }
}
