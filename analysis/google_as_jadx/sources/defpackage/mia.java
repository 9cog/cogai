package defpackage;
/* compiled from: PG */
/* renamed from: mia  reason: default package */
/* loaded from: classes.dex */
public final class mia extends mnz implements mpl {
    public static final mia a;
    private static volatile mpr h;
    public int b;
    public moo c = emptyProtobufList();
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";

    static {
        mia miaVar = new mia();
        a = miaVar;
        mnz.registerDefaultInstance(mia.class, miaVar);
    }

    private mia() {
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
                                    synchronized (mia.class) {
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
                return new mia();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\u001b\u0003ဈ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u0006ဈ\u0003", new Object[]{"b", "c", mhz.class, "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
