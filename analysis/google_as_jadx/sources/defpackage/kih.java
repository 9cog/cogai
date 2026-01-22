package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
/* compiled from: PG */
/* renamed from: kih  reason: default package */
/* loaded from: classes.dex */
public final class kih extends kik {
    @Override // defpackage.kik
    public final int a(View view, ViewGroup.MarginLayoutParams marginLayoutParams) {
        return view.getMeasuredWidth() + marginLayoutParams.rightMargin;
    }

    @Override // defpackage.kik
    public final int b() {
        return 0;
    }

    @Override // defpackage.kik
    public final ViewPropertyAnimator c(View view, int i) {
        return view.animate().translationX(i);
    }

    @Override // defpackage.kik
    public final void d() {
    }
}
