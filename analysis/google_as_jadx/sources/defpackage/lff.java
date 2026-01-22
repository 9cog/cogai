package defpackage;

import j$.util.Objects;
import java.lang.reflect.Array;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lff  reason: default package */
/* loaded from: classes.dex */
public final class lff extends lmm {
    public final lgy b;
    public final lgy c;
    public final int[] d;
    public final int[] e;
    public final Object[][] f;
    private final lgy g;
    private final lgy h;
    private final int[] i;
    private final int[] j;

    public lff(lgq lgqVar, lhz lhzVar, lhz lhzVar2) {
        this.f = (Object[][]) Array.newInstance(Object.class, lhzVar.size(), lhzVar2.size());
        lgy G = hie.G(lhzVar);
        this.b = G;
        lgy G2 = hie.G(lhzVar2);
        this.c = G2;
        this.d = new int[((lmh) G).c];
        this.e = new int[((lmh) G2).c];
        int[] iArr = new int[lgqVar.size()];
        int[] iArr2 = new int[lgqVar.size()];
        for (int i = 0; i < lgqVar.size(); i++) {
            lnk lnkVar = (lnk) lgqVar.get(i);
            Object b = lnkVar.b();
            Object a = lnkVar.a();
            int intValue = ((Integer) Objects.requireNonNull((Integer) this.b.get(b))).intValue();
            int intValue2 = ((Integer) Objects.requireNonNull((Integer) this.c.get(a))).intValue();
            v(b, a, this.f[intValue][intValue2], lnkVar.c());
            this.f[intValue][intValue2] = lnkVar.c();
            int[] iArr3 = this.d;
            iArr3[intValue] = iArr3[intValue] + 1;
            int[] iArr4 = this.e;
            iArr4[intValue2] = iArr4[intValue2] + 1;
            iArr[i] = intValue;
            iArr2[i] = intValue2;
        }
        this.i = iArr;
        this.j = iArr2;
        this.g = new lfe(this);
        this.h = new lfa(this);
    }

    @Override // defpackage.ldu
    public final Object a(Object obj, Object obj2) {
        Integer num = (Integer) this.b.get(obj);
        Integer num2 = (Integer) this.c.get(obj2);
        if (num != null && num2 != null) {
            return this.f[num.intValue()][num2.intValue()];
        }
        return null;
    }

    @Override // defpackage.lnl
    public final int i() {
        return this.i.length;
    }

    @Override // defpackage.lih
    public final lgy j() {
        return lgy.h(this.h);
    }

    @Override // defpackage.lih, defpackage.lnl
    /* renamed from: k */
    public final lgy n() {
        return lgy.h(this.g);
    }

    @Override // defpackage.lmm
    public final lnk l(int i) {
        int[] iArr = this.j;
        int i2 = this.i[i];
        int i3 = iArr[i];
        return t(s().w().get(i2), r().w().get(i3), Objects.requireNonNull(this.f[i2][i3]));
    }

    @Override // defpackage.lmm
    public final Object m(int i) {
        return Objects.requireNonNull(this.f[this.i[i]][this.j[i]]);
    }

    @Override // defpackage.lmm, defpackage.lih
    Object writeReplace() {
        return lig.a(this, this.i, this.j);
    }
}
