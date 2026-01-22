package defpackage;
/* compiled from: PG */
/* renamed from: mvj  reason: default package */
/* loaded from: classes.dex */
public final class mvj extends mnz implements mpl {
    public static final mvj a;
    private static volatile mpr h;
    public int b;
    public mxc c;
    public mwn d;
    public String e = "";
    public moo f = mnz.emptyProtobufList();
    public String g = "";

    static {
        mvj mvjVar = new mvj();
        a = mvjVar;
        mnz.registerDefaultInstance(mvj.class, mvjVar);
    }

    private mvj() {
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
                                    synchronized (mvj.class) {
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
                return new mvj();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004Ț\u0005Ȉ", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
