package defpackage;

import android.animation.LayoutTransition;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: dlc  reason: default package */
/* loaded from: classes.dex */
public final class dlc {
    public static final lph a = flc.a;
    public final ViewGroup b;
    public final dkd c;

    public dlc(ViewGroup viewGroup, dkd dkdVar) {
        this.b = viewGroup;
        this.c = dkdVar;
    }

    public final void a(int i) {
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CaptionsResizeManager", "animateTo", 69, "CaptionsResizeManager.java")).x("CaptionsResizeManager::animateTo(%d), currentHeight:%d", i, this.b.getHeight());
        if (this.b.isAttachedToWindow() && this.b.getHeight() == i) {
            return;
        }
        if (this.b.isAttachedToWindow() && this.b.getHeight() > 0) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.enableTransitionType(4);
            layoutTransition.setDuration(4, 0L);
            layoutTransition.addTransitionListener(new dlb(this, layoutTransition));
            this.b.setLayoutTransition(layoutTransition);
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.height = i;
        this.b.setLayoutParams(layoutParams);
    }
}
