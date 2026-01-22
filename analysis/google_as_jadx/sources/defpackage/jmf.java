package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Stream;
/* compiled from: PG */
/* renamed from: jmf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jmf implements lzc {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jmf(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                return ((jmn) this.a).c.c(lhz.G((lgq) obj));
            }
            Object obj2 = this.a;
            lph lphVar = jmn.a;
            Stream stream = Collection.EL.stream((lhz) obj);
            Objects.requireNonNull(obj2);
            Stream filter = stream.filter(new jmm(obj2, 2));
            int i2 = lgq.d;
            return mgb.I((lgq) filter.collect(led.a));
        }
        int i3 = lgq.d;
        lgq lgqVar = lmc.a;
        lhz G = lhz.G((lgq) obj);
        jmn jmnVar = (jmn) this.a;
        return knj.C(jmnVar.c.d(G), new jmj(lgqVar, 3), jmnVar.b);
    }
}
