package defpackage;

import android.view.Window;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dr  reason: default package */
/* loaded from: classes.dex */
public final class dr implements fr {
    final /* synthetic */ ds a;
    private final /* synthetic */ int b;

    public dr(ds dsVar, int i) {
        this.b = i;
        this.a = dsVar;
    }

    @Override // defpackage.fr
    public final void a(fg fgVar, boolean z) {
        fg fgVar2;
        if (this.b != 0) {
            this.a.w(fgVar);
            return;
        }
        fg a = fgVar.a();
        if (a != fgVar) {
            fgVar2 = a;
        } else {
            fgVar2 = fgVar;
        }
        dq t = this.a.t(fgVar2);
        if (t != null) {
            if (a != fgVar) {
                this.a.v(t.a, t, a);
                this.a.x(t, true);
                return;
            }
            this.a.x(t, z);
        }
    }

    @Override // defpackage.fr
    public final boolean b(fg fgVar) {
        Window.Callback u;
        if (this.b != 0) {
            Window.Callback u2 = this.a.u();
            if (u2 != null) {
                u2.onMenuOpened(108, fgVar);
            }
            return true;
        }
        if (fgVar == fgVar.a()) {
            ds dsVar = this.a;
            if (dsVar.u && (u = dsVar.u()) != null && !this.a.B) {
                u.onMenuOpened(108, fgVar);
            }
        }
        return true;
    }
}
