package defpackage;
/* compiled from: PG */
/* renamed from: fnt  reason: default package */
/* loaded from: classes.dex */
public final class fnt extends mnz implements mpl {
    public static final fnt a;
    private static volatile mpr j;
    public int b;
    public boolean e;
    public int f;
    public int h;
    public int i;
    public mof c = emptyIntList();
    public String d = "";
    public String g = "";

    static {
        fnt fntVar = new fnt();
        a = fntVar;
        mnz.registerDefaultInstance(fnt.class, fntVar);
    }

    private fnt() {
    }

    public final void a() {
        mof mofVar = this.c;
        if (!mofVar.c()) {
            this.c = mnz.mutableCopy(mofVar);
        }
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (fnt.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new fnt();
            }
            return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u0016\u0002ဈ\u0000\u0003ဇ\u0001\u0004င\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007င\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h", fpb.e, "i"});
        }
        return (byte) 1;
    }
}
