package androidx.lifecycle;

import androidx.lifecycle.g;
/* loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements j {

    /* renamed from: e  reason: collision with root package name */
    private final e[] f4542e;

    public CompositeGeneratedAdaptersObserver(e[] generatedAdapters) {
        kotlin.jvm.internal.k.e(generatedAdapters, "generatedAdapters");
        this.f4542e = generatedAdapters;
    }

    @Override // androidx.lifecycle.j
    public void g(l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        q qVar = new q();
        for (e eVar : this.f4542e) {
            eVar.a(source, event, false, qVar);
        }
        for (e eVar2 : this.f4542e) {
            eVar2.a(source, event, true, qVar);
        }
    }
}
