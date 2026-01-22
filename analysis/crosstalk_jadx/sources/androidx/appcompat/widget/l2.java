package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.h;
/* loaded from: classes.dex */
public class l2 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1214a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f1215b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f1216c;

    private l2(Context context, TypedArray typedArray) {
        this.f1214a = context;
        this.f1215b = typedArray;
    }

    public static l2 t(Context context, int i10, int[] iArr) {
        return new l2(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static l2 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new l2(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static l2 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new l2(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z9) {
        return this.f1215b.getBoolean(i10, z9);
    }

    public int b(int i10, int i11) {
        return this.f1215b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList a10;
        return (!this.f1215b.hasValue(i10) || (resourceId = this.f1215b.getResourceId(i10, 0)) == 0 || (a10 = i.a.a(this.f1214a, resourceId)) == null) ? this.f1215b.getColorStateList(i10) : a10;
    }

    public float d(int i10, float f10) {
        return this.f1215b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1215b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1215b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        return (!this.f1215b.hasValue(i10) || (resourceId = this.f1215b.getResourceId(i10, 0)) == 0) ? this.f1215b.getDrawable(i10) : i.a.b(this.f1214a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f1215b.hasValue(i10) || (resourceId = this.f1215b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return k.b().d(this.f1214a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f1215b.getFloat(i10, f10);
    }

    public Typeface j(int i10, int i11, h.e eVar) {
        int resourceId = this.f1215b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1216c == null) {
            this.f1216c = new TypedValue();
        }
        return androidx.core.content.res.h.h(this.f1214a, resourceId, this.f1216c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1215b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1215b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1215b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1215b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1215b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1215b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1215b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1215b;
    }

    public boolean s(int i10) {
        return this.f1215b.hasValue(i10);
    }

    public void w() {
        this.f1215b.recycle();
    }
}
