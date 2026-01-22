package defpackage;
/* compiled from: PG */
/* renamed from: bib  reason: default package */
/* loaded from: classes.dex */
public final class bib extends mnz implements mpl {
    public static final bib a;
    private static volatile mpr h;
    public int b;
    public int c;
    public int d;
    public String e = "";
    public int f;
    public int g;

    static {
        bib bibVar = new bib();
        a = bibVar;
        mnz.registerDefaultInstance(bib.class, bibVar);
    }

    private bib() {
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
                                    synchronized (bib.class) {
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
                return new bib();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004᠌\u0003\u0005᠌\u0004", new Object[]{"b", "c", mru.g, "d", mru.j, "e", "f", mru.n, "g", mru.f});
        }
        return (byte) 1;
    }
}
