package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: hzb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hzb implements lzc {
    public final /* synthetic */ hzv a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ hzb(hzv hzvVar, boolean z, Object obj, int i) {
        this.d = i;
        this.a = hzvVar;
        this.b = z;
        this.c = obj;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [lzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.d != 0) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            hzv hzvVar = this.a;
            if (!booleanValue) {
                hzvVar.b.k(1036);
                return mgb.H(new IOException("Unable to update file group metadata"));
            }
            ?? r8 = this.c;
            if (this.b) {
                new ggp(hzvVar.b, (byte[]) null).t(1072, (hvj) mgb.P(r8));
            }
            return mgb.I((hvj) mgb.P(r8));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (true) {
            final hzv hzvVar2 = this.a;
            if (it.hasNext()) {
                final hvs hvsVar = (hvs) it.next();
                if (!hvsVar.f) {
                    final ?? r3 = this.c;
                    final boolean z = this.b;
                    arrayList.add(hzvVar2.q(hzvVar2.c.g(hvsVar), new lzc() { // from class: hzo
                        @Override // defpackage.lzc
                        public final man a(Object obj2) {
                            hvj hvjVar = (hvj) obj2;
                            if (hvjVar != null) {
                                int m = gsc.m(hvjVar.r);
                                boolean z2 = true;
                                if (m == 0 || m == 1) {
                                    hvl hvlVar = hvjVar.m;
                                    if (hvlVar == null) {
                                        hvlVar = hvl.a;
                                    }
                                    int C = a.C(hvlVar.d);
                                    if (C == 0 || C != 2) {
                                        hvl hvlVar2 = hvjVar.m;
                                        if (hvlVar2 == null) {
                                            hvlVar2 = hvl.a;
                                        }
                                        int C2 = a.C(hvlVar2.d);
                                        if (C2 != 0 && C2 == 3) {
                                            long j = hfc.j();
                                            hvi hviVar = hvjVar.c;
                                            if (hviVar == null) {
                                                hviVar = hvi.a;
                                            }
                                            long j2 = j - hviVar.d;
                                            hvl hvlVar3 = hvjVar.m;
                                            if (hvlVar3 == null) {
                                                hvlVar3 = hvl.a;
                                            }
                                            if (j2 / 1000 > hvlVar3.e) {
                                                mns builder = hvjVar.toBuilder();
                                                hvl hvlVar4 = hvjVar.m;
                                                if (hvlVar4 == null) {
                                                    hvlVar4 = hvl.a;
                                                }
                                                mns builder2 = hvlVar4.toBuilder();
                                                if (!builder2.b.isMutable()) {
                                                    builder2.o();
                                                }
                                                hvl hvlVar5 = (hvl) builder2.b;
                                                hvlVar5.d = 1;
                                                hvlVar5.b = 2 | hvlVar5.b;
                                                if (!builder.b.isMutable()) {
                                                    builder.o();
                                                }
                                                hvj hvjVar2 = (hvj) builder.b;
                                                hvl hvlVar6 = (hvl) builder2.m();
                                                hvlVar6.getClass();
                                                hvjVar2.m = hvlVar6;
                                                hvjVar2.b |= 2048;
                                                hvjVar = (hvj) builder.m();
                                            }
                                        }
                                        z2 = false;
                                    }
                                    boolean z3 = z;
                                    String str = hvjVar.d;
                                    int i = iey.a;
                                    if (!z3 && !z2) {
                                        return mgb.I(null);
                                    }
                                    hvl hvlVar7 = hvjVar.m;
                                    if (hvlVar7 == null) {
                                        hvlVar7 = hvl.a;
                                    }
                                    return hzv.this.e(hvsVar, hvlVar7, r3);
                                }
                            }
                            return mgb.I(null);
                        }
                    }));
                }
            } else {
                return gsc.H(arrayList).m(new hyx(3), hzvVar2.e);
            }
        }
    }
}
