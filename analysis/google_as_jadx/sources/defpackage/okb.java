package defpackage;
/* compiled from: PG */
/* renamed from: okb  reason: default package */
/* loaded from: classes.dex */
public final class okb {
    public static final oeo a(oeo oeoVar, oeo oeoVar2, boolean z) {
        boolean d = d(oeoVar);
        boolean d2 = d(oeoVar2);
        if (!d && !d2) {
            return oeoVar.plus(oeoVar2);
        }
        ogw ogwVar = new ogw();
        ogwVar.a = oeoVar2;
        oeo oeoVar3 = (oeo) oeoVar.fold(oep.a, new ojz(ogwVar, z));
        if (d2) {
            ogwVar.a = ((oeo) ogwVar.a).fold(oep.a, oka.b);
        }
        return oeoVar3.plus((oeo) ogwVar.a);
    }

    public static final oeo b(okh okhVar, oeo oeoVar) {
        oeo oeoVar2;
        oeo a = a(okhVar.bJ(), oeoVar, true);
        if (okk.a) {
            oeoVar2 = a.plus(new okf(okk.c.incrementAndGet()));
        } else {
            oeoVar2 = a;
        }
        if (a != oks.a && a.get(oek.b) == null) {
            return oeoVar2.plus(oks.a);
        }
        return oeoVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [oey] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static final omk c(oei oeiVar, oeo oeoVar, Object obj) {
        oey d;
        omk omkVar = null;
        if (!(oeiVar instanceof oey)) {
            return null;
        }
        oey oeyVar = oeiVar;
        if (oeoVar.get(oml.a) != null) {
            while (true) {
                if (!(oeyVar instanceof okq) && (d = oeyVar.d()) != null) {
                    boolean z = d instanceof omk;
                    oeyVar = d;
                    if (z) {
                        omkVar = (omk) d;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (omkVar != null) {
                omkVar.R(oeoVar, obj);
            }
        }
        return omkVar;
    }

    public static final boolean d(oeo oeoVar) {
        return ((Boolean) oeoVar.fold(false, oka.a)).booleanValue();
    }
}
