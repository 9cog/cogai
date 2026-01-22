package defpackage;
/* compiled from: PG */
/* renamed from: mfp  reason: default package */
/* loaded from: classes.dex */
public final class mfp extends mnz implements mpl {
    public static final mfp a;
    private static volatile mpr x;
    public int b;
    public int e;
    public int f;
    public int g;
    public boolean j;
    public boolean k;
    public mfr l;
    public boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public mfi t;
    public int u;
    public boolean v;
    public boolean w;
    private boolean y;
    public moo c = emptyProtobufList();
    public String d = "";
    public moo h = emptyProtobufList();
    public String i = "";
    public String m = "";
    public String o = "";
    public moo s = mnz.emptyProtobufList();

    static {
        mfp mfpVar = new mfp();
        a = mfpVar;
        mnz.registerDefaultInstance(mfp.class, mfpVar);
    }

    private mfp() {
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
                                    synchronized (mfp.class) {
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
                return new mfp();
            }
            return newMessageInfo(a, "\u0004\u0016\u0000\u0001\u0002\u001d\u0016\u0000\u0003\u0000\u0002\u001b\u0003ဈ\u0000\u0004င\u0002\u0005င\u0003\u0006\u001b\u0007ဈ\u0005\bဇ\u0006\tဇ\u0007\nဇ\b\u000bဈ\n\fဇ\u000b\rဈ\f\u000fဇ\u000f\u0010ဇ\u0010\u0011\u001a\u0012ဉ\u0011\u0016င\u0013\u0017ဇ\u0014\u0019ဉ\t\u001bင\u0004\u001cဇ\u000e\u001dဇ\u0015", new Object[]{"b", "c", mfc.class, "d", "e", "f", "h", mfg.class, "i", "j", "k", "y", "m", "n", "o", "q", "r", "s", "t", "u", "v", "l", "g", "p", "w"});
        }
        return (byte) 1;
    }
}
