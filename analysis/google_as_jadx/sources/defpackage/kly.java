package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kly  reason: default package */
/* loaded from: classes.dex */
public final class kly extends klm {
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final boolean q;

    public kly(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.circularProgressIndicatorStyle, 2132019569);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        TypedArray b = kla.b(context, attributeSet, kmu.b, R.attr.circularProgressIndicatorStyle, 2132019569);
        this.m = b.getInt(0, 0);
        int j = knj.j(context, b, 4, dimensionPixelSize);
        int i = this.a;
        this.n = Math.max(j, i + i);
        this.o = knj.j(context, b, 3, dimensionPixelSize2);
        this.p = b.getInt(2, 0);
        this.q = b.getBoolean(1, true);
        b.recycle();
        a();
    }
}
