package v1;

import android.os.Bundle;
import androidx.lifecycle.g;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d  reason: collision with root package name */
    public static final a f15735d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final d f15736a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.savedstate.a f15737b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f15738c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final c a(d owner) {
            k.e(owner, "owner");
            return new c(owner, null);
        }
    }

    private c(d dVar) {
        this.f15736a = dVar;
        this.f15737b = new androidx.savedstate.a();
    }

    public /* synthetic */ c(d dVar, g gVar) {
        this(dVar);
    }

    public static final c a(d dVar) {
        return f15735d.a(dVar);
    }

    public final androidx.savedstate.a b() {
        return this.f15737b;
    }

    public final void c() {
        androidx.lifecycle.g lifecycle = this.f15736a.getLifecycle();
        if (!(lifecycle.b() == g.b.INITIALIZED)) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(this.f15736a));
        this.f15737b.e(lifecycle);
        this.f15738c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f15738c) {
            c();
        }
        androidx.lifecycle.g lifecycle = this.f15736a.getLifecycle();
        if (!lifecycle.b().i(g.b.STARTED)) {
            this.f15737b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle outBundle) {
        k.e(outBundle, "outBundle");
        this.f15737b.g(outBundle);
    }
}
