package defpackage;
/* compiled from: PG */
/* renamed from: fns  reason: default package */
/* loaded from: classes.dex */
public final class fns extends mnz implements mpl {
    public static final fns a;
    private static volatile mpr g;
    public int b;
    public fnl c;
    public fnm d;
    public fnr e;
    public float f;

    static {
        fns fnsVar = new fns();
        a = fnsVar;
        mnz.registerDefaultInstance(fns.class, fnsVar);
    }

    private fns() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (fns.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new fns();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0007\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0005ဉ\u0001\u0006ဉ\u0002\u0007ခ\u0003", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
