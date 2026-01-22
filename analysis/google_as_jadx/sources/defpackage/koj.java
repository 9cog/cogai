package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: koj  reason: default package */
/* loaded from: classes.dex */
public final class koj implements Runnable {
    final /* synthetic */ kon a;
    private final /* synthetic */ int b;

    public koj(kon konVar, int i) {
        this.b = i;
        this.a = konVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                kom komVar = this.a.j;
                if (komVar == null) {
                    return;
                }
                if (komVar.getParent() != null) {
                    this.a.j.setVisibility(0);
                }
                kon konVar = this.a;
                if (konVar.j.c == 1) {
                    ValueAnimator c = konVar.c(0.0f, 1.0f);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                    ofFloat.setInterpolator(konVar.g);
                    ofFloat.addUpdateListener(new kod(konVar, 0));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(c, ofFloat);
                    animatorSet.setDuration(konVar.c);
                    animatorSet.addListener(new kok(konVar));
                    animatorSet.start();
                    return;
                }
                int b = konVar.b();
                konVar.j.setTranslationY(b);
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setIntValues(b, 0);
                valueAnimator.setInterpolator(konVar.f);
                valueAnimator.setDuration(konVar.e);
                valueAnimator.addListener(new koe(konVar));
                valueAnimator.addUpdateListener(new kod(konVar, 2));
                valueAnimator.start();
                return;
            }
            kon konVar2 = this.a;
            if (konVar2.j != null && (context = konVar2.i) != null) {
                int height = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getBounds().height();
                kon konVar3 = this.a;
                int[] iArr = new int[2];
                konVar3.j.getLocationInWindow(iArr);
                kon konVar4 = this.a;
                int height2 = (height - (iArr[1] + konVar3.j.getHeight())) + ((int) this.a.j.getTranslationY());
                int i2 = konVar4.o;
                if (height2 >= i2) {
                    konVar4.p = i2;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = konVar4.j.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(kon.b, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                kon konVar5 = this.a;
                konVar5.p = konVar5.o;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += this.a.o - height2;
                this.a.j.requestLayout();
                return;
            }
            return;
        }
        this.a.j();
    }
}
