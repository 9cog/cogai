package defpackage;
/* compiled from: PG */
/* renamed from: jrs  reason: default package */
/* loaded from: classes.dex */
public final class jrs extends mnz implements mpl {
    public static final jrs a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public long d;

    static {
        jrs jrsVar = new jrs();
        a = jrsVar;
        mnz.registerDefaultInstance(jrs.class, jrsVar);
    }

    private jrs() {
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
                                    synchronized (jrs.class) {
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
                return new jrs();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0003ဂ\u0002", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
