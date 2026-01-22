package defpackage;

import android.app.Service;
import com.google.android.libraries.mdi.download.foreground.sting.ForegroundDownloadService;
/* compiled from: PG */
/* renamed from: hxx  reason: default package */
/* loaded from: classes.dex */
public abstract class hxx extends Service implements ndy {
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
            ((ForegroundDownloadService) this).a = (hwb) ((bkb) bh()).e.J.a();
        }
        super.onCreate();
    }
}
