package defpackage;

import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService;
/* compiled from: PG */
/* renamed from: epd  reason: default package */
/* loaded from: classes.dex */
public abstract class epd extends iws implements ndy {
    private volatile ndr a;
    private final Object f = new Object();
    private boolean g = false;

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    @Override // defpackage.ndy
    /* renamed from: d */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.f) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        if (!this.g) {
            this.g = true;
            ((AiAiSuperpacksService) this).a = nec.b(((bkb) bh()).e.C);
        }
        super.onCreate();
    }
}
