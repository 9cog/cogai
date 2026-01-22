package defpackage;
/* compiled from: PG */
/* renamed from: myx  reason: default package */
/* loaded from: classes.dex */
public final class myx extends mnz implements mpl {
    public static final myx a;
    private static volatile mpr l;
    public int b;
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public mpf c = mpf.a;
    private mpf m = mpf.a;

    static {
        myx myxVar = new myx();
        a = myxVar;
        mnz.registerDefaultInstance(myx.class, myxVar);
    }

    private myx() {
    }

    public final mpf a() {
        mpf mpfVar = this.c;
        if (!mpfVar.b) {
            this.c = mpfVar.a();
        }
        return this.c;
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
                                    synchronized (myx.class) {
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
                return new myx();
            }
            return newMessageInfo(a, "\u0001\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u00012\u0002ဇ\u0000\u0003᠌\u0002\u0004င\u0003\u0005င\u0004\u00062\u0007᠌\u0005\bဇ\u0006\tဇ\u0007\nဇ\u0001", new Object[]{"b", "c", myw.a, "d", "f", myp.c, "g", "h", "m", myv.a, "i", myp.d, "j", "k", "e"});
        }
        return (byte) 1;
    }
}
