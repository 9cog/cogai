package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
/* compiled from: PG */
/* renamed from: kir  reason: default package */
/* loaded from: classes.dex */
public final class kir extends yt {
    final /* synthetic */ BottomSheetBehavior a;

    public kir(BottomSheetBehavior bottomSheetBehavior) {
        this.a = bottomSheetBehavior;
    }

    @Override // defpackage.yt
    public final void c(int i) {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.a;
            if (bottomSheetBehavior.v) {
                bottomSheetBehavior.ak(1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
        if (java.lang.Math.abs(r6.getTop() - r5.a.ae()) < java.lang.Math.abs(r6.getTop() - r5.a.p)) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
        if (java.lang.Math.abs(r7 - r8.p) < java.lang.Math.abs(r7 - r8.r)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
        if (java.lang.Math.abs(r7 - r8.o) < java.lang.Math.abs(r7 - r8.r)) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
        if (r7 < java.lang.Math.abs(r7 - r8.r)) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e8, code lost:
        if (java.lang.Math.abs(r7 - r0) < java.lang.Math.abs(r7 - r8.r)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r7 > r5.a.p) goto L6;
     */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view, float f, float f2) {
        int i = 6;
        if (f2 < 0.0f) {
            if (!this.a.a) {
                int top = view.getTop();
                System.currentTimeMillis();
            }
            i = 3;
        } else {
            BottomSheetBehavior bottomSheetBehavior = this.a;
            if (bottomSheetBehavior.t && bottomSheetBehavior.an(view, f2)) {
                if (Math.abs(f) >= Math.abs(f2) || f2 <= this.a.b) {
                    int top2 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior2 = this.a;
                    if (top2 <= (bottomSheetBehavior2.z + bottomSheetBehavior2.ae()) / 2) {
                        if (!this.a.a) {
                        }
                        i = 3;
                    }
                }
                i = 5;
            } else if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                if (!this.a.a) {
                    int top3 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior3 = this.a;
                }
                i = 4;
            } else {
                int top4 = view.getTop();
                BottomSheetBehavior bottomSheetBehavior4 = this.a;
                if (!bottomSheetBehavior4.a) {
                    int i2 = bottomSheetBehavior4.p;
                    if (top4 < i2) {
                    }
                }
            }
        }
        this.a.al(view, i, true);
    }

    @Override // defpackage.yt
    public final boolean e(View view, int i) {
        View view2;
        BottomSheetBehavior bottomSheetBehavior = this.a;
        int i2 = bottomSheetBehavior.w;
        if (i2 == 1 || bottomSheetBehavior.D) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.C == i) {
            WeakReference weakReference = bottomSheetBehavior.B;
            if (weakReference != null) {
                view2 = (View) weakReference.get();
            } else {
                view2 = null;
            }
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = this.a.A;
        if (weakReference2 == null || weakReference2.get() != view) {
            return false;
        }
        return true;
    }

    @Override // defpackage.yt
    public final int f(View view, int i) {
        return view.getLeft();
    }

    @Override // defpackage.yt
    public final int g(View view, int i) {
        return ta.D(i, this.a.ae(), h());
    }

    @Override // defpackage.yt
    public final int h() {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        if (bottomSheetBehavior.am()) {
            return bottomSheetBehavior.z;
        }
        return bottomSheetBehavior.r;
    }

    @Override // defpackage.yt
    public final void i(View view, int i, int i2) {
        this.a.ag(i2);
    }
}
