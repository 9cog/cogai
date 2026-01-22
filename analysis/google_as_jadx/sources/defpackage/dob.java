package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: dob  reason: default package */
/* loaded from: classes.dex */
final class dob implements LayoutTransition.TransitionListener {
    final /* synthetic */ ViewGroup a;
    final /* synthetic */ LayoutTransition b;
    final /* synthetic */ dod c;

    public dob(dod dodVar, ViewGroup viewGroup, LayoutTransition layoutTransition) {
        this.a = viewGroup;
        this.b = layoutTransition;
        this.c = dodVar;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl$3", "endTransition", 401, "TypingSectionAttacherImpl.java")).E("TypingSectionAttacherImpl::endTransition(): view: %s, type: %d", view.getResources().getResourceName(view.getId()), i);
        ViewGroup viewGroup2 = this.a;
        if (view == viewGroup2 && i == 4) {
            viewGroup2.setLayoutTransition(null);
            this.b.removeTransitionListener(this);
            ((djf) this.c.g).G();
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl$3", "startTransition", 393, "TypingSectionAttacherImpl.java")).E("TypingSectionAttacherImpl::startTransition(): view: %s, type: %d", view.getResources().getResourceName(view.getId()), i);
    }
}
