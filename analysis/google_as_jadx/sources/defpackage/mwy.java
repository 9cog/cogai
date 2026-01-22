package defpackage;
/* compiled from: PG */
/* renamed from: mwy  reason: default package */
/* loaded from: classes.dex */
public final class mwy extends mnz implements mpl {
    public static final mwy a;
    private static volatile mpr g;
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";

    static {
        mwy mwyVar = new mwy();
        a = mwyVar;
        mnz.registerDefaultInstance(mwy.class, mwyVar);
    }

    private mwy() {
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
                                    synchronized (mwy.class) {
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
                return new mwy();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
