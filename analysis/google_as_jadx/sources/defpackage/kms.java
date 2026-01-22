package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kms  reason: default package */
/* loaded from: classes.dex */
public final class kms extends kmj {
    public static final int[] a = {533, 567, 850, 750};
    public static final int[] b = {1267, 1000, 333, 0};
    private static final Property i = new kmr(Float.class);
    public final Interpolator[] c;
    public final klm d;
    public int e;
    public boolean f;
    public float g;
    akr h;
    private ObjectAnimator l;
    private ObjectAnimator m;

    public kms(Context context, kmt kmtVar) {
        super(2);
        this.e = 0;
        this.h = null;
        this.d = kmtVar;
        this.c = new Interpolator[]{wr.k(context, R.anim.linear_indeterminate_line1_head_interpolator), wr.k(context, R.anim.linear_indeterminate_line1_tail_interpolator), wr.k(context, R.anim.linear_indeterminate_line2_head_interpolator), wr.k(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // defpackage.kmj
    public final void a() {
        ObjectAnimator objectAnimator = this.l;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // defpackage.kmj
    public final void b(akr akrVar) {
        this.h = akrVar;
    }

    @Override // defpackage.kmj
    public final void c() {
        ObjectAnimator objectAnimator = this.m;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            a();
            if (this.j.isVisible()) {
                this.m.setFloatValues(this.g, 1.0f);
                this.m.setDuration((1.0f - this.g) * 1800.0f);
                this.m.start();
            }
        }
    }

    @Override // defpackage.kmj
    public final void d() {
        if (this.l == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, i, 0.0f, 1.0f);
            this.l = ofFloat;
            ofFloat.setDuration(this.d.l * 1800.0f);
            this.l.setInterpolator(null);
            this.l.setRepeatCount(-1);
            this.l.addListener(new kmp(this));
        }
        if (this.m == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, i, 1.0f);
            this.m = ofFloat2;
            ofFloat2.setDuration(this.d.l * 1800.0f);
            this.m.setInterpolator(null);
            this.m.addListener(new kmq(this));
        }
        this.e = 0;
        for (kmh kmhVar : this.k) {
            kmhVar.c = this.d.c[0];
        }
        this.l.start();
    }

    @Override // defpackage.kmj
    public final void e() {
        this.h = null;
    }
}
