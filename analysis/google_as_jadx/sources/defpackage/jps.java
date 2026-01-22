package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: jps  reason: default package */
/* loaded from: classes.dex */
final class jps implements maa {
    final /* synthetic */ String a;
    final /* synthetic */ Optional b;
    final /* synthetic */ Locale c;
    final /* synthetic */ jkw d;
    final /* synthetic */ jpt e;

    public jps(jpt jptVar, String str, Optional optional, Locale locale, jkw jkwVar) {
        this.a = str;
        this.b = optional;
        this.c = locale;
        this.d = jkwVar;
        this.e = jptVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lnz) ((lnz) ((lnz) jpt.a.g().h(lpi.a, "DialogStaterGrpcImpl")).i(th)).j("com/google/android/libraries/speech/modelmanager/languagepack/DialogStarterGrpcImpl$1", "onFailure", 119, "DialogStarterGrpcImpl.java")).s("Failed to get user confirmation on download.");
        this.e.d.ifPresent(new jpq(2));
        jpt.a(this.b, 2);
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        this.e.d.ifPresent(new jpq(3));
        ((lnz) ((lnz) jpt.a.b().h(lpi.a, "DialogStaterGrpcImpl")).j("com/google/android/libraries/speech/modelmanager/languagepack/DialogStarterGrpcImpl$1", "onSuccess", 85, "DialogStarterGrpcImpl.java")).s("#onSuccess");
        int i = ((jrt) obj).c;
        int C = a.C(i);
        if (C != 0 && C == 3) {
            jpt jptVar = this.e;
            jptVar.d.ifPresent(new jpq(4));
            jpt.a(this.b, 6);
            return;
        }
        int C2 = a.C(i);
        if (C2 != 0 && C2 != 1) {
            jpt jptVar2 = this.e;
            jptVar2.e.a(this.a, this.c, this.d, this.b, false);
            return;
        }
        jpt jptVar3 = this.e;
        jptVar3.d.ifPresent(new jpq(5));
        jpt.a(this.b, 2);
    }
}
