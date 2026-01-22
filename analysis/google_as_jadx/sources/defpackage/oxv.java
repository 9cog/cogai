package defpackage;

import java.io.InterruptedIOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oxv  reason: default package */
/* loaded from: classes.dex */
public final class oxv implements otk {
    final /* synthetic */ oxw a;
    private boolean b;

    public oxv(oxw oxwVar) {
        this.a = oxwVar;
    }

    @Override // defpackage.otk
    public final ots a(ovb ovbVar) {
        synchronized (this.a.f) {
            oxw oxwVar = this.a;
            oxwVar.h = false;
            oxwVar.i = ovbVar.b().a.b;
            oxwVar.j = ovbVar.b().d;
            oxwVar.f.notifyAll();
            while (!this.b) {
                try {
                    this.a.f.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            }
        }
        otp otpVar = ovbVar.b;
        otq otqVar = otpVar.d;
        if (otqVar instanceof oxy) {
            otpVar = ((oxy) otqVar).d(otpVar);
        }
        ots a = ovbVar.a(otpVar);
        synchronized (this.a.f) {
            oxw oxwVar2 = this.a;
            oxwVar2.g = a;
            oxwVar2.url = a.a.a.g();
        }
        return a;
    }

    public final void b() {
        synchronized (this.a.f) {
            this.b = true;
            this.a.f.notifyAll();
        }
    }
}
