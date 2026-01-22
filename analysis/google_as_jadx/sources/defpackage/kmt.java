package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kmt  reason: default package */
/* loaded from: classes.dex */
public final class kmt extends klm {
    public final int m;
    public final int n;
    public boolean o;
    public final int p;

    public kmt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.linearProgressIndicatorStyle, 2132019581);
        TypedArray b = kla.b(context, attributeSet, kmu.c, R.attr.linearProgressIndicatorStyle, 2132019581);
        this.m = b.getInt(0, 1);
        int i = b.getInt(1, 0);
        this.n = i;
        this.p = Math.min(b.getDimensionPixelSize(2, 0), this.a);
        b.recycle();
        a();
        this.o = i == 1;
    }

    @Override // defpackage.klm
    public final void a() {
        super.a();
        if (this.p >= 0) {
            if (this.m == 0) {
                if (this.b > 0 && this.g == 0) {
                    throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
                }
                if (this.c.length < 3) {
                    throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Stop indicator size must be >= 0.");
    }
}
