package defpackage;
/* compiled from: PG */
/* renamed from: hia  reason: default package */
/* loaded from: classes.dex */
public final class hia extends mnz implements mpl {
    public static final hia a;
    private static volatile mpr d;
    public int b;
    public moo c = emptyProtobufList();
    private int e;

    static {
        hia hiaVar = new hia();
        a = hiaVar;
        mnz.registerDefaultInstance(hia.class, hiaVar);
    }

    private hia() {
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
                                    synchronized (hia.class) {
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
                return new hia();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u001b", new Object[]{"e", "b", "c", hhs.class});
        }
        return (byte) 1;
    }
}
