package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
/* compiled from: PG */
/* renamed from: kis  reason: default package */
/* loaded from: classes.dex */
public final class kis implements yb {
    final /* synthetic */ int a;
    final /* synthetic */ BottomSheetBehavior b;

    public kis(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.a = i;
        this.b = bottomSheetBehavior;
    }

    @Override // defpackage.yb
    public final boolean a(View view) {
        this.b.aj(this.a);
        return true;
    }
}
