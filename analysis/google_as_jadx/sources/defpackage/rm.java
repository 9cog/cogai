package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: rm  reason: default package */
/* loaded from: classes.dex */
public class rm extends ri {
    public ri[] ar = new ri[4];
    public int as = 0;

    public final void T(ArrayList arrayList, int i, sb sbVar) {
        for (int i2 = 0; i2 < this.as; i2++) {
            sbVar.d(this.ar[i2]);
        }
        for (int i3 = 0; i3 < this.as; i3++) {
            kr.s(this.ar[i3], i, arrayList, sbVar);
        }
    }
}
