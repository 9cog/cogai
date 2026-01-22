package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public abstract class k0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: f  reason: collision with root package name */
    protected volatile boolean f6413f;

    /* renamed from: g  reason: collision with root package name */
    protected final AtomicReference f6414g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f6415h;

    /* renamed from: i  reason: collision with root package name */
    protected final y2.d f6416i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(a3.f fVar, y2.d dVar) {
        super(fVar);
        this.f6414g = new AtomicReference(null);
        this.f6415h = new m3.j(Looper.getMainLooper());
        this.f6416i = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(y2.a aVar, int i10) {
        this.f6414g.set(null);
        m(aVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f6414g.set(null);
        n();
    }

    private static final int p(h0 h0Var) {
        if (h0Var == null) {
            return -1;
        }
        return h0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i10, int i11, Intent intent) {
        h0 h0Var = (h0) this.f6414g.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int g10 = this.f6416i.g(b());
                if (g10 == 0) {
                    o();
                    return;
                } else if (h0Var == null) {
                    return;
                } else {
                    if (h0Var.b().b() == 18 && g10 == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            o();
            return;
        } else if (i11 == 0) {
            if (h0Var != null) {
                l(new y2.a(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, h0Var.b().toString()), p(h0Var));
                return;
            }
            return;
        }
        if (h0Var != null) {
            l(h0Var.b(), h0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f6414g.set(bundle.getBoolean("resolving_error", false) ? new h0(new y2.a(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        h0 h0Var = (h0) this.f6414g.get();
        if (h0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", h0Var.a());
        bundle.putInt("failed_status", h0Var.b().b());
        bundle.putParcelable("failed_resolution", h0Var.b().d());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f6413f = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f6413f = false;
    }

    protected abstract void m(y2.a aVar, int i10);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new y2.a(13, null), p((h0) this.f6414g.get()));
    }

    public final void s(y2.a aVar, int i10) {
        AtomicReference atomicReference;
        h0 h0Var = new h0(aVar, i10);
        do {
            atomicReference = this.f6414g;
            if (b2.c.a(atomicReference, null, h0Var)) {
                this.f6415h.post(new j0(this, h0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
