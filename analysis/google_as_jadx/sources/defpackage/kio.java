package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
/* compiled from: PG */
/* renamed from: kio  reason: default package */
/* loaded from: classes.dex */
public final class kio implements Runnable {
    final /* synthetic */ View a;
    final /* synthetic */ int b;
    final /* synthetic */ BottomSheetBehavior c;

    public kio(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.a = view;
        this.b = i;
        this.c = bottomSheetBehavior;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.al(this.a, this.b, false);
    }
}
