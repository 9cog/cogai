package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: jrk  reason: default package */
/* loaded from: classes.dex */
public class jrk extends cx implements ndy {
    private ndp p;
    private volatile ndb q;
    private final Object r = new Object();
    public boolean v = false;

    public jrk() {
        n(new jrj(this));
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
    /* renamed from: s */
    public final ndb aV() {
        if (this.q == null) {
            synchronized (this.r) {
                if (this.q == null) {
                    this.q = new ndb(this);
                }
            }
        }
        return this.q;
    }
}
