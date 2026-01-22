package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: ci  reason: default package */
/* loaded from: classes.dex */
public class ci extends ViewGroup.MarginLayoutParams {
    public int a;

    public ci() {
        super(-2, -2);
        this.a = 8388627;
    }

    public ci(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ed.b);
        this.a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
    }

    public ci(ci ciVar) {
        super((ViewGroup.MarginLayoutParams) ciVar);
        this.a = 0;
        this.a = ciVar.a;
    }

    public ci(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }
}
