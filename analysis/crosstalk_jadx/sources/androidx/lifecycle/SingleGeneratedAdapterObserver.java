package androidx.lifecycle;

import androidx.lifecycle.g;
/* loaded from: classes.dex */
public final class SingleGeneratedAdapterObserver implements j {

    /* renamed from: e  reason: collision with root package name */
    private final e f4576e;

    public SingleGeneratedAdapterObserver(e generatedAdapter) {
        kotlin.jvm.internal.k.e(generatedAdapter, "generatedAdapter");
        this.f4576e = generatedAdapter;
    }

    @Override // androidx.lifecycle.j
    public void g(l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        this.f4576e.a(source, event, false, null);
        this.f4576e.a(source, event, true, null);
    }
}
