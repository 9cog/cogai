package defpackage;

import android.view.View;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;
/* compiled from: PG */
/* renamed from: kfu  reason: default package */
/* loaded from: classes.dex */
public final class kfu extends ws {
    final /* synthetic */ SurveyViewPager a;

    public kfu(SurveyViewPager surveyViewPager) {
        this.a = surveyViewPager;
    }

    @Override // defpackage.ws
    public final void j() {
        this.a.invalidate();
        kcz s = this.a.s();
        if (s != null) {
            s.p();
            s.o();
            View view = s.P;
            if (view != null) {
                view.sendAccessibilityEvent(32);
            }
        }
        this.a.requestLayout();
    }
}
