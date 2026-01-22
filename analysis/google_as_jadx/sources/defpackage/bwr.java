package defpackage;
/* compiled from: PG */
/* renamed from: bwr  reason: default package */
/* loaded from: classes.dex */
public final class bwr implements ecx {
    @Override // defpackage.ecx
    public final edf a(int i) {
        gav gavVar;
        edf edfVar = null;
        if (i != 0) {
            if (i != 20000) {
                if (i != 20003) {
                    if (i != 30000) {
                        gavVar = null;
                    } else {
                        gav gavVar2 = bvn.a;
                        gavVar = bvn.b;
                    }
                } else {
                    gav gavVar3 = bvn.a;
                    gavVar = bvn.d;
                }
            } else {
                gav gavVar4 = bvn.a;
                gavVar = bvn.a;
            }
        } else {
            gavVar = bvn.c;
        }
        if (gavVar != null) {
            edfVar = new edf(gavVar, i);
        }
        if (edfVar == null) {
            ((lpe) bws.a.h()).t("AutofillR: Invalid builtin model %d", i);
            return b();
        }
        return edfVar;
    }

    @Override // defpackage.ecx
    public final edf b() {
        gav gavVar = bvn.a;
        return new edf(bvn.a, 20000);
    }
}
