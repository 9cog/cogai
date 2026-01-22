package defpackage;
/* compiled from: PG */
/* renamed from: fnq  reason: default package */
/* loaded from: classes.dex */
public final class fnq extends mnz implements mpl {
    public static final fnq a;
    private static volatile mpr k;
    public int b;
    public long d;
    public fpi f;
    public fox g;
    public fph i;
    public String c = "";
    public moo e = emptyProtobufList();
    public String h = "";
    public String j = "";

    static {
        fnq fnqVar = new fnq();
        a = fnqVar;
        mnz.registerDefaultInstance(fnq.class, fnqVar);
    }

    private fnq() {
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
                                    synchronized (fnq.class) {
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
                return new fnq();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဂ\u0001\u0006ဈ\u0004\u0007ဉ\u0005\bဈ\u0006", new Object[]{"b", "c", "e", fnp.class, "f", "g", "d", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
