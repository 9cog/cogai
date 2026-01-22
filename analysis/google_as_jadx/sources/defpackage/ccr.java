package defpackage;

import android.app.Service;
import com.google.android.apps.miphone.aiai.captions.CaptionsService;
/* compiled from: PG */
/* renamed from: ccr  reason: default package */
/* loaded from: classes.dex */
public abstract class ccr extends Service implements ndy {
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
    public final void onCreate() {
        if (!this.c) {
            this.c = true;
            bh();
            CaptionsService captionsService = (CaptionsService) this;
        }
        super.onCreate();
    }
}
