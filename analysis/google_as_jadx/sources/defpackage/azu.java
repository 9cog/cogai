package defpackage;

import android.animation.ValueAnimator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: azu  reason: default package */
/* loaded from: classes.dex */
public final class azu implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ azw a;

    public azu(azw azwVar) {
        this.a = azwVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        azw azwVar = this.a;
        bdm bdmVar = azwVar.k;
        if (bdmVar != null) {
            bdmVar.m(azwVar.b.c());
        }
    }
}
