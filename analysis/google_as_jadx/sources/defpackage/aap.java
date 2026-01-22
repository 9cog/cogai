package defpackage;

import java.util.HashMap;
/* compiled from: PG */
/* renamed from: aap  reason: default package */
/* loaded from: classes.dex */
public final class aap implements aba {
    private final aas[] a;

    public aap(aas[] aasVarArr) {
        this.a = aasVarArr;
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        aas[] aasVarArr;
        new HashMap();
        int i = 0;
        while (true) {
            aasVarArr = this.a;
            if (i >= aasVarArr.length) {
                break;
            }
            aasVarArr[i].a();
            i++;
        }
        for (aas aasVar : aasVarArr) {
            aasVar.a();
        }
    }
}
