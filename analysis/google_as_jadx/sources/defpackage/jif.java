package defpackage;
/* compiled from: PG */
/* renamed from: jif  reason: default package */
/* loaded from: classes.dex */
public final class jif extends mnz implements mpl {
    public static final jif a;
    private static volatile mpr h;
    public int b;
    public long f;
    public String c = "";
    public mmy d = mmy.b;
    public String e = "";
    public moo g = emptyProtobufList();

    static {
        jif jifVar = new jif();
        a = jifVar;
        mnz.registerDefaultInstance(jif.class, jifVar);
    }

    private jif() {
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
                                    synchronized (jif.class) {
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
                return new jif();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"b", "c", "d", "e", "f", "g", jig.class});
        }
        return (byte) 1;
    }
}
