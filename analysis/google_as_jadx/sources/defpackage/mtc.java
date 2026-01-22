package defpackage;
/* compiled from: PG */
/* renamed from: mtc  reason: default package */
/* loaded from: classes.dex */
public final class mtc extends mnz implements mpl {
    public static final mtc a;
    private static volatile mpr g;
    public int b;
    public mqg c;
    public mnj d;
    public mux e;
    public mtb f;

    static {
        mtc mtcVar = new mtc();
        a = mtcVar;
        mnz.registerDefaultInstance(mtc.class, mtcVar);
    }

    private mtc() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        int ordinal = mnyVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mtc.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return a;
                    }
                    return new mns(a);
                }
                return new mtc();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0007\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0004ဉ\u0002\u0007ဉ\u0005", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
