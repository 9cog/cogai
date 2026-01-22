package defpackage;
/* compiled from: PG */
/* renamed from: mut  reason: default package */
/* loaded from: classes.dex */
public final class mut extends mnz implements mpl {
    public static final mut a;
    private static volatile mpr h;
    public int b;
    public muo c;
    public muc d;
    public String e = "";
    public mof f = emptyIntList();
    public String g = "";

    static {
        mut mutVar = new mut();
        a = mutVar;
        mnz.registerDefaultInstance(mut.class, mutVar);
    }

    private mut() {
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
                                    synchronized (mut.class) {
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
                return new mut();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004,\u0005Ȉ", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
