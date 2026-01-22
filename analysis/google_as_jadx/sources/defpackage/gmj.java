package defpackage;
/* compiled from: PG */
/* renamed from: gmj  reason: default package */
/* loaded from: classes.dex */
public final class gmj implements hpq {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fmb.a;
    private final gmm c;

    public gmj(egr egrVar, mar marVar) {
        this.c = new gmm(egrVar, marVar);
    }

    @Override // defpackage.hpq
    public final void a(nav navVar, long j) {
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger", "onCacheCleared", 53, "DiarizationCacheWestworldMetricsLogger.java")).F("#onCacheCleared: %s, %d", navVar, j);
        mns createBuilder = bgl.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgl bglVar = (bgl) mnzVar;
        bglVar.b |= 4;
        bglVar.e = j;
        if (navVar == nav.STOP_TYPE_TIMEOUT) {
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            bgl bglVar2 = (bgl) createBuilder.b;
            bglVar2.c = 4;
            bglVar2.b |= 1;
        } else {
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            bgl bglVar3 = (bgl) mnzVar2;
            bglVar3.c = 3;
            bglVar3.b |= 1;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            bgl bglVar4 = (bgl) createBuilder.b;
            bglVar4.d = navVar.f;
            bglVar4.b |= 2;
        }
        this.c.a(new gmi(createBuilder, 0));
    }

    @Override // defpackage.hpq
    public final void b() {
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger", "onCacheCreated", 32, "DiarizationCacheWestworldMetricsLogger.java")).s("#onCacheCreated");
        mns createBuilder = bgl.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgl bglVar = (bgl) createBuilder.b;
        bglVar.c = 1;
        bglVar.b |= 1;
        this.c.a(new gmi((bgl) createBuilder.m(), 1));
    }

    @Override // defpackage.hpq
    public final void c(long j) {
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/speech/logging/metrics/impl/DiarizationCacheWestworldMetricsLogger", "onCacheReused", 41, "DiarizationCacheWestworldMetricsLogger.java")).u("#onCacheReused: %d", j);
        mns createBuilder = bgl.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgl bglVar = (bgl) mnzVar;
        bglVar.c = 2;
        bglVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        bgl bglVar2 = (bgl) createBuilder.b;
        bglVar2.b |= 4;
        bglVar2.e = j;
        this.c.a(new gmi((bgl) createBuilder.m(), 2));
    }
}
