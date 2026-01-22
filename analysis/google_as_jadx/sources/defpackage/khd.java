package defpackage;
/* compiled from: PG */
/* renamed from: khd  reason: default package */
/* loaded from: classes.dex */
public final class khd extends mnz implements mpl {
    public static final khd a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public moo d = mnz.emptyProtobufList();

    static {
        khd khdVar = new khd();
        a = khdVar;
        mnz.registerDefaultInstance(khd.class, khdVar);
    }

    private khd() {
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
                                    synchronized (khd.class) {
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
                return new khd();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
