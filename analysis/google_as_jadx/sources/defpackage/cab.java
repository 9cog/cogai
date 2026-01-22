package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: cab  reason: default package */
/* loaded from: classes.dex */
public class cab extends cx implements ndy {
    private ndp p;
    private volatile ndb r;
    private final Object s = new Object();
    public boolean q = false;

    public cab() {
        n(new caa(this));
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
        if (this.r == null) {
            synchronized (this.s) {
                if (this.r == null) {
                    this.r = new ndb(this);
                }
            }
        }
        return this.r;
    }
}
