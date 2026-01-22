package defpackage;
/* compiled from: PG */
/* renamed from: mbq  reason: default package */
/* loaded from: classes.dex */
public final class mbq extends mnz implements mpl {
    public static final mbq a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mbq mbqVar = new mbq();
        a = mbqVar;
        mnz.registerDefaultInstance(mbq.class, mbqVar);
    }

    private mbq() {
        emptyProtobufList();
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
                                    synchronized (mbq.class) {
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
                return new mbq();
            }
            return newMessageInfo(a, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001;\u0000\u00023\u0000\u0003<\u0000", new Object[]{"c", "b", mbs.class});
        }
        return (byte) 1;
    }
}
