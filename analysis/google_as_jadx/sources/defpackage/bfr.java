package defpackage;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
/* compiled from: PG */
/* renamed from: bfr  reason: default package */
/* loaded from: classes.dex */
public final class bfr extends bfo implements Choreographer.FrameCallback {
    public azj j;
    public float c = 1.0f;
    private boolean m = false;
    public long d = 0;
    public float e = 0.0f;
    public float f = 0.0f;
    public int g = 0;
    public float h = -2.14748365E9f;
    public float i = 2.14748365E9f;
    public boolean k = false;
    public boolean l = false;

    public final float c() {
        azj azjVar = this.j;
        if (azjVar == null) {
            return 0.0f;
        }
        float f = this.f;
        float f2 = azjVar.h;
        return (f - f2) / (azjVar.i - f2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        for (Animator.AnimatorListener animatorListener : this.a) {
            animatorListener.onAnimationCancel(this);
        }
        a(m());
        h();
    }

    public final float d() {
        azj azjVar = this.j;
        if (azjVar == null) {
            return 0.0f;
        }
        float f = this.i;
        if (f == 2.14748365E9f) {
            return azjVar.i;
        }
        return f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        float e;
        float d;
        g();
        azj azjVar = this.j;
        if (azjVar != null && this.k) {
            long j2 = this.d;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float abs = (1.0E9f / azjVar.j) / Math.abs(this.c);
            float f = this.e;
            float f2 = ((float) j3) / abs;
            if (m()) {
                f2 = -f2;
            }
            float f3 = f + f2;
            float e2 = e();
            float d2 = d();
            PointF pointF = bfs.a;
            boolean z = false;
            if (f3 >= e2 && f3 <= d2) {
                z = true;
            }
            float f4 = this.e;
            float a = bfs.a(f3, e(), d());
            this.e = a;
            if (this.l) {
                a = (float) Math.floor(a);
            }
            this.f = a;
            this.d = j;
            if (!this.l || this.e != f4) {
                b();
            }
            if (!z) {
                if (getRepeatCount() != -1 && this.g >= getRepeatCount()) {
                    if (this.c < 0.0f) {
                        d = e();
                    } else {
                        d = d();
                    }
                    this.e = d;
                    this.f = d;
                    h();
                    a(m());
                } else {
                    for (Animator.AnimatorListener animatorListener : this.a) {
                        animatorListener.onAnimationRepeat(this);
                    }
                    this.g++;
                    if (getRepeatMode() == 2) {
                        this.m = !this.m;
                        j();
                    } else {
                        if (m()) {
                            e = d();
                        } else {
                            e = e();
                        }
                        this.e = e;
                        this.f = e;
                    }
                    this.d = j;
                }
            }
            if (this.j != null) {
                float f5 = this.f;
                float f6 = this.h;
                if (f5 < f6 || f5 > this.i) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f6), Float.valueOf(this.i), Float.valueOf(this.f)));
                }
            }
            ayz.a();
        }
    }

    public final float e() {
        azj azjVar = this.j;
        if (azjVar == null) {
            return 0.0f;
        }
        float f = this.h;
        if (f == -2.14748365E9f) {
            return azjVar.h;
        }
        return f;
    }

    public final void f() {
        h();
        a(m());
    }

    public final void g() {
        if (this.k) {
            i(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float f;
        float e;
        if (this.j == null) {
            return 0.0f;
        }
        if (m()) {
            f = d();
            e = this.f;
        } else {
            f = this.f;
            e = e();
        }
        return (f - e) / (d() - e());
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(c());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        azj azjVar = this.j;
        if (azjVar == null) {
            return 0L;
        }
        return azjVar.a();
    }

    public final void h() {
        i(true);
    }

    protected final void i(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.k;
    }

    public final void j() {
        this.c = -this.c;
    }

    public final void k(float f) {
        if (this.e == f) {
            return;
        }
        float a = bfs.a(f, e(), d());
        this.e = a;
        if (this.l) {
            a = (float) Math.floor(a);
        }
        this.f = a;
        this.d = 0L;
        b();
    }

    public final void l(float f, float f2) {
        float f3;
        float f4;
        if (f <= f2) {
            azj azjVar = this.j;
            if (azjVar == null) {
                f3 = -3.4028235E38f;
            } else {
                f3 = azjVar.h;
            }
            if (azjVar == null) {
                f4 = Float.MAX_VALUE;
            } else {
                f4 = azjVar.i;
            }
            float a = bfs.a(f, f3, f4);
            float a2 = bfs.a(f2, f3, f4);
            if (a == this.h && a2 == this.i) {
                return;
            }
            this.h = a;
            this.i = a2;
            k((int) bfs.a(this.f, a, a2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }

    public final boolean m() {
        if (this.c < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.m) {
            this.m = false;
            j();
        }
    }
}
