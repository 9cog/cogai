package defpackage;
/* compiled from: PG */
/* renamed from: fop  reason: default package */
/* loaded from: classes.dex */
public final class fop extends mnz implements mpl {
    public static final fop a;
    private static volatile mpr z;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public int j;
    public int k;
    public float l;
    public float m;
    public float n;
    public int o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public fpg v;
    public float w;
    public float x;
    public long y;

    static {
        fop fopVar = new fop();
        a = fopVar;
        mnz.registerDefaultInstance(fop.class, fopVar);
    }

    private fop() {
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
                                mpr mprVar = z;
                                if (mprVar == null) {
                                    synchronized (fop.class) {
                                        mprVar = z;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            z = mprVar;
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
                return new fop();
            }
            return newMessageInfo(a, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဂ\u0006\bင\u0007\tင\b\nခ\t\u000bခ\n\fခ\u000b\rင\f\u000eခ\r\u000fခ\u000e\u0010ခ\u000f\u0011ခ\u0010\u0012ခ\u0011\u0013ခ\u0012\u0014ဉ\u0013\u0015ခ\u0014\u0016ခ\u0015\u0017ဂ\u0016", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y"});
        }
        return (byte) 1;
    }
}
