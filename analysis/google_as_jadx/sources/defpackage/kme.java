package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kme  reason: default package */
/* loaded from: classes.dex */
public final class kme extends AnimatorListenerAdapter {
    final /* synthetic */ kmg a;

    public kme(kmg kmgVar) {
        this.a = kmgVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        super/*android.graphics.drawable.Drawable*/.setVisible(false, false);
        kmg kmgVar = this.a;
        List<akr> list = kmgVar.j;
        if (list != null && !kmgVar.k) {
            for (akr akrVar : list) {
                akrVar.b(kmgVar);
            }
        }
    }
}
