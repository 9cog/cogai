package defpackage;
/* compiled from: PG */
/* renamed from: muh  reason: default package */
/* loaded from: classes.dex */
public final class muh extends mnz implements mpl {
    public static final muh a;
    private static volatile mpr g;
    public int b;
    public int c;
    public mof d = emptyIntList();
    public String e = "";
    public String f = "";

    static {
        muh muhVar = new muh();
        a = muhVar;
        mnz.registerDefaultInstance(muh.class, muhVar);
    }

    private muh() {
        emptyProtobufList();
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
                                    synchronized (muh.class) {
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
                return new muh();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\f\u0002\u000b\u0003+\u0004Ȉ\u0005Ȉ", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
