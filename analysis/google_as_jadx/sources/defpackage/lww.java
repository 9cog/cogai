package defpackage;
/* compiled from: PG */
/* renamed from: lww  reason: default package */
/* loaded from: classes.dex */
public final class lww extends mnz implements mpl {
    public static final lww a;
    private static volatile mpr g;
    public int b;
    public int c;
    public long d;
    public long e;
    public int f;

    static {
        lww lwwVar = new lww();
        a = lwwVar;
        mnz.registerDefaultInstance(lww.class, lwwVar);
    }

    private lww() {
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
                                    synchronized (lww.class) {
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
                return new lww();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003", new Object[]{"b", "c", lxi.f, "d", "e", "f"});
        }
        return (byte) 1;
    }
}
