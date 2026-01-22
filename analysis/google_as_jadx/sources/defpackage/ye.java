package defpackage;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ListView;
/* compiled from: PG */
/* renamed from: ye  reason: default package */
/* loaded from: classes.dex */
public final class ye implements View.OnTouchListener {
    private static final int g = ViewConfiguration.getTapTimeout();
    final yc a;
    final View b;
    boolean c;
    boolean d;
    boolean e;
    public final ListView f;
    private final Interpolator h;
    private Runnable i;
    private final float[] j;
    private final float[] k;
    private final int l;
    private final float[] m;
    private final float[] n;
    private final float[] o;
    private boolean p;
    private boolean q;

    public ye(ListView listView) {
        yc ycVar = new yc();
        this.a = ycVar;
        this.h = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.j = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.m = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.n = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.o = fArr5;
        this.b = listView;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f = ((int) ((displayMetrics.density * 1575.0f) + 0.5f)) / 1000.0f;
        fArr5[0] = f;
        fArr5[1] = f;
        float f2 = ((int) ((displayMetrics.density * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f2;
        fArr4[1] = f2;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.l = g;
        ycVar.a = 500;
        ycVar.b = 500;
        this.f = listView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float a(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        if (f < f2) {
            return f2;
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float d(int i, float f, float f2, float f3) {
        float f4;
        float interpolation;
        int i2;
        float a = a(this.j[i] * f2, 0.0f, this.k[i]);
        float e = e(f2 - f, a) - e(f, a);
        if (e < 0.0f) {
            interpolation = -this.h.getInterpolation(-e);
        } else if (e > 0.0f) {
            interpolation = this.h.getInterpolation(e);
        } else {
            f4 = 0.0f;
            i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
            if (i2 != 0) {
                return 0.0f;
            }
            float f5 = this.m[i];
            float f6 = this.n[i];
            float f7 = this.o[i];
            float f8 = f5 * f3;
            if (i2 > 0) {
                return a(f4 * f8, f6, f7);
            }
            return -a((-f4) * f8, f6, f7);
        }
        f4 = a(interpolation, -1.0f, 1.0f);
        i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i2 != 0) {
        }
    }

    private final float e(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.e) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    private final void f() {
        int i = 0;
        if (this.c) {
            this.e = false;
            return;
        }
        yc ycVar = this.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (currentAnimationTimeMillis - ycVar.e);
        int i3 = ycVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        ycVar.i = i;
        ycVar.h = ycVar.a(currentAnimationTimeMillis);
        ycVar.g = currentAnimationTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean b() {
        ListView listView;
        int count;
        yc ycVar = this.a;
        float f = ycVar.d;
        float abs = f / Math.abs(f);
        float f2 = ycVar.c;
        float abs2 = f2 / Math.abs(f2);
        int i = (int) abs;
        if (i != 0 && (count = (listView = this.f).getCount()) != 0) {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i2 = firstVisiblePosition + childCount;
            if (i <= 0 ? !(i >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                return true;
            }
        }
        if (((int) abs2) == 0) {
        }
        return false;
    }

    public final void c(boolean z) {
        if (this.q && !z) {
            f();
        }
        this.q = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
        if (r0 != 3) goto L26;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.q) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                f();
            } else {
                this.d = true;
                this.p = false;
            }
            float d = d(0, motionEvent.getX(), view.getWidth(), this.b.getWidth());
            float d2 = d(1, motionEvent.getY(), view.getHeight(), this.b.getHeight());
            yc ycVar = this.a;
            ycVar.c = d;
            ycVar.d = d2;
            if (!this.e && b()) {
                if (this.i == null) {
                    this.i = new yd(this);
                }
                this.e = true;
                this.c = true;
                if (!this.p && (i = this.l) > 0) {
                    View view2 = this.b;
                    Runnable runnable = this.i;
                    int i2 = wt.a;
                    view2.postOnAnimationDelayed(runnable, i);
                } else {
                    this.i.run();
                }
                this.p = true;
            }
        }
        return false;
    }
}
