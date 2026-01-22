package k0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
class e extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    private float f11047a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f11048b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f11049c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f11050d;

    /* renamed from: e  reason: collision with root package name */
    private float f11051e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f11052f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11053g;

    /* renamed from: h  reason: collision with root package name */
    private ColorStateList f11054h;

    /* renamed from: i  reason: collision with root package name */
    private PorterDuffColorFilter f11055i;

    /* renamed from: j  reason: collision with root package name */
    private ColorStateList f11056j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f11057k;

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f11054h = colorStateList;
        this.f11048b.setColor(colorStateList.getColorForState(getState(), this.f11054h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f11049c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f11050d.set(rect);
        if (this.f11052f) {
            float b10 = f.b(this.f11051e, this.f11047a, this.f11053g);
            this.f11050d.inset((int) Math.ceil(f.a(this.f11051e, this.f11047a, this.f11053g)), (int) Math.ceil(b10));
            this.f11049c.set(this.f11050d);
        }
    }

    public ColorStateList b() {
        return this.f11054h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f11051e;
    }

    public float d() {
        return this.f11047a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z9;
        Paint paint = this.f11048b;
        if (this.f11055i == null || paint.getColorFilter() != null) {
            z9 = false;
        } else {
            paint.setColorFilter(this.f11055i);
            z9 = true;
        }
        RectF rectF = this.f11049c;
        float f10 = this.f11047a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z9) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(float f10, boolean z9, boolean z10) {
        if (f10 == this.f11051e && this.f11052f == z9 && this.f11053g == z10) {
            return;
        }
        this.f11051e = f10;
        this.f11052f = z9;
        this.f11053g = z10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f11050d, this.f11047a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(float f10) {
        if (f10 == this.f11047a) {
            return;
        }
        this.f11047a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f11056j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f11054h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f11054h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z9 = colorForState != this.f11048b.getColor();
        if (z9) {
            this.f11048b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f11056j;
        if (colorStateList2 == null || (mode = this.f11057k) == null) {
            return z9;
        }
        this.f11055i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f11048b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11048b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f11056j = colorStateList;
        this.f11055i = a(colorStateList, this.f11057k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f11057k = mode;
        this.f11055i = a(this.f11056j, mode);
        invalidateSelf();
    }
}
