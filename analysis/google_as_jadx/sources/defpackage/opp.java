package defpackage;

import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: opp */
/* loaded from: classes.dex */
public abstract class opp implements opy {
    public final oeo a;
    public final int b;
    public final int c;

    public opp(oeo oeoVar, int i, int i2) {
        this.a = oeoVar;
        this.b = i;
        this.c = i2;
        boolean z = okk.a;
    }

    public static /* synthetic */ Object e(opp oppVar, oob oobVar, oei oeiVar) {
        Object T = ogy.T(new opn(oobVar, oppVar, null), oeiVar);
        if (T == oeq.a) {
            return T;
        }
        return ocn.a;
    }

    public abstract Object b(onn onnVar, oei oeiVar);

    @Override // defpackage.opy
    public final ooa bT(oeo oeoVar) {
        boolean z = okk.a;
        oeo oeoVar2 = this.a;
        oeoVar.plus(oeoVar2);
        if (ogo.i(oeoVar2, this.a) && this.b == 0 && this.c == 2) {
            return this;
        }
        return c(oeoVar2, 0, 2);
    }

    @Override // defpackage.ooa
    public Object bU(oob oobVar, oei oeiVar) {
        return e(this, oobVar, oeiVar);
    }

    protected abstract opp c(oeo oeoVar, int i, int i2);

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        oeo oeoVar = this.a;
        if (oeoVar != oep.a) {
            Objects.toString(oeoVar);
            arrayList.add("context=".concat("EmptyCoroutineContext"));
        }
        int i = this.b;
        arrayList.add("capacity=" + i);
        if (this.c != 1) {
            Objects.toString(ogo.C(2));
            arrayList.add("onBufferOverflow=".concat(ogo.C(2)));
        }
        String a = okl.a(this);
        String aE = obr.aE(arrayList, ", ", null, null, 0, null, null, 62);
        return a + "[" + aE + "]";
    }
}
