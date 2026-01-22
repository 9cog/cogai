package defpackage;
/* compiled from: PG */
/* renamed from: jhe  reason: default package */
/* loaded from: classes.dex */
public final class jhe extends mnz implements mpl {
    public static final jhe a;
    private static volatile mpr j;
    public int b;
    public String c = "";
    public mmy d = mmy.b;
    public String e = "";
    public moo f = emptyProtobufList();
    public moo g = mnz.emptyProtobufList();
    public boolean h;
    public long i;

    static {
        jhe jheVar = new jhe();
        a = jheVar;
        mnz.registerDefaultInstance(jhe.class, jheVar);
    }

    private jhe() {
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (jhe.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new jhe();
            }
            return newMessageInfo(a, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဈ\u0002\u0002ဈ\u0000\u0003ည\u0001\u0004\u001b\u0005\u001a\bဇ\u0003\tဂ\u0004", new Object[]{"b", "e", "c", "d", "f", jhf.class, "g", "h", "i"});
        }
        return (byte) 1;
    }
}
