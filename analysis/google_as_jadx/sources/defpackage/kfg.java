package defpackage;

import android.content.Intent;
import com.google.android.libraries.surveys.internal.view.SurveyActivity;
/* compiled from: PG */
/* renamed from: kfg  reason: default package */
/* loaded from: classes.dex */
public final class kfg extends nq {
    final /* synthetic */ SurveyActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfg(SurveyActivity surveyActivity) {
        super(true);
        this.a = surveyActivity;
    }

    @Override // defpackage.nq
    public final void b() {
        kfl kflVar = this.a.p;
        kflVar.m(6);
        if (kflVar.j) {
            kflVar.u.setResult(-1, new Intent().putExtra("EXTRA_BACK_BUTTON_PRESSED", true));
        }
        kflVar.u.finish();
    }
}
