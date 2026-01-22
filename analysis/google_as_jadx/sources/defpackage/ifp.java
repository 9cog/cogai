package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ifp  reason: default package */
/* loaded from: classes.dex */
public final class ifp implements kab {
    private static String b(String str, String str2) {
        return str + "|" + str2;
    }

    @Override // defpackage.kab
    public final /* bridge */ /* synthetic */ mpk a(bdy bdyVar, mpk mpkVar) {
        bdy bdyVar2 = bdyVar;
        hvv hvvVar = (hvv) mpkVar;
        if (!hvvVar.e) {
            HashSet hashSet = new HashSet();
            mns builder = hvvVar.toBuilder();
            if (!builder.b.isMutable()) {
                builder.o();
            }
            hvv hvvVar2 = (hvv) builder.b;
            int i = 2;
            hvvVar2.b |= 2;
            hvvVar2.e = true;
            lnq it = bdyVar.w().entrySet().iterator();
            while (it.hasNext()) {
                List c = mjx.f("|").c((CharSequence) ((Map.Entry) it.next()).getKey());
                if (c.size() >= 4) {
                    String str = (String) c.get(0);
                    String str2 = (String) c.get(1);
                    int parseInt = Integer.parseInt((String) c.get(i));
                    String str3 = str + "|" + str2 + "|" + parseInt;
                    if (!hashSet.contains(str3)) {
                        hashSet.add(str3);
                        String b = b(str3, "w");
                        String b2 = b(str3, "c");
                        long x = bdyVar2.x(b);
                        long x2 = bdyVar2.x(b2);
                        mns createBuilder = hvn.a.createBuilder();
                        mns createBuilder2 = hvs.a.createBuilder();
                        if (!createBuilder2.b.isMutable()) {
                            createBuilder2.o();
                        }
                        mnz mnzVar = createBuilder2.b;
                        hvs hvsVar = (hvs) mnzVar;
                        str2.getClass();
                        hvsVar.b |= 1;
                        hvsVar.c = str2;
                        if (!mnzVar.isMutable()) {
                            createBuilder2.o();
                        }
                        hvs hvsVar2 = (hvs) createBuilder2.b;
                        str.getClass();
                        hvsVar2.b |= 2;
                        hvsVar2.d = str;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        hvn hvnVar = (hvn) createBuilder.b;
                        hvs hvsVar3 = (hvs) createBuilder2.m();
                        hvsVar3.getClass();
                        hvnVar.c = hvsVar3;
                        hvnVar.b |= 1;
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar2 = createBuilder.b;
                        hvn hvnVar2 = (hvn) mnzVar2;
                        hvnVar2.b |= 8;
                        hvnVar2.f = parseInt;
                        if (!mnzVar2.isMutable()) {
                            createBuilder.o();
                        }
                        mnz mnzVar3 = createBuilder.b;
                        hvn hvnVar3 = (hvn) mnzVar3;
                        hvnVar3.b |= 16;
                        hvnVar3.g = x2;
                        if (!mnzVar3.isMutable()) {
                            createBuilder.o();
                        }
                        hvn hvnVar4 = (hvn) createBuilder.b;
                        hvnVar4.b |= 32;
                        hvnVar4.h = x;
                        if (!builder.b.isMutable()) {
                            builder.o();
                        }
                        hvv hvvVar3 = (hvv) builder.b;
                        hvn hvnVar5 = (hvn) createBuilder.m();
                        hvnVar5.getClass();
                        hvvVar3.a();
                        hvvVar3.d.add(hvnVar5);
                        bdyVar2 = bdyVar;
                        i = 2;
                    }
                }
                bdyVar2 = bdyVar;
            }
            return (hvv) builder.m();
        }
        return hvvVar;
    }
}
