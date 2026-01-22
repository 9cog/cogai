package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: n  reason: default package */
/* loaded from: classes.dex */
public final class n extends AnimatorListenerAdapter {
    final /* synthetic */ ViewGroup a;
    final /* synthetic */ View b;
    final /* synthetic */ boolean c;
    final /* synthetic */ ce d;
    final /* synthetic */ o e;

    public n(ViewGroup viewGroup, View view, boolean z, ce ceVar, o oVar) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = ceVar;
        this.e = oVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ogo.e(animator, "anim");
        this.a.endViewTransition(this.b);
        if (this.c) {
            ce ceVar = this.d;
            View view = this.b;
            cd cdVar = ceVar.a;
            ogo.d(view, "viewToAnimate");
            cdVar.a(view, this.a);
        }
        o oVar = this.e;
        oVar.a.a.f(oVar);
        if (bd.V(2)) {
            Objects.toString(this.d);
        }
    }
}
