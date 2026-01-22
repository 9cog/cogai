package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.widget.ImageButton;
@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class t extends ImageButton {

    /* renamed from: e  reason: collision with root package name */
    private int f7755e;

    public final void b(int i10, boolean z9) {
        super.setVisibility(i10);
        if (z9) {
            this.f7755e = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f7755e;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        b(i10, true);
    }
}
