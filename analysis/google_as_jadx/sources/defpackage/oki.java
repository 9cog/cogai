package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: oki  reason: default package */
/* loaded from: classes.dex */
public final class oki {
    public static final oki a;
    public static final oki b;
    public static final oki c;
    public static final oki d;
    private static final /* synthetic */ oki[] e;

    static {
        oki okiVar = new oki("DEFAULT", 0);
        a = okiVar;
        oki okiVar2 = new oki("LAZY", 1);
        b = okiVar2;
        oki okiVar3 = new oki("ATOMIC", 2);
        c = okiVar3;
        oki okiVar4 = new oki("UNDISPATCHED", 3);
        d = okiVar4;
        oki[] okiVarArr = {okiVar, okiVar2, okiVar3, okiVar4};
        e = okiVarArr;
        ogl.D(okiVarArr);
    }

    private oki(String str, int i) {
    }

    public static oki[] values() {
        return (oki[]) e.clone();
    }

    public final void a(ofx ofxVar, Object obj, oei oeiVar) {
        Object a2;
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            oeo e2 = oeiVar.e();
                            Object b2 = oru.b(e2, null);
                            ogl.E(oeiVar);
                            if (!(ofxVar instanceof oev)) {
                                a2 = ogl.G(ofxVar, obj, oeiVar);
                            } else {
                                ogy.c(ofxVar, 2);
                                a2 = ofxVar.a(obj, oeiVar);
                            }
                            oru.c(e2, b2);
                            if (a2 != oeq.a) {
                                oeiVar.bN(a2);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            oeiVar.bN(obr.j(th));
                            return;
                        }
                    }
                    throw new obz();
                }
                ogl.I(ogl.H(ofxVar, obj, oeiVar)).bN(ocn.a);
                return;
            }
            return;
        }
        okl.x(ofxVar, obj, oeiVar);
    }

    public final boolean b() {
        if (this == b) {
            return true;
        }
        return false;
    }
}
