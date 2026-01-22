package defpackage;
/* compiled from: PG */
/* renamed from: fpe  reason: default package */
/* loaded from: classes.dex */
public final class fpe extends mnz implements mpl {
    public static final fpe a;
    private static volatile mpr k;
    public int b;
    public moo c = emptyProtobufList();
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public int i;
    public int j;

    static {
        fpe fpeVar = new fpe();
        a = fpeVar;
        mnz.registerDefaultInstance(fpe.class, fpeVar);
    }

    private fpe() {
    }

    public final void a() {
        moo mooVar = this.c;
        if (!mooVar.c()) {
            this.c = mnz.mutableCopy(mooVar);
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
                                mpr mprVar = k;
                                if (mprVar == null) {
                                    synchronized (fpe.class) {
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
                return new fpe();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007င\u0005\b᠌\u0006", new Object[]{"b", "c", fpf.class, "d", "e", "f", "g", "h", "i", "j", fpb.d});
        }
        return (byte) 1;
    }
}
