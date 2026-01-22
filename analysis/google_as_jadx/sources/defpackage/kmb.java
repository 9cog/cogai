package defpackage;

import android.animation.ValueAnimator;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kmb  reason: default package */
/* loaded from: classes.dex */
final class kmb extends zj {
    @Override // defpackage.zj
    public final /* bridge */ /* synthetic */ float a(Object obj) {
        return ((kmc) obj).d() * 10000.0f;
    }

    @Override // defpackage.zj
    public final /* bridge */ /* synthetic */ void b(Object obj, float f) {
        final kmc kmcVar = (kmc) obj;
        kmcVar.f(f / 10000.0f);
        if (kmcVar.i.b(true)) {
            if (kmcVar.d == null) {
                kmcVar.f = kjt.l(kmcVar.h, R.attr.motionEasingStandardInterpolator, khf.a);
                kmcVar.g = kjt.l(kmcVar.h, R.attr.motionEasingEmphasizedAccelerateInterpolator, khf.a);
                kmcVar.d = new ValueAnimator();
                kmcVar.d.setDuration(500L);
                kmcVar.d.setFloatValues(0.0f, 1.0f);
                kmcVar.d.setInterpolator(null);
                kmcVar.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: klz
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        kmc kmcVar2 = kmc.this;
                        kmcVar2.b.e = kmcVar2.e.getInterpolation(kmcVar2.d.getAnimatedFraction());
                    }
                });
            }
            float c = kmcVar.c((int) f);
            if (c != kmcVar.c) {
                if (kmcVar.d.isRunning()) {
                    kmcVar.d.cancel();
                }
                kmcVar.c = c;
                if (c == 1.0f) {
                    kmcVar.e = kmcVar.f;
                    kmcVar.d.start();
                    return;
                }
                kmcVar.e = kmcVar.g;
                kmcVar.d.reverse();
            } else if (!kmcVar.d.isRunning()) {
                kmcVar.e(c);
            }
        }
    }
}
