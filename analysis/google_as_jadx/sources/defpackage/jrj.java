package defpackage;

import com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jrj  reason: default package */
/* loaded from: classes.dex */
public final class jrj implements oc {
    final /* synthetic */ jrk a;

    public jrj(jrk jrkVar) {
        this.a = jrkVar;
    }

    @Override // defpackage.oc
    public final void a() {
        jrk jrkVar = this.a;
        if (!jrkVar.v) {
            jrkVar.v = true;
            Object bh = jrkVar.bh();
            DownloadActivity downloadActivity = (DownloadActivity) jrkVar;
            bjx bjxVar = (bjx) bh;
            downloadActivity.s = (oan) bjxVar.b.a();
            downloadActivity.q = (mar) bjxVar.d.I.a();
        }
    }
}
