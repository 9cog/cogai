package defpackage;
/* compiled from: PG */
/* renamed from: lwu  reason: default package */
/* loaded from: classes.dex */
public final class lwu extends mnz implements mpl {
    public static final lwu a;
    private static volatile mpr g;
    public int b;
    public int c;
    public lwo d;
    public int e;
    public int f;

    static {
        lwu lwuVar = new lwu();
        a = lwuVar;
        mnz.registerDefaultInstance(lwu.class, lwuVar);
    }

    private lwu() {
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
                                    synchronized (lwu.class) {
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
                return new lwu();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003᠌\u0002\u0004င\u0003", new Object[]{"b", "c", lxi.c, "d", "e", lxi.a, "f"});
        }
        return (byte) 1;
    }
}
