package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dlb  reason: default package */
/* loaded from: classes.dex */
public final class dlb implements LayoutTransition.TransitionListener {
    final /* synthetic */ LayoutTransition a;
    final /* synthetic */ dlc b;

    public dlb(dlc dlcVar, LayoutTransition layoutTransition) {
        this.a = layoutTransition;
        this.b = dlcVar;
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager$1", "endTransition", 53, "CaptionsResizeManager.java")).E("CaptionsResizeManager::endTransition(): view: %s, type: %d", ws.r(view), i);
        dlc dlcVar = this.b;
        if (view == dlcVar.b && i == 4) {
            dlcVar.c.c(false);
            this.a.removeTransitionListener(this);
        }
    }

    @Override // android.animation.LayoutTransition.TransitionListener
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        ((lpe) ((lpe) dlc.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager$1", "startTransition", 42, "CaptionsResizeManager.java")).E("CaptionsResizeManager::startTransition(): view: %s, type: %d", ws.r(view), i);
        dlc dlcVar = this.b;
        if (view == dlcVar.b && i == 4) {
            dlcVar.c.c(true);
        }
    }
}
