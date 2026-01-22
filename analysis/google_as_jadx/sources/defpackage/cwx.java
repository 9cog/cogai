package defpackage;

import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cwx  reason: default package */
/* loaded from: classes.dex */
final class cwx implements maa {
    final /* synthetic */ cuf a;
    final /* synthetic */ cxb b;

    public cwx(cxb cxbVar, cuf cufVar) {
        this.a = cufVar;
        this.b = cxbVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.b.g.b(new cug("Failed to check if asr is running built in punctuations", th));
    }

    /* JADX WARN: Type inference failed for: r8v13, types: [cqn, java.lang.Object] */
    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            cuf cufVar = this.a;
            cwe cweVar = (cwe) cufVar;
            if (cweVar.b.X()) {
                if (Locale.US.equals(cweVar.i.get()) && !cweVar.s.isPresent()) {
                    try {
                        ((cwe) cufVar).s = Optional.of(((cwe) cufVar).e.a());
                        mgb.Q(((cwe) cufVar).s.get().a(), new cwd(), lzj.a);
                    } catch (cql e) {
                        ((lpe) ((lpe) ((lpe) cwe.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "activateExternalPunctuations", (char) 567, "CaptionsEventFuserImpl.java")).s("activateExternalPunctuations(): Failed to start punctuation session");
                    }
                }
            }
            ((lpe) ((lpe) cwe.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/impl/CaptionsEventFuserImpl", "activateExternalPunctuations", 543, "CaptionsEventFuserImpl.java")).s("activateExternalPunctuations(): conditions to start external punctuations are not met");
        }
        this.b.l.b();
    }
}
