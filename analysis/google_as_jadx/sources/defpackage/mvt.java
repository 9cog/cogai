package defpackage;
/* compiled from: PG */
/* renamed from: mvt  reason: default package */
/* loaded from: classes.dex */
public final class mvt extends mnz implements mpl {
    public static final mog a = new mvu(1);
    public static final mvt b;
    private static volatile mpr g;
    public String c = "";
    public String d = "";
    public String e = "";
    public mof f = emptyIntList();

    static {
        mvt mvtVar = new mvt();
        b = mvtVar;
        mnz.registerDefaultInstance(mvt.class, mvtVar);
    }

    private mvt() {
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
                                    synchronized (mvt.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            g = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new mvt();
            }
            return newMessageInfo(b, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004,", new Object[]{"c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
