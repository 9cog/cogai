package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bzj  reason: default package */
/* loaded from: classes.dex */
public final class bzj implements brk {
    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        boq c = boq.c(bqqVar.a().d().b);
        bqx bqxVar = (bqx) bqjVar;
        if (bqxVar.a == bqw.ACTIVITY_PAUSED) {
            dyt dytVar2 = bzm.c;
            ndp ndpVar = new ndp();
            mns createBuilder = jcf.a.createBuilder();
            jcn m = dor.m(c);
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            jcf jcfVar = (jcf) mnzVar;
            m.getClass();
            jcfVar.c = m;
            jcfVar.b |= 1;
            jce jceVar = jce.ACTIVITY_REMOVED;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            jcf jcfVar2 = (jcf) createBuilder.b;
            jcfVar2.e = jceVar.a();
            jcfVar2.b |= 2;
            ndpVar.f((jcf) createBuilder.m());
            bqqVar.d(dytVar2, ndpVar.e());
            return;
        }
        bzk bzkVar = (bzk) bqqVar.c(bqqVar.a(), bzk.a);
        if (bzkVar != null && !bzkVar.b.isEmpty()) {
            bqw bqwVar = bqxVar.a;
            if (bqwVar != bqw.SESSION_PAUSED && bqwVar != bqw.SESSION_DESTROYED) {
                if ((bqwVar == bqw.VIEW_ADDED || bqwVar == bqw.VIEW_TEXT_CHANGED || bqwVar == bqw.VIEW_REMOVED) && (str = bqxVar.e) != null && bzkVar.b.contains(str)) {
                    bqw bqwVar2 = bqxVar.a;
                    String str2 = null;
                    if (bqwVar2 == bqw.VIEW_ADDED) {
                        brb brbVar = bqxVar.h;
                        if (brbVar != null) {
                            str2 = brbVar.D();
                        }
                        if (!hgz.ay(str2)) {
                            dyt dytVar3 = bzm.b;
                            ndp ndpVar2 = new ndp();
                            mns createBuilder2 = jcf.a.createBuilder();
                            jcn n = dor.n(c, str2);
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            jcf jcfVar3 = (jcf) createBuilder2.b;
                            n.getClass();
                            jcfVar3.c = n;
                            jcfVar3.b |= 1;
                            createBuilder2.X(str);
                            jce jceVar2 = jce.INPUT_FIELD_OBSERVED;
                            if (!createBuilder2.b.isMutable()) {
                                createBuilder2.o();
                            }
                            jcf jcfVar4 = (jcf) createBuilder2.b;
                            jcfVar4.e = jceVar2.a();
                            jcfVar4.b |= 2;
                            ndpVar2.f((jcf) createBuilder2.m());
                            bqqVar.d(dytVar3, ndpVar2.e());
                            return;
                        }
                        return;
                    } else if (bqwVar2 == bqw.VIEW_TEXT_CHANGED) {
                        bqz bqzVar = bqxVar.i;
                        if (bqzVar != null) {
                            str2 = bqzVar.a;
                        }
                        if (str2 != null) {
                            dyt dytVar4 = bzm.c;
                            ndp ndpVar3 = new ndp();
                            mns createBuilder3 = jcf.a.createBuilder();
                            jcn m2 = dor.m(c);
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            jcf jcfVar5 = (jcf) createBuilder3.b;
                            m2.getClass();
                            jcfVar5.c = m2;
                            jcfVar5.b |= 1;
                            createBuilder3.X(str);
                            if (!createBuilder3.b.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar2 = createBuilder3.b;
                            jcf jcfVar6 = (jcf) mnzVar2;
                            jcfVar6.b |= 8;
                            jcfVar6.g = str2;
                            long j = bqxVar.b;
                            if (!mnzVar2.isMutable()) {
                                createBuilder3.o();
                            }
                            mnz mnzVar3 = createBuilder3.b;
                            jcf jcfVar7 = (jcf) mnzVar3;
                            jcfVar7.b |= 4;
                            jcfVar7.f = j;
                            jce jceVar3 = jce.INPUT_FIELD_TEXT_CHANGED;
                            if (!mnzVar3.isMutable()) {
                                createBuilder3.o();
                            }
                            jcf jcfVar8 = (jcf) createBuilder3.b;
                            jcfVar8.e = jceVar3.a();
                            jcfVar8.b |= 2;
                            ndpVar3.f((jcf) createBuilder3.m());
                            bqqVar.d(dytVar4, ndpVar3.e());
                            return;
                        }
                        return;
                    } else if (bqwVar2 == bqw.VIEW_REMOVED) {
                        dyt dytVar5 = bzm.c;
                        ndp ndpVar4 = new ndp();
                        mns createBuilder4 = jcf.a.createBuilder();
                        jcn m3 = dor.m(c);
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        jcf jcfVar9 = (jcf) createBuilder4.b;
                        m3.getClass();
                        jcfVar9.c = m3;
                        jcfVar9.b |= 1;
                        createBuilder4.X(str);
                        jce jceVar4 = jce.INPUT_FIELD_REMOVED;
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        jcf jcfVar10 = (jcf) createBuilder4.b;
                        jcfVar10.e = jceVar4.a();
                        jcfVar10.b |= 2;
                        ndpVar4.f((jcf) createBuilder4.m());
                        bqqVar.d(dytVar5, ndpVar4.e());
                        bzkVar.b.remove(str);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            Set set = bzkVar.b;
            lgq j2 = lgq.j(set);
            set.clear();
            dyt dytVar6 = bzm.c;
            ndp ndpVar5 = new ndp();
            mns createBuilder5 = jcf.a.createBuilder();
            jcn m4 = dor.m(c);
            if (!createBuilder5.b.isMutable()) {
                createBuilder5.o();
            }
            mnz mnzVar4 = createBuilder5.b;
            jcf jcfVar11 = (jcf) mnzVar4;
            m4.getClass();
            jcfVar11.c = m4;
            jcfVar11.b |= 1;
            if (!mnzVar4.isMutable()) {
                createBuilder5.o();
            }
            jcf jcfVar12 = (jcf) createBuilder5.b;
            jcfVar12.a();
            mmh.addAll(j2, jcfVar12.d);
            jce jceVar5 = jce.INPUT_FIELD_REMOVED;
            if (!createBuilder5.b.isMutable()) {
                createBuilder5.o();
            }
            jcf jcfVar13 = (jcf) createBuilder5.b;
            jcfVar13.e = jceVar5.a();
            jcfVar13.b |= 2;
            ndpVar5.f((jcf) createBuilder5.m());
            bqqVar.d(dytVar6, ndpVar5.e());
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
