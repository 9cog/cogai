package defpackage;
/* compiled from: PG */
/* renamed from: fow  reason: default package */
/* loaded from: classes.dex */
public final class fow extends mnz implements mpl {
    public static final fow a;
    private static volatile mpr k;
    public int b;
    public fpg c;
    public int e;
    public int f;
    public int h;
    public int i;
    public int j;
    public String d = "";
    public String g = "";

    static {
        fow fowVar = new fow();
        a = fowVar;
        mnz.registerDefaultInstance(fow.class, fowVar);
    }

    private fow() {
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
                                mpr mprVar = k;
                                if (mprVar == null) {
                                    synchronized (fow.class) {
                                        mprVar = k;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            k = mprVar;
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
                return new fow();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003᠌\u0002\u0004င\u0003\u0005ဈ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007", new Object[]{"b", "c", "d", "e", fpb.b, "f", "g", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
