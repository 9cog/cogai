package defpackage;
/* compiled from: PG */
/* renamed from: fmu  reason: default package */
/* loaded from: classes.dex */
public final class fmu extends mnz implements mpl {
    public static final fmu a;
    private static volatile mpr h;
    public int b;
    public int c;
    public int d;
    public moo e = emptyProtobufList();
    public int f;
    public fna g;

    static {
        fmu fmuVar = new fmu();
        a = fmuVar;
        mnz.registerDefaultInstance(fmu.class, fmuVar);
    }

    private fmu() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (fmu.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new fmu();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\b\u0005\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0006\u001b\u0007᠌\u0005\bဉ\u0006", new Object[]{"b", "c", mez.a, "d", mez.b, "e", fml.class, "f", mez.c, "g"});
        }
        return (byte) 1;
    }
}
