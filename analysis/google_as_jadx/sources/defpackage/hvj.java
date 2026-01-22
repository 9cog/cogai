package defpackage;
/* compiled from: PG */
/* renamed from: hvj  reason: default package */
/* loaded from: classes.dex */
public final class hvj extends mnz implements mpl {
    public static final hvj a;
    private static volatile mpr x;
    public int b;
    public hvi c;
    public int f;
    public mmm g;
    public mmm h;
    public mmm i;
    public int j;
    public long k;
    public long l;
    public hvl m;
    public boolean n;
    public int p;
    public int r;
    public long s;
    public osm v;
    public String d = "";
    public String e = "";
    public moo o = emptyProtobufList();
    public moo q = emptyProtobufList();
    public String t = "";
    public moo u = mnz.emptyProtobufList();
    public String w = "";

    static {
        hvj hvjVar = new hvj();
        a = hvjVar;
        mnz.registerDefaultInstance(hvj.class, hvjVar);
    }

    private hvj() {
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
                                mpr mprVar = x;
                                if (mprVar == null) {
                                    synchronized (hvj.class) {
                                        mprVar = x;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            x = mprVar;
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
                return new hvj();
            }
            return newMessageInfo(a, "\u0001\u0015\u0000\u0001\u0001年皤\u0015\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003ဂ\t\u0006ဈ\u0002\nင\u0003\u000bဂ\n\f᠌\b\rဉ\u000b\u000eဇ\f\u0010င\r\u0011\u001b\u0013᠌\u000e\u0014ဉ\u0004\u0017ဂ\u000f\u0019\u001a\u001aဈ\u0010\u001bဉ\u0005\u001cဉ\u0011\u001dဉ\u0006Ϩဈ\u0013年皤ဉ\u0000", new Object[]{"b", "d", "o", hvh.class, "k", "e", "f", "l", "j", hvg.d, "m", "n", "p", "q", hvm.class, "r", ihd.a, "g", "s", "u", "t", "h", "v", "i", "w", "c"});
        }
        return (byte) 1;
    }
}
