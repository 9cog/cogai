package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.n;
import androidx.appcompat.widget.d;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.n0;
import c4.a;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.w;
/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends n {
    @Override // androidx.appcompat.app.n
    protected d c(Context context, AttributeSet attributeSet) {
        return new w(context, attributeSet);
    }

    @Override // androidx.appcompat.app.n
    protected f d(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.n
    protected g e(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.n
    protected n0 k(Context context, AttributeSet attributeSet) {
        return new n4.a(context, attributeSet);
    }

    @Override // androidx.appcompat.app.n
    protected d1 o(Context context, AttributeSet attributeSet) {
        return new u4.a(context, attributeSet);
    }
}
