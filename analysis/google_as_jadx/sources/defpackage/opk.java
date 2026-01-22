package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: opk  reason: default package */
/* loaded from: classes.dex */
public abstract class opk {
    private int a;
    public opm[] d;
    public int e;

    protected abstract opm e();

    protected abstract opm[] h();

    /* JADX INFO: Access modifiers changed from: protected */
    public final opm i() {
        opm opmVar;
        synchronized (this) {
            opm[] opmVarArr = this.d;
            if (opmVarArr == null) {
                opmVarArr = h();
                this.d = opmVarArr;
            } else {
                int i = this.e;
                int length = opmVarArr.length;
                if (i >= length) {
                    Object[] copyOf = Arrays.copyOf(opmVarArr, length + length);
                    ogo.d(copyOf, "copyOf(...)");
                    opmVarArr = (opm[]) copyOf;
                    this.d = opmVarArr;
                }
            }
            int i2 = this.a;
            do {
                opmVar = opmVarArr[i2];
                if (opmVar == null) {
                    opmVar = e();
                    opmVarArr[i2] = opmVar;
                }
                i2++;
                if (i2 >= opmVarArr.length) {
                    i2 = 0;
                }
            } while (!opmVar.a(this));
            this.a = i2;
            this.e++;
        }
        return opmVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void j(opm opmVar) {
        int i;
        oei[] b;
        synchronized (this) {
            int i2 = this.e - 1;
            this.e = i2;
            if (i2 == 0) {
                this.a = 0;
            }
            ogo.c(opmVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
            b = opmVar.b(this);
        }
        for (oei oeiVar : b) {
            if (oeiVar != null) {
                oeiVar.bN(ocn.a);
            }
        }
    }
}
