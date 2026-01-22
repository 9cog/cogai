package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: klm  reason: default package */
/* loaded from: classes.dex */
public class klm {
    public final int a;
    public final int b;
    public int[] c;
    public int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final float l;

    /* JADX INFO: Access modifiers changed from: protected */
    public klm(Context context, AttributeSet attributeSet, int i, int i2) {
        this.c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        TypedArray b = kla.b(context, attributeSet, kmu.a, i, i2);
        int j = knj.j(context, b, 10, dimensionPixelSize);
        this.a = j;
        this.b = Math.min(knj.j(context, b, 9, 0), Math.round(j / 2.0f));
        this.e = b.getInt(6, 0);
        this.f = b.getInt(1, 0);
        this.g = b.getDimensionPixelSize(4, 0);
        int abs = Math.abs(b.getDimensionPixelSize(13, 0));
        this.h = Math.abs(b.getDimensionPixelSize(14, abs));
        this.i = Math.abs(b.getDimensionPixelSize(15, abs));
        this.j = Math.abs(b.getDimensionPixelSize(11, 0));
        this.k = b.getDimensionPixelSize(12, 0);
        this.l = b.getFloat(2, 1.0f);
        if (!b.hasValue(3)) {
            this.c = new int[]{kjt.h(context, R.attr.colorPrimary, -1)};
        } else if (b.peekValue(3).type != 1) {
            this.c = new int[]{b.getColor(3, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(b.getResourceId(3, -1));
            this.c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (b.hasValue(8)) {
            this.d = b.getColor(8, -1);
        } else {
            this.d = this.c[0];
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
            float f = obtainStyledAttributes.getFloat(0, 0.2f);
            obtainStyledAttributes.recycle();
            this.d = kjt.f(this.d, (int) (f * 255.0f));
        }
        b.recycle();
    }

    public void a() {
        if (this.g >= 0) {
            return;
        }
        throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
    }

    public final boolean b(boolean z) {
        if (this.j <= 0) {
            return false;
        }
        if (!z) {
            if (this.i <= 0) {
                return false;
            }
            return true;
        } else if (this.h <= 0) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean c() {
        if (this.f != 0) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (this.e != 0) {
            return true;
        }
        return false;
    }
}
