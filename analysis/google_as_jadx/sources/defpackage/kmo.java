package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
/* compiled from: PG */
/* renamed from: kmo  reason: default package */
/* loaded from: classes.dex */
public final class kmo extends kmj {
    public static final /* synthetic */ int f = 0;
    private static final Property g = new kmn(Float.class);
    public final aaj a;
    public final klm b;
    public int c;
    public boolean d;
    public float e;
    private ObjectAnimator h;

    public kmo(kmt kmtVar) {
        super(3);
        this.c = 1;
        this.b = kmtVar;
        this.a = new aaj();
    }

    @Override // defpackage.kmj
    public final void a() {
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // defpackage.kmj
    public final void d() {
        if (this.h == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, g, 0.0f, 1.0f);
            this.h = ofFloat;
            ofFloat.setDuration(this.b.l * 333.0f);
            this.h.setInterpolator(null);
            this.h.setRepeatCount(-1);
            this.h.addListener(new kmm(this));
        }
        this.d = true;
        this.c = 1;
        for (kmh kmhVar : this.k) {
            klm klmVar = this.b;
            kmhVar.c = klmVar.c[0];
            kmhVar.d = klmVar.g / 2;
        }
        this.h.start();
    }

    @Override // defpackage.kmj
    public final void c() {
    }

    @Override // defpackage.kmj
    public final void e() {
    }

    @Override // defpackage.kmj
    public final void b(akr akrVar) {
    }
}
