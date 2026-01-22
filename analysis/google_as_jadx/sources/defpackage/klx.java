package defpackage;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: klx  reason: default package */
/* loaded from: classes.dex */
public final class klx extends kmj {
    public final TimeInterpolator c;
    public final klm d;
    public int e;
    public float f;
    public float g;
    akr h;
    private ObjectAnimator n;
    private ObjectAnimator o;
    private static final TimeInterpolator i = khf.b;
    public static final int[] a = {0, 1500, 3000, 4500};
    public static final float[] b = {0.1f, 0.87f};
    private static final Property l = new klv(Float.class);
    private static final Property m = new klw(Float.class);

    public klx(Context context, kly klyVar) {
        super(1);
        this.e = 0;
        this.h = null;
        this.d = klyVar;
        this.c = kjt.l(context, R.attr.motionEasingStandardInterpolator, i);
    }

    @Override // defpackage.kmj
    public final void a() {
        ObjectAnimator objectAnimator = this.n;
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
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null && !objectAnimator.isRunning()) {
            if (this.j.isVisible()) {
                this.o.start();
            } else {
                a();
            }
        }
    }

    @Override // defpackage.kmj
    public final void d() {
        if (this.n == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, l, 0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.setDuration(this.d.l * 6000.0f);
            this.n.setInterpolator(null);
            this.n.setRepeatCount(-1);
            this.n.addListener(new klt(this));
        }
        if (this.o == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, m, 0.0f, 1.0f);
            this.o = ofFloat2;
            ofFloat2.setDuration(this.d.l * 500.0f);
            this.o.addListener(new klu(this));
        }
        this.e = 0;
        ((kmh) this.k.get(0)).c = this.d.c[0];
        this.g = 0.0f;
        this.n.start();
    }

    @Override // defpackage.kmj
    public final void e() {
        this.h = null;
    }
}
