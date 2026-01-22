package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: hyy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hyy implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ mnz b;
    public final /* synthetic */ mnz c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    private final /* synthetic */ int f;

    public /* synthetic */ hyy(hzv hzvVar, hvh hvhVar, hvj hvjVar, hvy hvyVar, hvw hvwVar, int i) {
        this.f = i;
        this.a = hzvVar;
        this.b = hvhVar;
        this.c = hvjVar;
        this.d = hvyVar;
        this.e = hvwVar;
    }

    /* JADX WARN: Type inference failed for: r13v4, types: [lzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        int A;
        boolean z;
        int A2;
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                hzt hztVar = (hzt) obj;
                hztVar.name();
                hvh hvhVar = (hvh) this.b;
                String str = hvhVar.c;
                hvj hvjVar = (hvj) this.c;
                String str2 = hvjVar.d;
                int i2 = iey.a;
                hvy hvyVar = (hvy) mgb.P(this.a);
                int ordinal = hztVar.ordinal();
                Object obj2 = this.d;
                Object obj3 = this.e;
                if (ordinal != 1) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            hvr b = hvr.b(hvyVar.d);
                            if (b == null) {
                                b = hvr.NONE;
                            }
                            if (b == hvr.DOWNLOAD_COMPLETE && (A2 = a.A(hvhVar.m)) != 0 && A2 == 2) {
                                return ((hzv) obj2).y(hvjVar, hvhVar, (hvw) obj3, hvyVar, 6);
                            }
                        }
                        String str3 = hvhVar.c;
                        String str4 = hvjVar.d;
                        return mai.a;
                    }
                    return ((hzv) obj2).x(hvjVar, hvhVar, (hvw) obj3, hvyVar, 4);
                }
                hvw hvwVar = (hvw) obj3;
                hzv hzvVar = (hzv) obj2;
                return hzvVar.q(hzvVar.z(hvjVar, hvhVar, hvyVar, hvwVar, hvyVar.g, hvjVar.l, 3), new hze(2));
            }
            hvj hvjVar2 = (hvj) obj;
            Object obj4 = this.a;
            mnz mnzVar = this.c;
            Object obj5 = this.e;
            if (hvjVar2 == null) {
                hzv hzvVar2 = (hzv) obj5;
                return hzvVar2.q(hzvVar2.g((hvs) mnzVar, true), new hyv(mnzVar, obj4, 7));
            }
            ((AtomicReference) obj4).set(hvjVar2);
            hvi hviVar = hvjVar2.c;
            if (hviVar == null) {
                hviVar = hvi.a;
            }
            int i3 = hviVar.g + 1;
            mns builder = hvjVar2.toBuilder();
            mns builder2 = hviVar.toBuilder();
            if (!builder2.b.isMutable()) {
                builder2.o();
            }
            hvi hviVar2 = (hvi) builder2.b;
            hviVar2.b = 16 | hviVar2.b;
            hviVar2.g = i3;
            if (!builder.b.isMutable()) {
                builder.o();
            }
            hvj hvjVar3 = (hvj) builder.b;
            hvi hviVar3 = (hvi) builder2.m();
            hviVar3.getClass();
            hvjVar3.c = hviVar3;
            hvjVar3.b |= 1;
            hvj hvjVar4 = (hvj) builder.m();
            if ((hviVar.b & 8) != 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = !z;
            if (!z) {
                long j = hfc.j();
                hvi hviVar4 = hvjVar4.c;
                if (hviVar4 == null) {
                    hviVar4 = hvi.a;
                }
                mns builder3 = hviVar4.toBuilder();
                if (!builder3.b.isMutable()) {
                    builder3.o();
                }
                hvi hviVar5 = (hvi) builder3.b;
                hviVar5.b |= 8;
                hviVar5.f = j;
                hvi hviVar6 = (hvi) builder3.m();
                mns builder4 = hvjVar4.toBuilder();
                if (!builder4.b.isMutable()) {
                    builder4.o();
                }
                hvj hvjVar5 = (hvj) builder4.b;
                hviVar6.getClass();
                hvjVar5.c = hviVar6;
                hvjVar5.b |= 1;
                hvjVar4 = (hvj) builder4.m();
            }
            man I = mgb.I(hvjVar4);
            if (!z) {
                final ArrayList arrayList = new ArrayList();
                for (hvh hvhVar2 : hvjVar4.o) {
                    arrayList.add(((hzv) obj5).j(hvhVar2, hvjVar4));
                }
                ggp ggpVar = new ggp(mgb.U(arrayList), (byte[]) null);
                Callable callable = new Callable() { // from class: hzd
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        for (man manVar : arrayList) {
                            hvr hvrVar = (hvr) mgb.P(manVar);
                            if (hvrVar != hvr.NONE && hvrVar != hvr.SUBSCRIBED) {
                                return false;
                            }
                        }
                        return true;
                    }
                };
                hzv hzvVar3 = (hzv) obj5;
                I = ihe.d(ggpVar.m(callable, hzvVar3.e)).e(new hzh(hvjVar4, 0), hzvVar3.e);
            }
            ?? r13 = this.d;
            mnz mnzVar2 = this.b;
            ihe d = ihe.d(I);
            hyv hyvVar = new hyv(obj5, mnzVar, 0);
            hzv hzvVar4 = (hzv) obj5;
            return ihe.d(d.f(hyvVar, hzvVar4.e).f(new hzb(hzvVar4, z2, I, 1), hzvVar4.e)).b(IOException.class, new hze(0), hzvVar4.e).f(new hza(hzvVar4, (hvl) mnzVar2, (hvs) mnzVar, (lzc) r13, 5), hzvVar4.e);
        }
        hzt hztVar2 = (hzt) obj;
        hztVar2.name();
        final hvh hvhVar3 = (hvh) this.b;
        String str5 = hvhVar3.c;
        final hvj hvjVar6 = (hvj) this.c;
        String str6 = hvjVar6.d;
        int i4 = iey.a;
        int ordinal2 = hztVar2.ordinal();
        Object obj6 = this.a;
        Object obj7 = this.d;
        Object obj8 = this.e;
        if (ordinal2 != 1) {
            if (ordinal2 != 3) {
                if (ordinal2 == 4 && (A = a.A(hvhVar3.m)) != 0 && A == 2) {
                    return ((hzv) obj6).y(hvjVar6, hvhVar3, (hvw) obj8, (hvy) obj7, 7);
                }
                int A3 = a.A(hvhVar3.m);
                if (A3 != 0 && A3 == 2) {
                    hzv.B(((hzv) obj6).b, hvjVar6, hvhVar3, 16);
                }
                String str7 = hvhVar3.c;
                String str8 = hvjVar6.d;
                return ((hzv) obj6).r(hvjVar6, hvhVar3, (hvw) obj8, hvjVar6.l);
            }
            return ((hzv) obj6).x(hvjVar6, hvhVar3, (hvw) obj8, (hvy) obj7, 5);
        }
        final long j2 = hvjVar6.l;
        hvy hvyVar2 = (hvy) obj7;
        if (hzv.u(hvyVar2, j2)) {
            String str9 = hvhVar3.c;
            String str10 = hvjVar6.d;
            final hvw hvwVar2 = (hvw) obj8;
            final hzv hzvVar5 = (hzv) obj6;
            return hzvVar5.q(hzvVar5.z(hvjVar6, hvhVar3, hvyVar2, hvwVar2, hvyVar2.g, j2, 27), new lzc() { // from class: hzg
                @Override // defpackage.lzc
                public final man a(Object obj9) {
                    if (!((Boolean) obj9).booleanValue()) {
                        long j3 = j2;
                        hvw hvwVar3 = hvwVar2;
                        hvh hvhVar4 = hvhVar3;
                        return hzv.this.r(hvjVar6, hvhVar4, hvwVar3, j3);
                    }
                    return mai.a;
                }
            });
        }
        return mai.a;
    }

    public /* synthetic */ hyy(hzv hzvVar, hvh hvhVar, hvj hvjVar, man manVar, hvw hvwVar, int i) {
        this.f = i;
        this.d = hzvVar;
        this.b = hvhVar;
        this.c = hvjVar;
        this.a = manVar;
        this.e = hvwVar;
    }

    public /* synthetic */ hyy(hzv hzvVar, hvs hvsVar, AtomicReference atomicReference, hvl hvlVar, lzc lzcVar, int i) {
        this.f = i;
        this.e = hzvVar;
        this.c = hvsVar;
        this.a = atomicReference;
        this.b = hvlVar;
        this.d = lzcVar;
    }
}
