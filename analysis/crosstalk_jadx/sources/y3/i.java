package y3;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private long f16489a;

    /* renamed from: b  reason: collision with root package name */
    private long f16490b;

    /* renamed from: c  reason: collision with root package name */
    private TimeInterpolator f16491c;

    /* renamed from: d  reason: collision with root package name */
    private int f16492d;

    /* renamed from: e  reason: collision with root package name */
    private int f16493e;

    public i(long j10, long j11) {
        this.f16491c = null;
        this.f16492d = 0;
        this.f16493e = 1;
        this.f16489a = j10;
        this.f16490b = j11;
    }

    public i(long j10, long j11, TimeInterpolator timeInterpolator) {
        this.f16492d = 0;
        this.f16493e = 1;
        this.f16489a = j10;
        this.f16490b = j11;
        this.f16491c = timeInterpolator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i b(ValueAnimator valueAnimator) {
        i iVar = new i(valueAnimator.getStartDelay(), valueAnimator.getDuration(), f(valueAnimator));
        iVar.f16492d = valueAnimator.getRepeatCount();
        iVar.f16493e = valueAnimator.getRepeatMode();
        return iVar;
    }

    private static TimeInterpolator f(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? a.f16475b : interpolator instanceof AccelerateInterpolator ? a.f16476c : interpolator instanceof DecelerateInterpolator ? a.f16477d : interpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(g());
            valueAnimator.setRepeatMode(h());
        }
    }

    public long c() {
        return this.f16489a;
    }

    public long d() {
        return this.f16490b;
    }

    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f16491c;
        return timeInterpolator != null ? timeInterpolator : a.f16475b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (c() == iVar.c() && d() == iVar.d() && g() == iVar.g() && h() == iVar.h()) {
                return e().getClass().equals(iVar.e().getClass());
            }
            return false;
        }
        return false;
    }

    public int g() {
        return this.f16492d;
    }

    public int h() {
        return this.f16493e;
    }

    public int hashCode() {
        return (((((((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31) + e().getClass().hashCode()) * 31) + g()) * 31) + h();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + g() + " repeatMode: " + h() + "}\n";
    }
}
