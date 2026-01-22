package defpackage;

import java.util.Arrays;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: lid  reason: default package */
/* loaded from: classes.dex */
public final class lid extends lhx {
    private final Comparator e;

    public lid(Comparator comparator) {
        hgz.at(comparator);
        this.e = comparator;
    }

    @Override // defpackage.lhx, defpackage.lgf, defpackage.lgg
    public final /* synthetic */ void c(Object obj) {
        super.c(obj);
    }

    @Override // defpackage.lhx
    /* renamed from: l */
    public final lif g() {
        lmj lmjVar;
        Object[] objArr = this.a;
        int i = this.b;
        Comparator comparator = this.e;
        if (i == 0) {
            lmjVar = lif.Q(comparator);
        } else {
            hie.D(objArr, i);
            Arrays.sort(objArr, 0, i, comparator);
            int i2 = 1;
            for (int i3 = 1; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (comparator.compare(obj, objArr[i2 - 1]) != 0) {
                    objArr[i2] = obj;
                    i2++;
                }
            }
            Arrays.fill(objArr, i2, i, (Object) null);
            if (i2 < (objArr.length >> 1)) {
                objArr = Arrays.copyOf(objArr, i2);
            }
            lmjVar = new lmj(lgq.g(objArr, i2), comparator);
        }
        this.b = lmjVar.size();
        this.c = true;
        return lmjVar;
    }

    public final void m(Object... objArr) {
        super.h(objArr);
    }
}
