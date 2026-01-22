package androidx.core.os;

import android.os.CancellationSignal;
@Deprecated
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3475a;

    /* renamed from: b  reason: collision with root package name */
    private a f3476b;

    /* renamed from: c  reason: collision with root package name */
    private Object f3477c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3478d;

    /* loaded from: classes.dex */
    public interface a {
        void onCancel();
    }

    private void d() {
        while (this.f3478d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            if (this.f3475a) {
                return;
            }
            this.f3475a = true;
            this.f3478d = true;
            a aVar = this.f3476b;
            Object obj = this.f3477c;
            if (aVar != null) {
                try {
                    aVar.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f3478d = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            if (obj != null) {
                ((CancellationSignal) obj).cancel();
            }
            synchronized (this) {
                this.f3478d = false;
                notifyAll();
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            if (this.f3477c == null) {
                CancellationSignal cancellationSignal = new CancellationSignal();
                this.f3477c = cancellationSignal;
                if (this.f3475a) {
                    CancellationSignal cancellationSignal2 = cancellationSignal;
                    cancellationSignal.cancel();
                }
            }
            obj = this.f3477c;
        }
        return obj;
    }

    public void c(a aVar) {
        synchronized (this) {
            d();
            if (this.f3476b == aVar) {
                return;
            }
            this.f3476b = aVar;
            if (this.f3475a && aVar != null) {
                aVar.onCancel();
            }
        }
    }
}
