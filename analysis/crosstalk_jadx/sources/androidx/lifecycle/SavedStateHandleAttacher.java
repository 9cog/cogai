package androidx.lifecycle;

import androidx.lifecycle.g;
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements j {

    /* renamed from: e  reason: collision with root package name */
    private final b0 f4572e;

    public SavedStateHandleAttacher(b0 provider) {
        kotlin.jvm.internal.k.e(provider, "provider");
        this.f4572e = provider;
    }

    @Override // androidx.lifecycle.j
    public void g(l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        if (event == g.a.ON_CREATE) {
            source.getLifecycle().c(this);
            this.f4572e.d();
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
    }
}
