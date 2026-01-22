package defpackage;

import android.os.IBinder;
/* compiled from: PG */
/* renamed from: ckx  reason: default package */
/* loaded from: classes.dex */
final class ckx implements IBinder.DeathRecipient {
    final /* synthetic */ IBinder a;
    final /* synthetic */ pac b;

    public ckx(IBinder iBinder, pac pacVar) {
        this.a = iBinder;
        this.b = pacVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ((lpe) ((lpe) ckz.a.f()).j("com/google/android/apps/miphone/aiai/captions/downloadservice/bind/CaptionsDownloadServiceBindingUtils$2", "binderDied", 82, "CaptionsDownloadServiceBindingUtils.java")).s("binderDied(): binder died, updating listener.");
        this.a.unlinkToDeath(this, 0);
        ((ihp) this.b.a).d();
    }
}
