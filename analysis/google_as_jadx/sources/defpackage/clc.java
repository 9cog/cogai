package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: clc  reason: default package */
/* loaded from: classes.dex */
public final class clc implements maa {
    final /* synthetic */ cld a;

    public clc(cld cldVar) {
        this.a = cldVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) cld.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator$2", "onFailure", (char) 211, "CaptionsActivationOrchestrator.java")).s("updateComponents(): Error updating components");
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r5 = (Void) obj;
        ((lpe) ((lpe) cld.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsActivationOrchestrator$2", "onSuccess", 205, "CaptionsActivationOrchestrator.java")).s("updateComponents(): Updated components state");
        this.a.f(false);
    }
}
