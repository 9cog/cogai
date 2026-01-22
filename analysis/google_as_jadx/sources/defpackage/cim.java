package defpackage;
/* compiled from: PG */
/* renamed from: cim  reason: default package */
/* loaded from: classes.dex */
final class cim implements maa {
    private final /* synthetic */ int a;

    public cim(int i) {
        this.a = i;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.a != 0) {
            ((lpe) ((lpe) ((lpe) cin.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$4", "onFailure", (char) 209, "ComponentsManagerImpl.java")).s("updateAndLogResult(): Unexpected error updating components");
        } else {
            ((lpe) ((lpe) ((lpe) cin.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$6", "onFailure", (char) 313, "ComponentsManagerImpl.java")).s("updateComponentsForCallsAndLogResult(): Unexpected error updating components for calls");
        }
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        if (this.a != 0) {
            Void r4 = (Void) obj;
            ((lpe) ((lpe) cin.a.f()).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$4", "onSuccess", 204, "ComponentsManagerImpl.java")).s("updateAndLogResult(): updated components");
            return;
        }
        Void r42 = (Void) obj;
        ((lpe) ((lpe) cin.a.f()).j("com/google/android/apps/miphone/aiai/captions/components/impl/ComponentsManagerImpl$6", "onSuccess", 307, "ComponentsManagerImpl.java")).s("updateComponentsForCallsAndLogResult(): updated components for calls");
    }
}
