package defpackage;

import android.hardware.display.DisplayManager;
/* compiled from: PG */
/* renamed from: dll  reason: default package */
/* loaded from: classes.dex */
final class dll implements DisplayManager.DisplayListener {
    final /* synthetic */ dlo a;

    public dll(dlo dloVar) {
        this.a = dloVar;
    }

    private final void a() {
        dlo dloVar = this.a;
        int k = dlo.k(dloVar.l(), dloVar.l);
        Object obj = dloVar.o.a;
        if (obj != null) {
            ((dmc) obj).M(k);
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final synchronized void onDisplayAdded(int i) {
        if (this.a.g == 1) {
            a();
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final synchronized void onDisplayRemoved(int i) {
        dlo dloVar = this.a;
        if (dloVar.g == 1) {
            if (dloVar.l == i) {
                dloVar.j(0);
            } else {
                a();
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
    }
}
