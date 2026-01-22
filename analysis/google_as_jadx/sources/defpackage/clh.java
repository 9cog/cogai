package defpackage;

import com.google.android.apps.miphone.aiai.captions.init.impl.CaptionsAppInitializer;
/* compiled from: PG */
/* renamed from: clh  reason: default package */
/* loaded from: classes.dex */
public final class clh implements maa {
    final /* synthetic */ CaptionsAppInitializer a;

    public clh(CaptionsAppInitializer captionsAppInitializer) {
        this.a = captionsAppInitializer;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) ((lpe) CaptionsAppInitializer.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer$3", "onFailure", (char) 167, "CaptionsAppInitializer.java")).s("initialize(): error checking for languages or models availability, assuming models are not available.");
        this.a.d();
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((lpe) ((lpe) CaptionsAppInitializer.a.f()).j("com/google/android/apps/miphone/aiai/captions/init/impl/CaptionsAppInitializer$3", "onSuccess", 158, "CaptionsAppInitializer.java")).s("initialize(): mandatory languages models are missing.");
            this.a.d();
        }
        this.a.c(false);
    }
}
