package defpackage;
/* compiled from: PG */
/* renamed from: lwz  reason: default package */
/* loaded from: classes.dex */
public final class lwz extends mnz implements mpl {
    public static final lwz a;
    private static volatile mpr f;
    public int b;
    public lwo c;
    public long d;
    public long e;

    static {
        lwz lwzVar = new lwz();
        a = lwzVar;
        mnz.registerDefaultInstance(lwz.class, lwzVar);
    }

    private lwz() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (lwz.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new lwz();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
