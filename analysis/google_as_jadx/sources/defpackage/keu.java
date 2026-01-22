package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: keu  reason: default package */
/* loaded from: classes.dex */
public final class keu implements ViewTreeObserver.OnScrollChangedListener {
    final /* synthetic */ kev a;

    public keu(kev kevVar) {
        this.a = kevVar;
    }

    private static final void b(View view, float f) {
        if (view != null) {
            view.setElevation(f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
        if (r6 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i) {
        boolean z;
        kev kevVar = this.a;
        if (!kevVar.R) {
            return;
        }
        int scrollY = kevVar.ai.getScrollY();
        int bottom = this.a.ah.getBottom();
        int scrollY2 = this.a.ai.getScrollY() + i;
        if (this.a.ah.getBottom() > i) {
            z = true;
        } else {
            z = false;
        }
        if (z && scrollY != 0) {
            kev kevVar2 = this.a;
            b(kevVar2.af, kevVar2.w().getDimensionPixelSize(R.dimen.survey_question_view_elevation));
        } else {
            b(this.a.af, 0.0f);
        }
        if (bottom != scrollY2) {
            kev kevVar3 = this.a;
            b(kevVar3.ag, kevVar3.w().getDimensionPixelSize(R.dimen.survey_controls_view_elevation));
            return;
        }
        b(this.a.ag, 0.0f);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        kev kevVar = this.a;
        if (!kevVar.aA()) {
            return;
        }
        a(kevVar.ai.getHeight());
    }
}
