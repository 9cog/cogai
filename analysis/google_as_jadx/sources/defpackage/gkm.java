package defpackage;
/* compiled from: PG */
/* renamed from: gkm  reason: default package */
/* loaded from: classes.dex */
public final class gkm extends mnz implements mpl {
    public static final gkm a;
    private static volatile mpr e;
    public moo b = emptyProtobufList();
    public moo c = emptyProtobufList();
    public moo d = emptyProtobufList();

    static {
        gkm gkmVar = new gkm();
        a = gkmVar;
        mnz.registerDefaultInstance(gkm.class, gkmVar);
    }

    private gkm() {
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
                                    synchronized (gkm.class) {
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
                return new gkm();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b", new Object[]{"b", gkk.class, "c", gkk.class, "d", gkk.class});
        }
        return (byte) 1;
    }
}
