package n4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.n0;
import androidx.core.widget.c;
import com.google.android.material.internal.p;
import x3.b;
import x3.j;
import x3.k;
/* loaded from: classes.dex */
public class a extends n0 {

    /* renamed from: k  reason: collision with root package name */
    private static final int f11889k = j.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* renamed from: l  reason: collision with root package name */
    private static final int[][] f11890l = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f11891i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11892j;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(v4.a.c(context, attributeSet, i10, r4), attributeSet, i10);
        int i11 = f11889k;
        Context context2 = getContext();
        TypedArray i12 = p.i(context2, attributeSet, k.f16232n3, i10, i11, new int[0]);
        int i13 = k.f16240o3;
        if (i12.hasValue(i13)) {
            c.d(this, o4.c.a(context2, i12, i13));
        }
        this.f11892j = i12.getBoolean(k.f16248p3, false);
        i12.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f11891i == null) {
            int d10 = g4.a.d(this, b.f16116e);
            int d11 = g4.a.d(this, b.colorOnSurface);
            int d12 = g4.a.d(this, b.colorSurface);
            int[][] iArr = f11890l;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = g4.a.k(d12, d10, 1.0f);
            iArr2[1] = g4.a.k(d12, d11, 0.54f);
            iArr2[2] = g4.a.k(d12, d11, 0.38f);
            iArr2[3] = g4.a.k(d12, d11, 0.38f);
            this.f11891i = new ColorStateList(iArr, iArr2);
        }
        return this.f11891i;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f11892j && c.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f11892j = z9;
        c.d(this, z9 ? getMaterialThemeColorsTintList() : null);
    }
}
