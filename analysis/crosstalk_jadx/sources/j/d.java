package j;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class d extends Drawable {

    /* renamed from: m  reason: collision with root package name */
    private static final float f10777m = (float) Math.toRadians(45.0d);

    /* renamed from: a  reason: collision with root package name */
    private final Paint f10778a;

    /* renamed from: b  reason: collision with root package name */
    private float f10779b;

    /* renamed from: c  reason: collision with root package name */
    private float f10780c;

    /* renamed from: d  reason: collision with root package name */
    private float f10781d;

    /* renamed from: e  reason: collision with root package name */
    private float f10782e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10783f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f10784g;

    /* renamed from: h  reason: collision with root package name */
    private final int f10785h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10786i;

    /* renamed from: j  reason: collision with root package name */
    private float f10787j;

    /* renamed from: k  reason: collision with root package name */
    private float f10788k;

    /* renamed from: l  reason: collision with root package name */
    private int f10789l;

    private static float a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public void b(float f10) {
        if (this.f10787j != f10) {
            this.f10787j = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f10;
        Rect bounds = getBounds();
        int i10 = this.f10789l;
        boolean z9 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? androidx.core.graphics.drawable.a.f(this) == 0 : androidx.core.graphics.drawable.a.f(this) == 1))) {
            z9 = true;
        }
        float f11 = this.f10779b;
        float a10 = a(this.f10780c, (float) Math.sqrt(f11 * f11 * 2.0f), this.f10787j);
        float a11 = a(this.f10780c, this.f10781d, this.f10787j);
        float round = Math.round(a(0.0f, this.f10788k, this.f10787j));
        float a12 = a(0.0f, f10777m, this.f10787j);
        float a13 = a(z9 ? 0.0f : -180.0f, z9 ? 180.0f : 0.0f, this.f10787j);
        double d10 = a10;
        double d11 = a12;
        boolean z10 = z9;
        float round2 = (float) Math.round(Math.cos(d11) * d10);
        float round3 = (float) Math.round(d10 * Math.sin(d11));
        this.f10784g.rewind();
        float a14 = a(this.f10782e + this.f10778a.getStrokeWidth(), -this.f10788k, this.f10787j);
        float f12 = (-a11) / 2.0f;
        this.f10784g.moveTo(f12 + round, 0.0f);
        this.f10784g.rLineTo(a11 - (round * 2.0f), 0.0f);
        this.f10784g.moveTo(f12, a14);
        this.f10784g.rLineTo(round2, round3);
        this.f10784g.moveTo(f12, -a14);
        this.f10784g.rLineTo(round2, -round3);
        this.f10784g.close();
        canvas.save();
        float strokeWidth = this.f10778a.getStrokeWidth();
        float height = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (height - (2.0f * f10))) / 4) * 2) + (strokeWidth * 1.5f) + this.f10782e);
        if (this.f10783f) {
            canvas.rotate(a13 * (this.f10786i ^ z10 ? -1 : 1));
        } else if (z10) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f10784g, this.f10778a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f10785h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f10785h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f10778a.getAlpha()) {
            this.f10778a.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10778a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
