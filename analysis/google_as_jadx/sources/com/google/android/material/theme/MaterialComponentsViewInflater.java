package com.google.android.material.theme;

import android.content.Context;
import android.support.v7.app.AppCompatViewInflater;
import android.support.v7.widget.AppCompatCheckBox;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
/* compiled from: PG */
/* loaded from: classes.dex */
public class MaterialComponentsViewInflater extends AppCompatViewInflater {
    @Override // android.support.v7.app.AppCompatViewInflater
    public final gx a(Context context, AttributeSet attributeSet) {
        return new kox(context, attributeSet);
    }

    @Override // android.support.v7.app.AppCompatViewInflater
    public final gz b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // android.support.v7.app.AppCompatViewInflater
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new kjo(context, attributeSet);
    }

    @Override // android.support.v7.app.AppCompatViewInflater
    public final hk d(Context context, AttributeSet attributeSet) {
        return new kmv(context, attributeSet);
    }

    @Override // android.support.v7.app.AppCompatViewInflater
    public final ig e(Context context, AttributeSet attributeSet) {
        return new kpa(context, attributeSet);
    }
}
