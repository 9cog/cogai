package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
/* compiled from: PG */
/* renamed from: kin  reason: default package */
/* loaded from: classes.dex */
final class kin implements Runnable {
    final /* synthetic */ SwipeDismissBehavior a;
    private final View b;
    private final boolean c;

    public kin(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.a = swipeDismissBehavior;
        this.b = view;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pac pacVar;
        yu yuVar = this.a.a;
        if (yuVar != null && yuVar.l()) {
            this.b.postOnAnimation(this);
        } else if (this.c && (pacVar = this.a.f) != null) {
            pacVar.d(this.b);
        }
    }
}
