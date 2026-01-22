package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: cyo  reason: default package */
/* loaded from: classes.dex */
final class cyo extends ckp {
    final /* synthetic */ cky a;
    final /* synthetic */ Context b;
    final /* synthetic */ cyq c;

    public cyo(cyq cyqVar, cky ckyVar, Context context) {
        this.a = ckyVar;
        this.b = context;
        this.c = cyqVar;
    }

    @Override // defpackage.ckq
    public final void f(boolean z) {
        cyp cypVar;
        if (z) {
            cypVar = cyp.DOWNLOAD_SUCCESS;
        } else {
            cypVar = cyp.DOWNLOAD_FAILED;
        }
        this.c.b.i(cypVar);
        try {
            this.a.b.j(this);
            ckz.c(this.b, this.a);
        } catch (RemoteException e) {
            ((lpe) ((lpe) ((lpe) cyq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$3", "onForegroundDownloadCompleted", (char) 154, "ForegroundDownloadViewModel.java")).s("removeListener(): Remote error removing the listener");
        }
    }

    @Override // defpackage.ckq
    public final void k() {
    }

    @Override // defpackage.ckq
    public final void l() {
    }

    @Override // defpackage.ckq
    public final void e(String str) {
    }

    @Override // defpackage.ckq
    public final void g(String str) {
    }

    @Override // defpackage.ckq
    public final void h(Bundle bundle) {
    }

    @Override // defpackage.ckq
    public final void i(String str) {
    }

    @Override // defpackage.ckq
    public final void j(boolean z) {
    }

    @Override // defpackage.ckq
    public final void m(Bundle bundle) {
    }
}
