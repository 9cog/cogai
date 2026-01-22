package androidx.lifecycle;

import androidx.lifecycle.g;
/* loaded from: classes.dex */
public final class SavedStateHandleController implements j {

    /* renamed from: e  reason: collision with root package name */
    private final String f4573e;

    /* renamed from: f  reason: collision with root package name */
    private final z f4574f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4575g;

    public SavedStateHandleController(String key, z handle) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(handle, "handle");
        this.f4573e = key;
        this.f4574f = handle;
    }

    public final void a(androidx.savedstate.a registry, g lifecycle) {
        kotlin.jvm.internal.k.e(registry, "registry");
        kotlin.jvm.internal.k.e(lifecycle, "lifecycle");
        if (!(!this.f4575g)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f4575g = true;
        lifecycle.a(this);
        registry.h(this.f4573e, this.f4574f.c());
    }

    public final z c() {
        return this.f4574f;
    }

    public final boolean d() {
        return this.f4575g;
    }

    @Override // androidx.lifecycle.j
    public void g(l source, g.a event) {
        kotlin.jvm.internal.k.e(source, "source");
        kotlin.jvm.internal.k.e(event, "event");
        if (event == g.a.ON_DESTROY) {
            this.f4575g = false;
            source.getLifecycle().c(this);
        }
    }
}
