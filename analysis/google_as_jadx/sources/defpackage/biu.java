package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: biu  reason: default package */
/* loaded from: classes.dex */
public final class biu extends Animatable2.AnimationCallback {
    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ((Animatable) drawable).start();
    }
}
