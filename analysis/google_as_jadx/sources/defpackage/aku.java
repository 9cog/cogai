package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: aku  reason: default package */
/* loaded from: classes.dex */
final class aku extends AnimatorListenerAdapter {
    final /* synthetic */ akx a;

    public aku(akx akxVar) {
        this.a = akxVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ArrayList arrayList = new ArrayList(this.a.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((akr) arrayList.get(i)).b(this.a);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ArrayList arrayList = new ArrayList(this.a.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((akr) arrayList.get(i)).c(this.a);
        }
    }
}
