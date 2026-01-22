package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
/* compiled from: PG */
/* renamed from: kls  reason: default package */
/* loaded from: classes.dex */
public final class kls extends kmj {
    public static final int[] a = {0, 1350, 2700, 4050};
    public static final int[] b = {667, 2017, 3367, 4717};
    public static final int[] c = {1000, 2350, 3700, 5050};
    private static final Property l = new klq(Float.class);
    private static final Property m = new klr(Float.class);
    public final aaj d;
    public final klm e;
    public int f;
    public float g;
    public float h;
    akr i;
    private ObjectAnimator n;
    private ObjectAnimator o;

    public kls(kly klyVar) {
        super(1);
        this.f = 0;
        this.i = null;
        this.e = klyVar;
        this.d = new aaj();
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
        this.i = akrVar;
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
            ofFloat.setDuration(this.e.l * 5400.0f);
            this.n.setInterpolator(null);
            this.n.setRepeatCount(-1);
            this.n.addListener(new klo(this));
        }
        if (this.o == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, m, 0.0f, 1.0f);
            this.o = ofFloat2;
            ofFloat2.setDuration(this.e.l * 333.0f);
            this.o.setInterpolator(this.d);
            this.o.addListener(new klp(this));
        }
        this.f = 0;
        ((kmh) this.k.get(0)).c = this.e.c[0];
        this.h = 0.0f;
        this.n.start();
    }

    @Override // defpackage.kmj
    public final void e() {
        this.i = null;
    }
}
