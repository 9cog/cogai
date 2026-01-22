package defpackage;
/* compiled from: PG */
/* renamed from: nai  reason: default package */
/* loaded from: classes.dex */
public final class nai extends mnz implements mpl {
    public static final nai a;
    private static volatile mpr e;
    public int b;
    public boolean c;
    public int d;

    static {
        nai naiVar = new nai();
        a = naiVar;
        mnz.registerDefaultInstance(nai.class, naiVar);
    }

    private nai() {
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
                                    synchronized (nai.class) {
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
                return new nai();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001", new Object[]{"b", "c", "d", naj.a});
        }
        return (byte) 1;
    }
}
