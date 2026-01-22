package defpackage;

import android.content.Context;
import android.telecom.InCallService;
import com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl.CIS;
/* compiled from: PG */
/* renamed from: ddo  reason: default package */
/* loaded from: classes.dex */
public class ddo extends InCallService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    @Override // defpackage.ndy
    /* renamed from: a */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            CIS cis = (CIS) this;
            bkb bkbVar = (bkb) bh();
            cis.f = (Context) bkbVar.e.a.a();
            cis.g = (ddp) bkbVar.e.gN.a();
            cis.h = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
