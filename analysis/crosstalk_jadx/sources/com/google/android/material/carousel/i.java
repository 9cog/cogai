package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
public final class i extends d {

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f7369b = {1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f7370c = {1, 0};

    /* renamed from: a  reason: collision with root package name */
    private int f7371a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.carousel.d
    public f d(b bVar, View view) {
        float b10 = bVar.b();
        if (bVar.f()) {
            b10 = bVar.a();
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.f()) {
            f10 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f11 = f10;
        float h10 = e.h(view.getContext()) + f11;
        float g10 = e.g(view.getContext()) + f11;
        float min = Math.min(measuredHeight + f11, b10);
        float b11 = u0.a.b((measuredHeight / 3.0f) + f11, e.h(view.getContext()) + f11, e.g(view.getContext()) + f11);
        float f12 = (min + b11) / 2.0f;
        int[] iArr = f7369b;
        if (b10 < 2.0f * h10) {
            iArr = new int[]{0};
        }
        int[] iArr2 = f7370c;
        if (bVar.d() == 1) {
            iArr = d.a(iArr);
            iArr2 = d.a(iArr2);
        }
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int ceil = (int) Math.ceil(b10 / min);
        int max = (ceil - ((int) Math.max(1.0d, Math.floor(((b10 - (e.i(iArr4) * f12)) - (e.i(iArr3) * g10)) / min)))) + 1;
        int[] iArr5 = new int[max];
        for (int i10 = 0; i10 < max; i10++) {
            iArr5[i10] = ceil - i10;
        }
        a c10 = a.c(b10, b11, h10, g10, iArr3, f12, iArr4, min, iArr5);
        this.f7371a = c10.e();
        if (f(c10, bVar.e())) {
            c10 = a.c(b10, b11, h10, g10, new int[]{c10.f7334c}, f12, new int[]{c10.f7335d}, min, new int[]{c10.f7338g});
        }
        return e.d(view.getContext(), f11, b10, c10, bVar.d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.carousel.d
    public boolean e(b bVar, int i10) {
        return (i10 < this.f7371a && bVar.e() >= this.f7371a) || (i10 >= this.f7371a && bVar.e() < this.f7371a);
    }

    boolean f(a aVar, int i10) {
        int e10 = aVar.e() - i10;
        boolean z9 = e10 > 0 && (aVar.f7334c > 0 || aVar.f7335d > 1);
        while (e10 > 0) {
            int i11 = aVar.f7334c;
            if (i11 > 0) {
                aVar.f7334c = i11 - 1;
            } else {
                int i12 = aVar.f7335d;
                if (i12 > 1) {
                    aVar.f7335d = i12 - 1;
                }
            }
            e10--;
        }
        return z9;
    }
}
