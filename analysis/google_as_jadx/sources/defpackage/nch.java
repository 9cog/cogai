package defpackage;
/* compiled from: PG */
/* renamed from: nch  reason: default package */
/* loaded from: classes.dex */
public final class nch extends mnz implements mpl {
    public static final nch a;
    private static volatile mpr d;
    public String b = "";
    public moo c = emptyProtobufList();
    private int e;

    static {
        nch nchVar = new nch();
        a = nchVar;
        mnz.registerDefaultInstance(nch.class, nchVar);
    }

    private nch() {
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
                                    synchronized (nch.class) {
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
                return new nch();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"e", "b", "c", ncg.class});
        }
        return (byte) 1;
    }
}
