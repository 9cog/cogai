package defpackage;
/* compiled from: PG */
/* renamed from: mxg  reason: default package */
/* loaded from: classes.dex */
public final class mxg extends mnz implements mpl {
    public static final mxg a;
    private static volatile mpr e;
    public String b = "";
    public moo c = mnz.emptyProtobufList();
    public boolean d;

    static {
        mxg mxgVar = new mxg();
        a = mxgVar;
        mnz.registerDefaultInstance(mxg.class, mxgVar);
    }

    private mxg() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (mxg.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new mxg();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003\u0007", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
