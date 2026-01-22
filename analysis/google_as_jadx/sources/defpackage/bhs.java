package defpackage;
/* compiled from: PG */
/* renamed from: bhs  reason: default package */
/* loaded from: classes.dex */
public final class bhs extends mnz implements mpl {
    public static final bhs a;
    private static volatile mpr q;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f = "";
    public String g = "";
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;

    static {
        bhs bhsVar = new bhs();
        a = bhsVar;
        mnz.registerDefaultInstance(bhs.class, bhsVar);
    }

    private bhs() {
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
                                    synchronized (bhs.class) {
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
                return new bhs();
            }
            return newMessageInfo(a, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bင\n\fင\u000b\rင\f\u000eင\r", new Object[]{"b", "c", bgd.k, "d", mye.a, "e", gie.a, "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"});
        }
        return (byte) 1;
    }
}
