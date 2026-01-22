package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dmp  reason: default package */
/* loaded from: classes.dex */
final class dmp implements LayoutTransition.TransitionListener {
    final /* synthetic */ LayoutTransition a;
    final /* synthetic */ dmq b;

    public dmp(dmq dmqVar, LayoutTransition layoutTransition) {
        this.a = layoutTransition;
        this.b = dmqVar;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dmq.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/LanguageBarAnimator$1", "endTransition", 251, "LanguageBarAnimator.java")).E("LanguageBarAnimator::endTransition(): view:%s, type: %d", ws.r(view), i);
        if (view.getId() == R.id.captions_box) {
            this.b.c.setLayoutTransition(null);
            this.a.removeTransitionListener(this);
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dmq.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/multilang/LanguageBarAnimator$1", "startTransition", 243, "LanguageBarAnimator.java")).E("LanguageBarAnimator::startTransition(): view:%s, type: %d", ws.r(view), i);
    }
}
