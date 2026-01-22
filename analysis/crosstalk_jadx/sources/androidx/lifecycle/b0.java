package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.a;
import java.util.Map;
/* loaded from: classes.dex */
public final class b0 implements a.c {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.savedstate.a f4588a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4589b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f4590c;

    /* renamed from: d  reason: collision with root package name */
    private final o7.e f4591d;

    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.l implements y7.a<c0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ k0 f4592e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k0 k0Var) {
            super(0);
            this.f4592e = k0Var;
        }

        @Override // y7.a
        /* renamed from: a */
        public final c0 invoke() {
            return a0.e(this.f4592e);
        }
    }

    public b0(androidx.savedstate.a savedStateRegistry, k0 viewModelStoreOwner) {
        o7.e a10;
        kotlin.jvm.internal.k.e(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.k.e(viewModelStoreOwner, "viewModelStoreOwner");
        this.f4588a = savedStateRegistry;
        a10 = o7.g.a(new a(viewModelStoreOwner));
        this.f4591d = a10;
    }

    private final c0 c() {
        return (c0) this.f4591d.getValue();
    }

    @Override // androidx.savedstate.a.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4590c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, z> entry : c().f().entrySet()) {
            String key = entry.getKey();
            Bundle a10 = entry.getValue().c().a();
            if (!kotlin.jvm.internal.k.a(a10, Bundle.EMPTY)) {
                bundle.putBundle(key, a10);
            }
        }
        this.f4589b = false;
        return bundle;
    }

    public final Bundle b(String key) {
        kotlin.jvm.internal.k.e(key, "key");
        d();
        Bundle bundle = this.f4590c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f4590c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f4590c;
        boolean z9 = true;
        if ((bundle4 == null || !bundle4.isEmpty()) ? false : false) {
            this.f4590c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f4589b) {
            return;
        }
        Bundle b10 = this.f4588a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f4590c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (b10 != null) {
            bundle.putAll(b10);
        }
        this.f4590c = bundle;
        this.f4589b = true;
        c();
    }
}
