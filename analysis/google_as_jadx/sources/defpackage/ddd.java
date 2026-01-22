package defpackage;

import android.provider.Settings;
/* compiled from: PG */
/* renamed from: ddd  reason: default package */
/* loaded from: classes.dex */
final class ddd implements maa {
    final /* synthetic */ cfd a;
    final /* synthetic */ ddf b;

    public ddd(ddf ddfVar, cfd cfdVar) {
        this.a = cfdVar;
        this.b = ddfVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) ddf.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$3", "onFailure", (char) 394, "CaptionsTriggerImpl.java")).s("maybeStartCaptionsService(): components could not be updated.");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        if (Settings.canDrawOverlays(this.b.c)) {
            if (this.b.h(this.a)) {
                boolean z = true;
                if (!this.b.i(this.a.b, true) || !this.b.f()) {
                    z = false;
                }
                ddf ddfVar = this.b;
                ddfVar.d(z, ddfVar.m, this.a);
            }
            dwy.e(new dda(this.b, 0));
            return;
        }
        ((lpe) ((lpe) ddf.a.f()).j("com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl$3", "onSuccess", 382, "CaptionsTriggerImpl.java")).s("maybeStartCaptionsService(): Missing draw overlays permission - updating components and stopping captions");
        this.b.k.A();
        this.b.j.h("Draw overlays permission was revoked.");
        this.b.i.h();
    }
}
