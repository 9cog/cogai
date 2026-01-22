package defpackage;

import android.content.Context;
import com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.DownloadActivityStarterService;
/* compiled from: PG */
/* renamed from: jrr  reason: default package */
/* loaded from: classes.dex */
public class jrr extends abe implements ndy {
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

    @Override // defpackage.abe, android.app.Service
    public void onCreate() {
        if (!this.c) {
            this.c = true;
            ((DownloadActivityStarterService) this).a = new jrq((Context) ((bkb) bh()).e.a.a());
        }
        super.onCreate();
    }
}
