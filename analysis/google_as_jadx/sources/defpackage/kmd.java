package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kmd  reason: default package */
/* loaded from: classes.dex */
public final class kmd extends AnimatorListenerAdapter {
    final /* synthetic */ kmg a;

    public kmd(kmg kmgVar) {
        this.a = kmgVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        kmg kmgVar = this.a;
        List<akr> list = kmgVar.j;
        if (list != null && !kmgVar.k) {
            for (akr akrVar : list) {
                akrVar.c(kmgVar);
            }
        }
    }
}
