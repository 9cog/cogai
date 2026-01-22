package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
/* loaded from: classes.dex */
class l {

    /* renamed from: a  reason: collision with root package name */
    private final c f1514a = new a();

    /* renamed from: b  reason: collision with root package name */
    private CancellationSignal f1515b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.core.os.e f1516c;

    /* loaded from: classes.dex */
    class a implements c {
        a() {
        }

        @Override // androidx.biometric.l.c
        public androidx.core.os.e a() {
            return new androidx.core.os.e();
        }

        @Override // androidx.biometric.l.c
        public CancellationSignal b() {
            return b.b();
        }
    }

    /* loaded from: classes.dex */
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* loaded from: classes.dex */
    interface c {
        androidx.core.os.e a();

        CancellationSignal b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        CancellationSignal cancellationSignal = this.f1515b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e10);
            }
            this.f1515b = null;
        }
        androidx.core.os.e eVar = this.f1516c;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (NullPointerException e11) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f1516c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CancellationSignal b() {
        if (this.f1515b == null) {
            this.f1515b = this.f1514a.b();
        }
        return this.f1515b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.core.os.e c() {
        if (this.f1516c == null) {
            this.f1516c = this.f1514a.a();
        }
        return this.f1516c;
    }
}
