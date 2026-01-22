package defpackage;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: akq  reason: default package */
/* loaded from: classes.dex */
final class akq extends Animatable2.AnimationCallback {
    final /* synthetic */ akr a;

    public akq(akr akrVar) {
        this.a = akrVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        this.a.b(drawable);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        this.a.c(drawable);
    }
}
