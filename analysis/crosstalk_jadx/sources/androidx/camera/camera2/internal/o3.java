package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.s;
import androidx.concurrent.futures.c;
import androidx.lifecycle.LiveData;
import java.util.Objects;
import java.util.concurrent.Executor;
import x.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class o3 {

    /* renamed from: a  reason: collision with root package name */
    private final s f1962a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.r<Integer> f1963b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f1964c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f1965d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f1966e;

    /* renamed from: f  reason: collision with root package name */
    c.a<Void> f1967f;

    /* renamed from: g  reason: collision with root package name */
    boolean f1968g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o3(s sVar, androidx.camera.camera2.internal.compat.f0 f0Var, Executor executor) {
        this.f1962a = sVar;
        this.f1965d = executor;
        Objects.requireNonNull(f0Var);
        this.f1964c = u.g.a(new j0(f0Var));
        this.f1963b = new androidx.lifecycle.r<>(0);
        sVar.t(new s.c() { // from class: androidx.camera.camera2.internal.n3
            @Override // androidx.camera.camera2.internal.s.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean i10;
                i10 = o3.this.i(totalCaptureResult);
                return i10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h(final boolean z9, final c.a aVar) {
        this.f1965d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l3
            @Override // java.lang.Runnable
            public final void run() {
                o3.this.g(aVar, z9);
            }
        });
        return "enableTorch: " + z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        if (this.f1967f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == this.f1968g) {
                this.f1967f.c(null);
                this.f1967f = null;
            }
        }
        return false;
    }

    private <T> void k(androidx.lifecycle.r<T> rVar, T t9) {
        if (androidx.camera.core.impl.utils.q.c()) {
            rVar.o(t9);
        } else {
            rVar.l(t9);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b5.a<Void> d(final boolean z9) {
        if (this.f1964c) {
            k(this.f1963b, Integer.valueOf(z9 ? 1 : 0));
            return androidx.concurrent.futures.c.a(new c.InterfaceC0024c() { // from class: androidx.camera.camera2.internal.m3
                @Override // androidx.concurrent.futures.c.InterfaceC0024c
                public final Object a(c.a aVar) {
                    Object h10;
                    h10 = o3.this.h(z9, aVar);
                    return h10;
                }
            });
        }
        x.r0.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return b0.f.f(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void g(c.a<Void> aVar, boolean z9) {
        if (!this.f1964c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else if (!this.f1966e) {
            k(this.f1963b, 0);
            if (aVar != null) {
                aVar.f(new j.a("Camera is not active."));
            }
        } else {
            this.f1968g = z9;
            this.f1962a.w(z9);
            k(this.f1963b, Integer.valueOf(z9 ? 1 : 0));
            c.a<Void> aVar2 = this.f1967f;
            if (aVar2 != null) {
                aVar2.f(new j.a("There is a new enableTorch being set"));
            }
            this.f1967f = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Integer> f() {
        return this.f1963b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(boolean z9) {
        if (this.f1966e == z9) {
            return;
        }
        this.f1966e = z9;
        if (z9) {
            return;
        }
        if (this.f1968g) {
            this.f1968g = false;
            this.f1962a.w(false);
            k(this.f1963b, 0);
        }
        c.a<Void> aVar = this.f1967f;
        if (aVar != null) {
            aVar.f(new j.a("Camera is not active."));
            this.f1967f = null;
        }
    }
}
