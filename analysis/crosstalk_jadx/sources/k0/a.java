package k0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
/* loaded from: classes.dex */
public class a extends FrameLayout {

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f11039k = {16842801};

    /* renamed from: l  reason: collision with root package name */
    private static final d f11040l;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11041e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11042f;

    /* renamed from: g  reason: collision with root package name */
    int f11043g;

    /* renamed from: h  reason: collision with root package name */
    int f11044h;

    /* renamed from: i  reason: collision with root package name */
    final Rect f11045i;

    /* renamed from: j  reason: collision with root package name */
    private final c f11046j;

    static {
        b bVar = new b();
        f11040l = bVar;
        bVar.k();
    }

    public ColorStateList getCardBackgroundColor() {
        return f11040l.j(this.f11046j);
    }

    public float getCardElevation() {
        return f11040l.a(this.f11046j);
    }

    public int getContentPaddingBottom() {
        return this.f11045i.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f11045i.left;
    }

    public int getContentPaddingRight() {
        return this.f11045i.right;
    }

    public int getContentPaddingTop() {
        return this.f11045i.top;
    }

    public float getMaxCardElevation() {
        return f11040l.e(this.f11046j);
    }

    public boolean getPreventCornerOverlap() {
        return this.f11042f;
    }

    public float getRadius() {
        return f11040l.g(this.f11046j);
    }

    public boolean getUseCompatPadding() {
        return this.f11041e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        d dVar = f11040l;
        if (!(dVar instanceof b)) {
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(dVar.c(this.f11046j)), View.MeasureSpec.getSize(i10)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(dVar.f(this.f11046j)), View.MeasureSpec.getSize(i11)), mode2);
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f11040l.h(this.f11046j, ColorStateList.valueOf(i10));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f11040l.h(this.f11046j, colorStateList);
    }

    public void setCardElevation(float f10) {
        f11040l.l(this.f11046j, f10);
    }

    public void setMaxCardElevation(float f10) {
        f11040l.i(this.f11046j, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f11044h = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f11043g = i10;
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z9) {
        if (z9 != this.f11042f) {
            this.f11042f = z9;
            f11040l.b(this.f11046j);
        }
    }

    public void setRadius(float f10) {
        f11040l.d(this.f11046j, f10);
    }

    public void setUseCompatPadding(boolean z9) {
        if (this.f11041e != z9) {
            this.f11041e = z9;
            f11040l.m(this.f11046j);
        }
    }
}
