package defpackage;
/* compiled from: PG */
/* renamed from: mfo  reason: default package */
/* loaded from: classes.dex */
public final class mfo extends mnz implements mpl {
    public static final mfo a;
    private static volatile mpr d;
    public moo b = mnz.emptyProtobufList();
    public moo c = mnz.emptyProtobufList();

    static {
        mfo mfoVar = new mfo();
        a = mfoVar;
        mnz.registerDefaultInstance(mfo.class, mfoVar);
    }

    private mfo() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (mfo.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new mfo();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001a", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
