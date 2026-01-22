package defpackage;

import j$.time.Duration;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: fqq  reason: default package */
/* loaded from: classes.dex */
public final class fqq implements fqo {
    private static final lgy a = lgy.m("\n", fmx.NEWLINE, "", fmx.EMPTY, " ", fmx.SPACE, "-", fmx.HYPHEN);
    private final Executor b;
    private final egq c;

    public fqq(Executor executor, egq egqVar) {
        this.b = executor;
        this.c = egqVar;
    }

    @Override // defpackage.fqo
    public final void a(int i, Duration duration, String str) {
        fmx fmxVar = (fmx) a.getOrDefault(str, fmx.UNKNOWN);
        final mns createBuilder = fmy.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fmy fmyVar = (fmy) createBuilder.b;
        fmyVar.c = i - 1;
        fmyVar.b |= 1;
        int b = this.c.b(duration.toMillis());
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fmy fmyVar2 = (fmy) mnzVar;
        int i2 = b - 1;
        if (b != 0) {
            fmyVar2.d = i2;
            fmyVar2.b |= 2;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            fmy fmyVar3 = (fmy) createBuilder.b;
            fmyVar3.e = fmxVar.f;
            fmyVar3.b |= 4;
            this.b.execute(new Runnable() { // from class: fqp
                @Override // java.lang.Runnable
                public final void run() {
                    mns createBuilder2 = fmz.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mns mnsVar = mns.this;
                    fmz fmzVar = (fmz) createBuilder2.b;
                    fmy fmyVar4 = (fmy) mnsVar.m();
                    fmyVar4.getClass();
                    fmzVar.d = fmyVar4;
                    fmzVar.c = 16;
                    fmz fmzVar2 = (fmz) createBuilder2.m();
                }
            });
            return;
        }
        throw null;
    }
}
