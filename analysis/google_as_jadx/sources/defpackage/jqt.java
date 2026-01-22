package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jqt  reason: default package */
/* loaded from: classes.dex */
public final class jqt implements maa {
    final /* synthetic */ Optional a;
    final /* synthetic */ jqy b;

    public jqt(jqy jqyVar, Optional optional) {
        this.a = optional;
        this.b = jqyVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$1", "onFailure", 223, "ModelManagerImpl.java")).s("Error pack read.");
        this.b.f.ifPresent(new jqp(4));
        jqy.c(this.a);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r4 = (Void) obj;
        ((lnz) ((lnz) jqy.a.f().h(lpi.a, "ModelManagerImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$1", "onSuccess", 218, "ModelManagerImpl.java")).s("Success pack read.");
    }
}
