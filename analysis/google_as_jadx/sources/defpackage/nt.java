package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
/* compiled from: PG */
/* renamed from: nt  reason: default package */
/* loaded from: classes.dex */
public final class nt implements OnBackAnimationCallback {
    final /* synthetic */ oft a;
    final /* synthetic */ oft b;
    final /* synthetic */ ofi c;
    final /* synthetic */ ofi d;

    public nt(oft oftVar, oft oftVar2, ofi ofiVar, ofi ofiVar2) {
        this.a = oftVar;
        this.b = oftVar2;
        this.c = ofiVar;
        this.d = ofiVar2;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        ogo.e(backEvent, "backEvent");
        this.b.a(new mx(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        ogo.e(backEvent, "backEvent");
        this.a.a(new mx(backEvent));
    }
}
