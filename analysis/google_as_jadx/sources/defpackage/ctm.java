package defpackage;

import j$.time.Duration;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: ctm  reason: default package */
/* loaded from: classes.dex */
final class ctm extends ivh {
    private final String a;
    private final Duration b;
    private Instant c = Instant.EPOCH;
    private final pac d;

    public ctm(String str, Duration duration, pac pacVar) {
        this.a = str;
        this.b = duration;
        this.d = pacVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cln, java.lang.Object] */
    @Override // defpackage.ivh, defpackage.irj
    public final void a(ily ilyVar, String str, inc incVar, long j, long j2) {
        if (((ikq) ilyVar).a.equals(this.a) && !Instant.now().isBefore(this.c)) {
            this.c = Instant.now().plus(this.b);
            this.d.a.a(j, j2);
        }
    }
}
