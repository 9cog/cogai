package defpackage;
/* compiled from: PG */
/* renamed from: kgi  reason: default package */
/* loaded from: classes.dex */
public final class kgi extends mnz implements mpl {
    public static final kgi a;
    private static volatile mpr h;
    public int b;
    public String c = "";
    public String d = "";
    public boolean e;
    public int f;
    public kgh g;
    private mlg i;

    static {
        kgi kgiVar = new kgi();
        a = kgiVar;
        mnz.registerDefaultInstance(kgi.class, kgiVar);
    }

    private kgi() {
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
                                    synchronized (kgi.class) {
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
                return new kgi();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0017\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\bင\u0016\nဇ\u000b\u0015ဉ\u0018\u0017ဉ\u0003", new Object[]{"b", "c", "d", "f", "e", "g", "i"});
        }
        return (byte) 1;
    }
}
