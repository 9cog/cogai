package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
/* compiled from: PG */
/* renamed from: fqe  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fqe implements fqb {
    public final /* synthetic */ fqf a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, nco] */
    /* JADX WARN: Type inference failed for: r2v2, types: [fqo, java.lang.Object] */
    @Override // defpackage.fqb
    public final String a(List list, mlo mloVar, mlo mloVar2) {
        int i;
        fqf fqfVar = this.a;
        fqb fqbVar = (fqb) fqfVar.a.a();
        Instant now = Instant.now();
        String a = fqbVar.a(list, mloVar, mloVar2);
        Duration between = Duration.between(now, Instant.now());
        String simpleName = fqbVar.getClass().getSimpleName();
        if (simpleName.contains("ModeledLineJoiner")) {
            i = 3;
        } else if (simpleName.contains("SimpleLineJoiner")) {
            i = 2;
        } else {
            i = 1;
        }
        fqfVar.b.a(i, between, a);
        return a;
    }
}
