package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
/* compiled from: PG */
/* renamed from: kld  reason: default package */
/* loaded from: classes.dex */
public final class kld implements wd {
    final /* synthetic */ klf a;
    final /* synthetic */ kiq b;

    public kld(kiq kiqVar, klf klfVar) {
        this.b = kiqVar;
        this.a = klfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
        if (r7 == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    @Override // defpackage.wd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xn a(View view, xn xnVar) {
        int i;
        int i2;
        klf klfVar = new klf(this.a);
        um f = xnVar.f(7);
        int i3 = f.c;
        um f2 = xnVar.f(32);
        kiq kiqVar = this.b;
        kiqVar.b.m = i3;
        boolean o = kjt.o(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        BottomSheetBehavior bottomSheetBehavior = kiqVar.b;
        if (bottomSheetBehavior.f) {
            bottomSheetBehavior.l = xnVar.a();
            paddingBottom = klfVar.d + kiqVar.b.l;
        }
        BottomSheetBehavior bottomSheetBehavior2 = kiqVar.b;
        if (bottomSheetBehavior2.g) {
            if (o) {
                i2 = klfVar.c;
            } else {
                i2 = klfVar.a;
            }
            paddingLeft = i2 + f.b;
        }
        if (bottomSheetBehavior2.h) {
            if (o) {
                i = klfVar.a;
            } else {
                i = klfVar.c;
            }
            paddingRight = i + f.d;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z = true;
        boolean z2 = false;
        if (kiqVar.b.i) {
            int i4 = marginLayoutParams.leftMargin;
            int i5 = f.b;
            if (i4 != i5) {
                marginLayoutParams.leftMargin = i5;
                z2 = true;
            }
        }
        if (kiqVar.b.j) {
            int i6 = marginLayoutParams.rightMargin;
            int i7 = f.d;
            if (i6 != i7) {
                marginLayoutParams.rightMargin = i7;
                if (kiqVar.b.k) {
                    int i8 = marginLayoutParams.topMargin;
                    int i9 = f.c;
                    if (i8 != i9) {
                        marginLayoutParams.topMargin = i9;
                        view.setLayoutParams(marginLayoutParams);
                        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                        boolean z3 = kiqVar.a;
                        if (z3) {
                            kiqVar.b.e = f2.e;
                        }
                        BottomSheetBehavior bottomSheetBehavior3 = kiqVar.b;
                        if (bottomSheetBehavior3.f || z3) {
                            bottomSheetBehavior3.ao();
                        }
                        return xnVar;
                    }
                }
            }
        }
        z = z2;
        if (kiqVar.b.k) {
        }
    }
}
