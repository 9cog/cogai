package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: kix  reason: default package */
/* loaded from: classes.dex */
public final class kix {
    public int a;
    public boolean b;
    final /* synthetic */ BottomSheetBehavior c;
    private final Runnable d = new kiw(this);

    public kix(BottomSheetBehavior bottomSheetBehavior) {
        this.c = bottomSheetBehavior;
    }

    public final void a(int i) {
        WeakReference weakReference = this.c.A;
        if (weakReference != null && weakReference.get() != null) {
            this.a = i;
            if (!this.b) {
                ((View) this.c.A.get()).postOnAnimation(this.d);
                this.b = true;
            }
        }
    }
}
