package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: oee  reason: default package */
/* loaded from: classes.dex */
final class oee implements Serializable {
    private static final long serialVersionUID = 0;
    private final oeo[] a;

    public oee(oeo[] oeoVarArr) {
        this.a = oeoVarArr;
    }

    private final Object readResolve() {
        oeo oeoVar = oep.a;
        int i = 0;
        while (true) {
            oeo[] oeoVarArr = this.a;
            if (i < oeoVarArr.length) {
                oeoVar = oeoVar.plus(oeoVarArr[i]);
                i++;
            } else {
                return oeoVar;
            }
        }
    }
}
