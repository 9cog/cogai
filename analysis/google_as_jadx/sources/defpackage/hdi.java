package defpackage;

import j$.util.Optional;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: hdi  reason: default package */
/* loaded from: classes.dex */
public final class hdi {
    public final Optional a;
    public final Executor b;
    public final nzn c;
    private final fqf d;

    static {
        Optional.empty();
    }

    public hdi(Optional optional, nzn nznVar, fqf fqfVar, Executor executor) {
        this.a = optional;
        this.c = nznVar;
        this.d = fqfVar;
        this.b = executor;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [eda, java.lang.Object] */
    public final hdo a(String str) {
        this.a.isPresent();
        hmg f = this.a.get().f();
        fqf fqfVar = this.d;
        return new hdo(f, (fqfVar == null || !fqfVar.c(str)) ? "UNKNOWN_PACKAGE_NAME" : "UNKNOWN_PACKAGE_NAME", this.c, this.b);
    }
}
