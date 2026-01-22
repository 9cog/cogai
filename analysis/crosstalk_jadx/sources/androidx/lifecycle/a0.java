package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.g;
import androidx.lifecycle.g0;
import androidx.savedstate.a;
import p1.a;
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final a.b<v1.d> f4577a = new b();

    /* renamed from: b  reason: collision with root package name */
    public static final a.b<k0> f4578b = new c();

    /* renamed from: c  reason: collision with root package name */
    public static final a.b<Bundle> f4579c = new a();

    /* loaded from: classes.dex */
    public static final class a implements a.b<Bundle> {
        a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements a.b<v1.d> {
        b() {
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements a.b<k0> {
        c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends kotlin.jvm.internal.l implements y7.l<p1.a, c0> {

        /* renamed from: e  reason: collision with root package name */
        public static final d f4580e = new d();

        d() {
            super(1);
        }

        @Override // y7.l
        /* renamed from: a */
        public final c0 invoke(p1.a initializer) {
            kotlin.jvm.internal.k.e(initializer, "$this$initializer");
            return new c0();
        }
    }

    public static final z a(p1.a aVar) {
        kotlin.jvm.internal.k.e(aVar, "<this>");
        v1.d dVar = (v1.d) aVar.a(f4577a);
        if (dVar != null) {
            k0 k0Var = (k0) aVar.a(f4578b);
            if (k0Var != null) {
                Bundle bundle = (Bundle) aVar.a(f4579c);
                String str = (String) aVar.a(g0.c.f4617c);
                if (str != null) {
                    return b(dVar, k0Var, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    private static final z b(v1.d dVar, k0 k0Var, String str, Bundle bundle) {
        b0 d10 = d(dVar);
        c0 e10 = e(k0Var);
        z zVar = e10.f().get(str);
        if (zVar == null) {
            z a10 = z.f4657f.a(d10.b(str), bundle);
            e10.f().put(str, a10);
            return a10;
        }
        return zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends v1.d & k0> void c(T t9) {
        kotlin.jvm.internal.k.e(t9, "<this>");
        g.b b10 = t9.getLifecycle().b();
        if (!(b10 == g.b.INITIALIZED || b10 == g.b.CREATED)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (t9.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            b0 b0Var = new b0(t9.getSavedStateRegistry(), t9);
            t9.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", b0Var);
            t9.getLifecycle().a(new SavedStateHandleAttacher(b0Var));
        }
    }

    public static final b0 d(v1.d dVar) {
        kotlin.jvm.internal.k.e(dVar, "<this>");
        a.c c10 = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        b0 b0Var = c10 instanceof b0 ? (b0) c10 : null;
        if (b0Var != null) {
            return b0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final c0 e(k0 k0Var) {
        kotlin.jvm.internal.k.e(k0Var, "<this>");
        p1.c cVar = new p1.c();
        cVar.a(kotlin.jvm.internal.u.b(c0.class), d.f4580e);
        return (c0) new g0(k0Var, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", c0.class);
    }
}
