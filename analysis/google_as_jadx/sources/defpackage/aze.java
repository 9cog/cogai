package defpackage;

import com.airbnb.lottie.LottieAnimationView;
/* compiled from: PG */
/* renamed from: aze  reason: default package */
/* loaded from: classes.dex */
public final class aze implements azx {
    final /* synthetic */ LottieAnimationView a;

    public aze(LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    @Override // defpackage.azx
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Throwable th = (Throwable) obj;
        LottieAnimationView lottieAnimationView = this.a;
        int i = lottieAnimationView.c;
        if (i != 0) {
            lottieAnimationView.setImageResource(i);
        }
        azx azxVar = this.a.b;
        if (azxVar == null) {
            azxVar = LottieAnimationView.a;
        }
        azxVar.a(th);
    }
}
