package com.google.android.libraries.surveys.internal.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ScrollViewWithSizeCallback extends ScrollView {
    public keu a;

    public ScrollViewWithSizeCallback(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ScrollView, android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        keu keuVar = this.a;
        if (keuVar != null && i4 != i2 && i2 != 0) {
            keuVar.a(i2);
        }
    }
}
