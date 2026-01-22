package defpackage;
/* compiled from: PG */
/* renamed from: ejt  reason: default package */
/* loaded from: classes.dex */
public final class ejt implements ejd {
    private static final lph a = ilj.d;
    private final nco b;
    private final hdy c;

    public ejt(hdy hdyVar, nco ncoVar) {
        this.b = ncoVar;
        this.c = hdyVar;
    }

    @Override // defpackage.ejd
    public final void a(lwl lwlVar) {
        if (!((gnm) this.c.f()).G) {
            ((lpe) ((lpe) a.d()).j("com/google/android/apps/miphone/aiai/common/pir/logging/impl/ClearcutPirEventLogger", "log", 29, "ClearcutPirEventLogger.java")).s("Clearcut logging is disabled, skipping.");
            return;
        }
        dor dorVar = (dor) this.b.a();
        mns createBuilder = fmz.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fmz fmzVar = (fmz) createBuilder.b;
        lwlVar.getClass();
        fmzVar.d = lwlVar;
        fmzVar.c = 11;
        fmz fmzVar2 = (fmz) createBuilder.m();
    }
}
