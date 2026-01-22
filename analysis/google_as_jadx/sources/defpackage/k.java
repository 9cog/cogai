package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: k  reason: default package */
/* loaded from: classes.dex */
public final class k implements Animation.AnimationListener {
    public static final /* synthetic */ int e = 0;
    final /* synthetic */ ce a;
    final /* synthetic */ ViewGroup b;
    final /* synthetic */ View c;
    final /* synthetic */ l d;

    public k(ce ceVar, ViewGroup viewGroup, View view, l lVar) {
        this.a = ceVar;
        this.b = viewGroup;
        this.c = view;
        this.d = lVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ogo.e(animation, "animation");
        final ViewGroup viewGroup = this.b;
        final View view = this.c;
        final l lVar = this.d;
        viewGroup.post(new Runnable() { // from class: j
            @Override // java.lang.Runnable
            public final void run() {
                int i = k.e;
                viewGroup.endViewTransition(view);
                l lVar2 = lVar;
                lVar2.a.a.f(lVar2);
            }
        });
        if (bd.V(2)) {
            Objects.toString(this.a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        ogo.e(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ogo.e(animation, "animation");
        if (bd.V(2)) {
            Objects.toString(this.a);
        }
    }
}
