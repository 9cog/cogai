package defpackage;

import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.as.R;
import com.google.android.setupcompat.view.ButtonBarLayout;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kqc  reason: default package */
/* loaded from: classes.dex */
public final class kqc implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ kqd a;

    public kqc(kqd kqdVar) {
        this.a = kqdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onGlobalLayout() {
        boolean z;
        boolean z2;
        Object obj;
        boolean z3;
        boolean z4;
        LinearLayout.LayoutParams layoutParams;
        boolean z5;
        LinearLayout.LayoutParams layoutParams2;
        kqd kqdVar = this.a;
        Button a = kqdVar.a();
        Button b = kqdVar.b();
        int i = kqdVar.a.getResources().getDisplayMetrics().widthPixels;
        boolean z6 = false;
        if (this.a.a.getResources().getBoolean(R.bool.sucTwoPaneLayoutStyle)) {
            i /= 2;
            if (a != 0) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) a.getLayoutParams();
                if (layoutParams3.leftMargin != 0) {
                    layoutParams3.leftMargin = 0;
                    a.setLayoutParams(layoutParams3);
                }
            }
            this.a.f.setGravity(8388613);
        }
        kqd kqdVar2 = this.a;
        int i2 = ((i - kqdVar2.j) - kqdVar2.k) - kqdVar2.m;
        int i3 = i2 / 2;
        if (a != null && a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (b != null && b.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) a.getLayoutParams();
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) b.getLayoutParams();
            float f = i3;
            boolean h = kqd.h(a, f);
            boolean h2 = kqd.h(b, f);
            if (!h && !h2) {
                if (layoutParams4 != null) {
                    layoutParams4.width = i3;
                    layoutParams4.setMarginStart(this.a.m / 2);
                    a.setLayoutParams(layoutParams4);
                }
                if (layoutParams5 != null) {
                    layoutParams5.width = i3;
                    layoutParams5.setMarginEnd(this.a.m / 2);
                    b.setLayoutParams(layoutParams5);
                }
            } else {
                LinearLayout linearLayout = this.a.f;
                if (linearLayout instanceof ButtonBarLayout) {
                    ButtonBarLayout buttonBarLayout = (ButtonBarLayout) linearLayout;
                    if (kpz.q(buttonBarLayout.getContext())) {
                        buttonBarLayout.a = true;
                    } else {
                        buttonBarLayout.a = false;
                    }
                }
                int i4 = this.a.m / 2;
                layoutParams4.width = i2;
                layoutParams4.bottomMargin = i4;
                a.setLayoutParams(layoutParams4);
                layoutParams5.width = i2;
                layoutParams5.topMargin = i4;
                b.setLayoutParams(layoutParams5);
            }
        } else {
            Object obj2 = null;
            if (a != null) {
                if (b == 0) {
                    obj = a;
                    z3 = true;
                    if (obj == null && b != 0 && b.getVisibility() != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3 && !z4) {
                        if (b != null) {
                            if (a == 0) {
                                obj2 = b;
                                z5 = true;
                                if (obj2 != null && a != 0 && a.getVisibility() != 0) {
                                    z6 = true;
                                }
                                if (z5 && !z6) {
                                    kqd.o.q("There are no button visible in the footer bar.");
                                } else {
                                    layoutParams2 = (LinearLayout.LayoutParams) b.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        layoutParams2.width = i2;
                                        b.setLayoutParams(layoutParams2);
                                    }
                                }
                            } else {
                                obj2 = b;
                            }
                        }
                        z5 = false;
                        if (obj2 != null) {
                            z6 = true;
                        }
                        if (z5) {
                        }
                        layoutParams2 = (LinearLayout.LayoutParams) b.getLayoutParams();
                        if (layoutParams2 != null) {
                        }
                    } else {
                        layoutParams = (LinearLayout.LayoutParams) a.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = i2;
                            a.setLayoutParams(layoutParams);
                        }
                    }
                } else {
                    obj = a;
                }
            } else {
                obj = null;
            }
            z3 = false;
            if (obj == null) {
            }
            z4 = false;
            if (z3) {
            }
            layoutParams = (LinearLayout.LayoutParams) a.getLayoutParams();
            if (layoutParams != null) {
            }
        }
        this.a.f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
