package defpackage;
/* compiled from: PG */
/* renamed from: mtd  reason: default package */
/* loaded from: classes.dex */
public final class mtd extends mnz implements mpl {
    public static final mtd a;
    private static volatile mpr f;
    public String b = "";
    public String c = "";
    public String d = "";
    public mof e = emptyIntList();

    static {
        mtd mtdVar = new mtd();
        a = mtdVar;
        mnz.registerDefaultInstance(mtd.class, mtdVar);
    }

    private mtd() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (mtd.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new mtd();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004,", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
