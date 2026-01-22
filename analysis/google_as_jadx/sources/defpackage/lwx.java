package defpackage;
/* compiled from: PG */
/* renamed from: lwx  reason: default package */
/* loaded from: classes.dex */
public final class lwx extends mnz implements mpl {
    public static final lwx a;
    private static volatile mpr g;
    public int b;
    public int c;
    public int d;
    public moo e = emptyProtobufList();
    public long f;

    static {
        lwx lwxVar = new lwx();
        a = lwxVar;
        mnz.registerDefaultInstance(lwx.class, lwxVar);
    }

    private lwx() {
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
                                    synchronized (lwx.class) {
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
                return new lwx();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004ဂ\u0002", new Object[]{"b", "c", lxi.g, "d", lxi.h, "e", lwo.class, "f"});
        }
        return (byte) 1;
    }
}
