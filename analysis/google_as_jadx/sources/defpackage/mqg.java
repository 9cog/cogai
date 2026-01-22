package defpackage;
/* compiled from: PG */
/* renamed from: mqg  reason: default package */
/* loaded from: classes.dex */
public final class mqg extends mnz implements mpl {
    public static final mqg a;
    private static volatile mpr d;
    public long b;
    public int c;

    static {
        mqg mqgVar = new mqg();
        a = mqgVar;
        mnz.registerDefaultInstance(mqg.class, mqgVar);
    }

    private mqg() {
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
                                    synchronized (mqg.class) {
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
                return new mqg();
            }
            return newMessageInfo(a, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
