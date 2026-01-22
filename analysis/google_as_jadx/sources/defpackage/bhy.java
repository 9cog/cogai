package defpackage;
/* compiled from: PG */
/* renamed from: bhy  reason: default package */
/* loaded from: classes.dex */
public final class bhy extends mnz implements mpl {
    public static final bhy a;
    private static volatile mpr e;
    public int b;
    public int c;
    public int d;

    static {
        bhy bhyVar = new bhy();
        a = bhyVar;
        mnz.registerDefaultInstance(bhy.class, bhyVar);
    }

    private bhy() {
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
                                    synchronized (bhy.class) {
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
                return new bhy();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"b", "c", mru.l, "d"});
        }
        return (byte) 1;
    }
}
