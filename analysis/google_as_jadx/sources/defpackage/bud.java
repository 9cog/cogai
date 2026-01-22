package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bud  reason: default package */
/* loaded from: classes.dex */
public final class bud implements brk {
    private static final lph a = fmi.a;
    private final lhz b;

    public bud(Set set) {
        this.b = lhz.G(set);
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        eqm eqmVar = (eqm) bqqVar.b(equ.a);
        if (eqmVar == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/autofill/annotators/AutofillEntityConsumer", "annotate", 59, "AutofillEntityConsumer.java")).s("No annotation found.");
            return;
        }
        boq c = boq.c(bqqVar.a().d().b);
        int i = lgq.d;
        lgl lglVar = new lgl();
        for (eql eqlVar : eqmVar.a) {
            if (!eqlVar.a.c.isEmpty()) {
                bpg bpgVar = (bpg) eqlVar.a.c.get(0);
                if ("entity".equals(bpgVar.a)) {
                    str = (String) hgz.u(bpgVar.d, "entity");
                } else {
                    str = bpgVar.a;
                }
                if (this.b.contains(str)) {
                    boq e = boq.e(c, (String) eqlVar.c.c);
                    mns createBuilder = jbw.a.createBuilder();
                    jcn m = dor.m(e);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    jbw jbwVar = (jbw) mnzVar;
                    m.getClass();
                    jbwVar.c = m;
                    jbwVar.b |= 1;
                    long j = eqlVar.c.a;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    jbw jbwVar2 = (jbw) createBuilder.b;
                    jbwVar2.b |= 2;
                    jbwVar2.d = j;
                    String str2 = eqlVar.b;
                    bpv bpvVar = eqlVar.a;
                    String substring = str2.substring(bpvVar.a, bpvVar.b);
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar2 = createBuilder.b;
                    jbw jbwVar3 = (jbw) mnzVar2;
                    substring.getClass();
                    jbwVar3.b |= 4;
                    jbwVar3.e = substring;
                    if (!mnzVar2.isMutable()) {
                        createBuilder.o();
                    }
                    jbw jbwVar4 = (jbw) createBuilder.b;
                    str.getClass();
                    jbwVar4.b |= 8;
                    jbwVar4.f = str;
                    if (bpgVar.e.isPresent()) {
                        String str3 = (String) bpgVar.e.get();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        jbw jbwVar5 = (jbw) createBuilder.b;
                        str3.getClass();
                        jbwVar5.b |= 16;
                        jbwVar5.g = str3;
                    }
                    lglVar.h((jbw) createBuilder.m());
                }
            }
        }
        bqqVar.d(ebh.a, new ebh(lglVar.f()));
    }

    @Override // defpackage.bre
    public final void b() {
    }
}
