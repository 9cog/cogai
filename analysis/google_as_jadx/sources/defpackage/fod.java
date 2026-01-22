package defpackage;
/* compiled from: PG */
/* renamed from: fod  reason: default package */
/* loaded from: classes.dex */
public final class fod extends mnz implements mpl {
    public static final fod a;
    private static volatile mpr k;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public String g = "";
    public String h = "";
    public String i = "";
    public moo j = mnz.emptyProtobufList();

    static {
        fod fodVar = new fod();
        a = fodVar;
        mnz.registerDefaultInstance(fod.class, fodVar);
    }

    private fod() {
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
                                mpr mprVar = k;
                                if (mprVar == null) {
                                    synchronized (fod.class) {
                                        mprVar = k;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            k = mprVar;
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
                return new fod();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\u000e\b\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u000bဈ\u0004\fဈ\u0005\rဈ\u0006\u000e\u001a", new Object[]{"b", "c", fnx.e, "d", "e", "f", "g", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
