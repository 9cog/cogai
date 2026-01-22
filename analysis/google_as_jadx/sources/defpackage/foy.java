package defpackage;
/* compiled from: PG */
/* renamed from: foy  reason: default package */
/* loaded from: classes.dex */
public final class foy extends mnz implements mpl {
    public static final foy a;
    private static volatile mpr k;
    public int b;
    public boolean d;
    public fpi f;
    public fox g;
    public fpc h;
    public fph j;
    public String c = "";
    public moo e = emptyProtobufList();
    public String i = "";

    static {
        foy foyVar = new foy();
        a = foyVar;
        mnz.registerDefaultInstance(foy.class, foyVar);
    }

    private foy() {
    }

    public final void a() {
        moo mooVar = this.e;
        if (!mooVar.c()) {
            this.e = mnz.mutableCopy(mooVar);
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
                                    synchronized (foy.class) {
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
                return new foy();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003\u001b\u0004ဉ\u0002\u0005ဉ\u0003\u0006ဉ\u0004\u0007ဈ\u0005\bဉ\u0006", new Object[]{"b", "c", "d", "e", foz.class, "f", "g", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
