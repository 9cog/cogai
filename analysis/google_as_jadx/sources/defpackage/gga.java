package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: gga  reason: default package */
/* loaded from: classes.dex */
public class gga extends cx implements ndy {
    private ndp p;
    private volatile ndb q;
    private final Object s = new Object();
    public boolean r = false;

    public gga() {
        n(new gfz(this));
    }

    @Override // defpackage.ni, defpackage.aat
    public final acg K() {
        return ogl.Z(this, super.K());
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof ndx) {
            ndp a = aV().a();
            this.p = a;
            if (a.b()) {
                this.p.a = L();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cx, defpackage.ah, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ndp ndpVar = this.p;
        if (ndpVar != null) {
            ndpVar.a();
        }
    }

    @Override // defpackage.ndy
    /* renamed from: r */
    public final ndb aV() {
        if (this.q == null) {
            synchronized (this.s) {
                if (this.q == null) {
                    this.q = new ndb(this);
                }
            }
        }
        return this.q;
    }
}
