package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiPersistentDownloadJobService;
/* compiled from: PG */
/* renamed from: epc  reason: default package */
/* loaded from: classes.dex */
public abstract class epc extends eom {
    private boolean b = false;

    @Override // defpackage.eon
    public final void h() {
        if (!this.b) {
            this.b = true;
            Object bh = bh();
            AiAiPersistentDownloadJobService aiAiPersistentDownloadJobService = (AiAiPersistentDownloadJobService) this;
            ((eom) aiAiPersistentDownloadJobService).a = dyd.b();
            bkb bkbVar = (bkb) bh;
            aiAiPersistentDownloadJobService.b = bkbVar.a();
            aiAiPersistentDownloadJobService.c = nec.b(bkbVar.e.z);
            aiAiPersistentDownloadJobService.d = (Context) bkbVar.e.a.a();
        }
    }

    @Override // defpackage.eon, android.app.Service
    public final void onCreate() {
        h();
        super.onCreate();
    }
}
