package defpackage;
/* compiled from: PG */
/* renamed from: bhv  reason: default package */
/* loaded from: classes.dex */
public final class bhv extends mnz implements mpl {
    public static final bhv a;
    private static volatile mpr f;
    public int b;
    public int c;
    public int d;
    public String e = "";

    static {
        bhv bhvVar = new bhv();
        a = bhvVar;
        mnz.registerDefaultInstance(bhv.class, bhvVar);
    }

    private bhv() {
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
                                    synchronized (bhv.class) {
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
                return new bhv();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"b", "c", mru.p, "d", mru.o, "e"});
        }
        return (byte) 1;
    }
}
