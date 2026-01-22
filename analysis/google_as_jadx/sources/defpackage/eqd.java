package defpackage;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.as.R;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: PG */
/* renamed from: eqd  reason: default package */
/* loaded from: classes.dex */
public final class eqd implements maa {
    final /* synthetic */ eps a;

    public eqd(eps epsVar) {
        this.a = epsVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) eqe.a.e()).i(th)).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3$1", "onFailure", (char) 153, "SurveyManagerImpl.java")).s("Survey cancelled");
        eqe.a(this.a.b, 3);
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        ((lpe) ((lpe) eqe.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$3$1", "onSuccess", 143, "SurveyManagerImpl.java")).s("Survey uploaded");
        eps epsVar = this.a;
        mvt mvtVar = ((eqb) epsVar.a).e;
        kgd kgdVar = new kgd();
        Bundle bundle = new Bundle();
        bundle.putInt("DisplayLogoResId", R.drawable.google_g_logo);
        bundle.putByteArray("Completion", mvtVar.toByteArray());
        kgdVar.aa(bundle);
        Activity activity = epsVar.b;
        if (activity instanceof ah) {
            int i = epsVar.f;
            bd bj = ((ah) activity).bj();
            d dVar = new d(bj);
            dVar.u(i, kgdVar);
            dVar.j();
            kbj kbjVar = new kbj(kgdVar, bj, activity);
            ((CopyOnWriteArrayList) bj.w.b).add(new bdx(kbjVar, (byte[]) null));
        }
    }
}
