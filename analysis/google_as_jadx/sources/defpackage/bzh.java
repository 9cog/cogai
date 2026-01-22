package defpackage;
/* compiled from: PG */
/* renamed from: bzh  reason: default package */
/* loaded from: classes.dex */
public final class bzh implements brk {
    private static final lph a = fmi.a;

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        bzi bziVar;
        if (((bqx) bqjVar).a == bqw.EXTERNAL_PROCESS_REQUEST && (bziVar = (bzi) bqqVar.b(bzi.a)) != null) {
            boq c = boq.c(bqqVar.a().d().b);
            ndp ndpVar = new ndp();
            mns createBuilder = jcf.a.createBuilder();
            jcn m = dor.m(c);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            jcf jcfVar = (jcf) createBuilder.b;
            m.getClass();
            jcfVar.c = m;
            jcfVar.b |= 1;
            createBuilder.X(bziVar.b);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            long j = bziVar.c;
            mnz mnzVar = createBuilder.b;
            jcf jcfVar2 = (jcf) mnzVar;
            jcfVar2.b |= 4;
            jcfVar2.f = j;
            jce jceVar = jce.AUTOFILL_REQUEST;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            jcf jcfVar3 = (jcf) createBuilder.b;
            jcfVar3.e = jceVar.a();
            jcfVar3.b |= 2;
            ndpVar.f((jcf) createBuilder.m());
            bqqVar.d(bzm.a, ndpVar.e());
            hdg c2 = bqqVar.a().e().c(bziVar.b);
            if (c2 != null) {
                String D = c2.b.D();
                if (!hgz.ay(D)) {
                    dyt dytVar2 = bzm.b;
                    ndp ndpVar2 = new ndp();
                    mns createBuilder2 = jcf.a.createBuilder();
                    jcn n = dor.n(c, D);
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    jcf jcfVar4 = (jcf) createBuilder2.b;
                    n.getClass();
                    jcfVar4.c = n;
                    jcfVar4.b |= 1;
                    createBuilder2.X(bziVar.b);
                    jce jceVar2 = jce.INPUT_FIELD_OBSERVED;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    jcf jcfVar5 = (jcf) createBuilder2.b;
                    jcfVar5.e = jceVar2.a();
                    jcfVar5.b |= 2;
                    ndpVar2.f((jcf) createBuilder2.m());
                    bqqVar.d(dytVar2, ndpVar2.e());
                }
            } else {
                ((lpe) a.l().j("com/google/android/apps/miphone/aiai/autofill/screencontext/visualcortex/AFContextRequestAnnotator", "annotate", 75, "AFContextRequestAnnotator.java")).v("AFContextRequestAnnotator - can't find the visual node for autofillId: %s", bziVar.b);
            }
            bzk bzkVar = (bzk) bqqVar.c(bqqVar.a(), bzk.a);
            if (bzkVar == null) {
                bzkVar = new bzk();
            }
            bzkVar.b.add(bziVar.b);
            bqqVar.e(bzk.a, bzkVar);
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
