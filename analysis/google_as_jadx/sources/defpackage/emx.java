package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.support.v7.widget.RecyclerView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: emx  reason: default package */
/* loaded from: classes.dex */
final class emx extends ofb implements ofx {
    int a;
    final /* synthetic */ RecyclerView b;
    final /* synthetic */ int c;
    final /* synthetic */ ofi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public emx(RecyclerView recyclerView, int i, ofi ofiVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = recyclerView;
        this.c = i;
        this.d = ofiVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((emx) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        ValueAnimator valueAnimator;
        Object obj2 = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            long j = emy.a;
            this.a = 1;
            Object e = okl.e(okl.d(j), this);
            if (e != oeq.a) {
                e = ocn.a;
            }
            if (e == obj2) {
                return obj2;
            }
        }
        kw kwVar = this.b.n;
        if (kwVar != null) {
            long j2 = emy.a;
            RecyclerView recyclerView = this.b;
            int i2 = this.c;
            ofi ofiVar = this.d;
            final lk e2 = recyclerView.e(i2);
            if (e2 == null) {
                valueAnimator = new ValueAnimator();
            } else {
                Animator loadAnimator = AnimatorInflater.loadAnimator(e2.a.getContext(), R.animator.highlight_animation);
                ogo.c(loadAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                ValueAnimator valueAnimator2 = (ValueAnimator) loadAnimator;
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: emt
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        long j3 = emy.a;
                        ogo.e(valueAnimator3, "animation");
                        Object animatedValue = valueAnimator3.getAnimatedValue();
                        ogo.c(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        lk.this.a.setBackgroundColor((((Integer) animatedValue).intValue() & 16777215) | (ogl.p(66, 255) << 24));
                    }
                });
                valueAnimator2.addListener(new emu(ofiVar));
                valueAnimator = valueAnimator2;
            }
            kwVar.aV(new emv(i2, valueAnimator, recyclerView.getContext()));
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new emx(this.b, this.c, this.d, oeiVar);
    }
}
