package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.common.survey.impl.SurveyActivity;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: epp  reason: default package */
/* loaded from: classes.dex */
public final class epp implements oc {
    final /* synthetic */ epq a;

    public epp(epq epqVar) {
        this.a = epqVar;
    }

    @Override // defpackage.oc
    public final void a() {
        epq epqVar = this.a;
        if (!epqVar.p) {
            epqVar.p = true;
            Object bh = epqVar.bh();
            SurveyActivity surveyActivity = (SurveyActivity) epqVar;
            surveyActivity.q = new eqe();
            bkc bkcVar = ((bjx) bh).d;
            surveyActivity.r = new eqb(new ggp((nfx) bkcVar.Y.a(), (byte[]) null), (Context) bkcVar.a.a());
        }
    }
}
