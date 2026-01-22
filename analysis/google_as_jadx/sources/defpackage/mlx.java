package defpackage;
/* compiled from: PG */
/* renamed from: mlx  reason: default package */
/* loaded from: classes.dex */
public final class mlx extends mnz implements mpl {
    public static final mlx a;
    private static volatile mpr l;
    public int b;
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";

    static {
        mlx mlxVar = new mlx();
        a = mlxVar;
        mnz.registerDefaultInstance(mlx.class, mlxVar);
    }

    private mlx() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (mlx.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new mlx();
            }
            return newMessageInfo(a, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k"});
        }
        return (byte) 1;
    }
}
