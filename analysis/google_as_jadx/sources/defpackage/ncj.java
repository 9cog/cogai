package defpackage;
/* compiled from: PG */
/* renamed from: ncj  reason: default package */
/* loaded from: classes.dex */
public final class ncj extends mnz implements mpl {
    public static final ncj a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        ncj ncjVar = new ncj();
        a = ncjVar;
        mnz.registerDefaultInstance(ncj.class, ncjVar);
    }

    private ncj() {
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
                                    synchronized (ncj.class) {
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
                return new ncj();
            }
            return newMessageInfo(a, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001;\u0000\u0002;\u0000", new Object[]{"c", "b"});
        }
        return (byte) 1;
    }
}
