package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
/* compiled from: PG */
/* renamed from: kif  reason: default package */
/* loaded from: classes.dex */
public final class kif extends kik {
    @Override // defpackage.kik
    public final int a(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        return view.getMeasuredHeight() + marginLayoutParams.bottomMargin;
    }

    @Override // defpackage.kik
    public final int b() {
        return 1;
    }

    @Override // defpackage.kik
    public final ViewPropertyAnimator c(View view, int i) {
        return view.animate().translationY(i);
    }

    @Override // defpackage.kik
    public final void d() {
    }
}
