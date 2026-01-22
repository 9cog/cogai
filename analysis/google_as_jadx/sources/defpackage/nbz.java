package defpackage;
/* compiled from: PG */
/* renamed from: nbz  reason: default package */
/* loaded from: classes.dex */
public final class nbz extends mnz implements mpl {
    public static final nbz a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        nbz nbzVar = new nbz();
        a = nbzVar;
        mnz.registerDefaultInstance(nbz.class, nbzVar);
    }

    private nbz() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (nbz.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new nbz();
            }
            return newMessageInfo(a, "\u0004\t\u0001\u0000\u0002\n\t\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000", new Object[]{"c", "b", nbv.class, nbt.class, nbw.class, nbu.class, nbr.class, nby.class, nbs.class, nbp.class, nbx.class});
        }
        return (byte) 1;
    }
}
