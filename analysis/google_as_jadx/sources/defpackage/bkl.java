package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker;
/* compiled from: PG */
/* renamed from: bkl  reason: default package */
/* loaded from: classes.dex */
public final class bkl implements neh {
    private final bkc a;
    private final fhq b;

    public bkl(bkc bkcVar, fhq fhqVar) {
        this.a = bkcVar;
        this.b = fhqVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        return new PeriodicWorker((Context) this.a.a.a(), (WorkerParameters) this.b.c, (hwb) this.a.J.a(), dxu.b());
    }
}
