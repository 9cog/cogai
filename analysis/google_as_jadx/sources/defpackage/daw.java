package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: daw  reason: default package */
/* loaded from: classes.dex */
public class daw extends bin implements ndy {
    private ndp q;
    private volatile ndb r;
    private final Object s = new Object();
    public boolean p = false;

    public daw() {
        n(new dav(this));
    }

    @Override // defpackage.ni, defpackage.aat
    public final acg K() {
        return ogl.Z(this, super.K());
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: f */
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

    @Override // defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof ndx) {
            ndp a = aV().a();
            this.q = a;
            if (a.b()) {
                this.q.a = L();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ndp ndpVar = this.q;
        if (ndpVar != null) {
            ndpVar.a();
        }
    }
}
