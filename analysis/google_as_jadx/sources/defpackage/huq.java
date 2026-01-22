package defpackage;
/* compiled from: PG */
/* renamed from: huq  reason: default package */
/* loaded from: classes.dex */
public final class huq extends mnz implements mpl {
    public static final huq a;
    private static volatile mpr e;
    public int b;
    public int c;
    public int d;

    static {
        huq huqVar = new huq();
        a = huqVar;
        mnz.registerDefaultInstance(huq.class, huqVar);
    }

    private huq() {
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
                                    synchronized (huq.class) {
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
                return new huq();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", "c", huo.a, "d", huo.b});
        }
        return (byte) 1;
    }
}
