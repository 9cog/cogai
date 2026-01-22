package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
/* compiled from: PG */
/* renamed from: eqi  reason: default package */
/* loaded from: classes.dex */
public final class eqi extends ViewGroup {
    public final int[] a;
    public final Paint b;
    public final int c;
    public PopupWindow d;
    public boolean e;
    public View f;
    public int g;
    public View h;
    public Rect i;
    public int j;
    private final Path k;
    private final RectF l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private boolean r;
    private final float s;
    private final float t;

    public eqi(Context context) {
        super(context);
        this.s = 1.0f;
        this.t = -1.0f;
        setWillNotDraw(false);
        this.a = new int[2];
        this.k = new Path();
        this.l = new RectF();
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.m = ftc.j(displayMetrics, 16);
        this.n = ftc.j(displayMetrics, 5);
        this.o = ftc.j(displayMetrics, 8);
        this.p = ftc.j(displayMetrics, 10);
        this.q = ftc.j(displayMetrics, 25);
        this.c = ftc.j(displayMetrics, -10);
        this.e = true;
    }

    private static int a(int i, int i2, int i3) {
        return Math.min(i3, Math.max(i2, i));
    }

    private final Rect b() {
        WindowManager windowManager = (WindowManager) getContext().getSystemService(WindowManager.class);
        hgz.at(windowManager);
        return windowManager.getCurrentWindowMetrics().getBounds();
    }

    private final void c(Canvas canvas) {
        int[] iArr = this.a;
        getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.h.getLocationOnScreen(iArr);
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        this.h.getLocationInWindow(iArr);
        iArr[0] = i3 + iArr[0];
        iArr[1] = i4 + iArr[1];
        canvas.save();
        int i5 = this.g;
        if (ftc.m(i5)) {
            canvas.translate(this.n - this.a[0], 0.0f);
        } else if (i5 == 5 || i5 == 6) {
            canvas.translate(0.0f, this.n - this.a[1]);
        }
        canvas.drawPath(this.k, this.b);
        canvas.restore();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        canvas.save();
        int i = this.g;
        if (i == 2 || i == 6) {
            c(canvas);
        }
        RectF rectF = this.l;
        float f = this.q;
        canvas.drawRoundRect(rectF, f, f, this.b);
        int i2 = this.g;
        if (i2 == 1 || i2 == 5) {
            c(canvas);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int height;
        int i11;
        int i12;
        int i13;
        View view = this.f;
        int i14 = this.g;
        int i15 = 0;
        int i16 = i14 == 6 ? this.o : 0;
        int i17 = this.m;
        view.layout(i17 + i16, (i14 == 2 ? this.o : 0) + i17, ((i3 - i) - i17) - (i14 == 5 ? this.o : 0), ((i4 - i2) - i17) - (i14 == 1 ? this.o : 0));
        Rect b = b();
        int width = b.width();
        int height2 = b.height();
        int i18 = this.g;
        if (i18 == 1) {
            int i19 = this.n;
            i5 = width - (i19 + i19);
            i6 = this.i.top;
            i7 = this.n;
        } else if (i18 == 2) {
            int i20 = this.n;
            i5 = width - (i20 + i20);
            i6 = (height2 - this.i.top) - this.i.height();
            i7 = this.n;
        } else {
            if (i18 == 5) {
                int i21 = this.i.left;
                int i22 = this.n;
                i5 = i21 - i22;
                i8 = height2 - (i22 + i22);
            } else if (i18 == 6) {
                int width2 = (width - this.i.left) - this.i.width();
                int i23 = this.n;
                i8 = height2 - (i23 + i23);
                i5 = width2 - i23;
            } else {
                throw new IllegalStateException();
            }
            measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE));
            int i24 = this.i.left;
            int i25 = this.i.top;
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            i9 = this.g;
            if (i9 != 1) {
                height = -measuredHeight;
            } else if (i9 == 2) {
                height = this.i.height();
            } else if (i9 == 5) {
                i15 = -measuredWidth;
                height = (this.i.height() - measuredHeight) / 2;
            } else if (i9 == 6) {
                i15 = this.i.width();
                height = (this.i.height() - measuredHeight) / 2;
            } else {
                i10 = 0;
                int i26 = i25 + i15;
                int i27 = wt.a;
                int layoutDirection = getLayoutDirection();
                if (ftc.m(this.g)) {
                    int i28 = this.j;
                    if (i28 != 1) {
                        if (i28 == 2) {
                            i24 += (this.i.width() - measuredWidth) / 2;
                        } else {
                            throw new IllegalStateException();
                        }
                    } else if (layoutDirection == 1) {
                        i24 = (i24 + this.i.width()) - measuredWidth;
                    }
                } else {
                    i24 += i10;
                }
                int i29 = this.n;
                this.d.update(a(i24, i29, (width - i29) - measuredWidth), a(i26, i29, (height2 - i29) - measuredHeight), measuredWidth, measuredHeight, true);
                i11 = this.j;
                if (i11 == 1) {
                    int i30 = this.n;
                    i12 = (this.p / 2) + i30 + i30;
                } else if (i11 == 2) {
                    i12 = this.i.width() / 2;
                } else {
                    throw new IllegalStateException();
                }
                if (getLayoutDirection() == 1) {
                    i12 = this.i.width() - i12;
                }
                int i31 = i12 + this.i.left;
                this.k.reset();
                i13 = this.g;
                if (i13 == 1) {
                    this.k.moveTo((i31 - this.n) - (this.p / 2.0f), this.l.bottom);
                    this.k.rLineTo(this.p, 0.0f);
                    this.k.rLineTo((-this.p) / 2.0f, this.o);
                    this.k.rLineTo((-this.p) / 2.0f, -this.o);
                    this.k.close();
                    return;
                } else if (i13 == 2) {
                    this.k.moveTo((i31 - this.n) + (this.p / 2.0f), this.l.top);
                    this.k.rLineTo(-this.p, 0.0f);
                    this.k.rLineTo(this.p / 2.0f, -this.o);
                    this.k.rLineTo(this.p / 2.0f, this.o);
                    this.k.close();
                    return;
                } else if (i13 == 5) {
                    this.k.moveTo(this.l.right, (this.i.centerY() - this.n) - (this.p / 2.0f));
                    this.k.rLineTo(this.o, this.p / 2.0f);
                    this.k.rLineTo(-this.o, this.p / 2.0f);
                    this.k.rLineTo(0.0f, -this.p);
                    this.k.close();
                    return;
                } else if (i13 == 6) {
                    this.k.moveTo(this.l.left, (this.i.centerY() - this.n) - (this.p / 2.0f));
                    this.k.rLineTo(0.0f, this.p);
                    this.k.rLineTo(-this.o, (-this.p) / 2.0f);
                    this.k.rLineTo(this.o, (-this.p) / 2.0f);
                    this.k.close();
                    return;
                } else {
                    return;
                }
            }
            int i32 = height;
            i10 = i15;
            i15 = i32;
            int i262 = i25 + i15;
            int i272 = wt.a;
            int layoutDirection2 = getLayoutDirection();
            if (ftc.m(this.g)) {
            }
            int i292 = this.n;
            this.d.update(a(i24, i292, (width - i292) - measuredWidth), a(i262, i292, (height2 - i292) - measuredHeight), measuredWidth, measuredHeight, true);
            i11 = this.j;
            if (i11 == 1) {
            }
            if (getLayoutDirection() == 1) {
            }
            int i312 = i12 + this.i.left;
            this.k.reset();
            i13 = this.g;
            if (i13 == 1) {
            }
        }
        i8 = i6 - i7;
        measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE));
        int i242 = this.i.left;
        int i252 = this.i.top;
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        i9 = this.g;
        if (i9 != 1) {
        }
        int i322 = height;
        i10 = i15;
        i15 = i322;
        int i2622 = i252 + i15;
        int i2722 = wt.a;
        int layoutDirection22 = getLayoutDirection();
        if (ftc.m(this.g)) {
        }
        int i2922 = this.n;
        this.d.update(a(i242, i2922, (width - i2922) - measuredWidth2), a(i2622, i2922, (height2 - i2922) - measuredHeight2), measuredWidth2, measuredHeight2, true);
        i11 = this.j;
        if (i11 == 1) {
        }
        if (getLayoutDirection() == 1) {
        }
        int i3122 = i12 + this.i.left;
        this.k.reset();
        i13 = this.g;
        if (i13 == 1) {
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        float f;
        int i3;
        int i4;
        if (!this.r && (i4 = this.g) != 0) {
            this.g = ftc.k(i4, this);
            this.r = true;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i5 = this.m;
        int i6 = i5 + i5;
        int i7 = size - i6;
        int i8 = size2 - i6;
        int i9 = this.g;
        if (ftc.m(i9)) {
            i8 -= this.o;
        } else if (i9 == 5 || i9 == 6) {
            i7 -= this.o;
        }
        float f2 = this.s;
        float f3 = this.t;
        int i10 = (f3 > (-1.0f) ? 1 : (f3 == (-1.0f) ? 0 : -1));
        int min = Math.min((int) (b().width() * f2), i7);
        if (i10 != 0) {
            min = (int) Math.min(min, f3);
        }
        int i11 = 0;
        this.f.measure(View.MeasureSpec.makeMeasureSpec(min, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i8, 0));
        if (this.f.getMeasuredHeight() > i8) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE));
        }
        int measuredWidth = this.f.getMeasuredWidth();
        int i12 = this.m;
        int i13 = measuredWidth + i12 + i12;
        int measuredHeight = this.f.getMeasuredHeight();
        int i14 = this.m;
        int i15 = measuredHeight + i14 + i14;
        RectF rectF = this.l;
        int i16 = this.g;
        float f4 = 0.0f;
        if (i16 == 6) {
            f = this.o;
        } else {
            f = 0.0f;
        }
        if (i16 == 2) {
            f4 = this.o;
        }
        if (i16 == 6) {
            i3 = this.o;
        } else {
            i3 = 0;
        }
        int i17 = i13 + i3;
        if (i16 == 2) {
            i11 = this.o;
        }
        rectF.set(f, f4, i17, i15 + i11);
        int width = (int) this.l.width();
        int height = (int) this.l.height();
        int i18 = this.g;
        if (ftc.m(i18)) {
            height += this.o;
        } else if (i18 == 5 || i18 == 6) {
            width += this.o;
        }
        setMeasuredDimension(width, height);
    }
}
