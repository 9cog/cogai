package defpackage;
/* compiled from: PG */
/* renamed from: bgi  reason: default package */
/* loaded from: classes.dex */
public final class bgi extends mnz implements mpl {
    public static final bgi a;
    private static volatile mpr r;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public bhr f;
    public bhr g;
    public bhr h;
    public bhr i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;

    static {
        bgi bgiVar = new bgi();
        a = bgiVar;
        mnz.registerDefaultInstance(bgi.class, bgiVar);
    }

    private bgi() {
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
                                mpr mprVar = r;
                                if (mprVar == null) {
                                    synchronized (bgi.class) {
                                        mprVar = r;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            r = mprVar;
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
                return new bgi();
            }
            mod modVar = fmq.f;
            return newMessageInfo(a, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bင\u0007\tင\b\n᠌\t\u000b᠌\n\f᠌\u000b\rင\f\u000eင\r\u000fင\u000e", new Object[]{"b", "c", "d", "e", modVar, "f", "g", "h", "i", "j", "k", "l", modVar, "m", modVar, "n", gif.a, "o", "p", "q"});
        }
        return (byte) 1;
    }
}
