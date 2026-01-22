package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.s;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import r.a;
import x.j;
/* loaded from: classes.dex */
public class d2 {

    /* renamed from: a  reason: collision with root package name */
    private final s f1763a;

    /* renamed from: b  reason: collision with root package name */
    private final e2 f1764b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f1765c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1766d = false;

    /* renamed from: e  reason: collision with root package name */
    private c.a<Integer> f1767e;

    /* renamed from: f  reason: collision with root package name */
    private s.c f1768f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d2(s sVar, androidx.camera.camera2.internal.compat.f0 f0Var, Executor executor) {
        this.f1763a = sVar;
        this.f1764b = new e2(f0Var, 0);
        this.f1765c = executor;
    }

    private void a() {
        c.a<Integer> aVar = this.f1767e;
        if (aVar != null) {
            aVar.f(new j.a("Cancelled by another setExposureCompensationIndex()"));
            this.f1767e = null;
        }
        s.c cVar = this.f1768f;
        if (cVar != null) {
            this.f1763a.W(cVar);
            this.f1768f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z9) {
        if (z9 == this.f1766d) {
            return;
        }
        this.f1766d = z9;
        if (z9) {
            return;
        }
        this.f1764b.b(0);
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(a.C0202a c0202a) {
        c0202a.e(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f1764b.a()));
    }
}
