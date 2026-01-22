package defpackage;
/* compiled from: PG */
/* renamed from: bgh  reason: default package */
/* loaded from: classes.dex */
public final class bgh extends mnz implements mpl {
    public static final bgh a;
    private static volatile mpr q;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;

    static {
        bgh bghVar = new bgh();
        a = bghVar;
        mnz.registerDefaultInstance(bgh.class, bghVar);
    }

    private bgh() {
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
                                mpr mprVar = q;
                                if (mprVar == null) {
                                    synchronized (bgh.class) {
                                        mprVar = q;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            q = mprVar;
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
                return new bgh();
            }
            return newMessageInfo(a, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ခ\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\t᠌\b\nင\t\u000bင\n\f᠌\u000b\rဇ\f\u000eင\r", new Object[]{"b", "c", bgd.c, "d", "e", "f", "g", "h", bgd.a, "i", bgd.f, "j", bgd.e, "k", bgd.b, "l", "m", "n", bgd.d, "o", "p"});
        }
        return (byte) 1;
    }
}
