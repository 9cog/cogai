package defpackage;
/* compiled from: PG */
/* renamed from: hvv  reason: default package */
/* loaded from: classes.dex */
public final class hvv extends mnz implements mpl {
    public static final hvv a;
    private static volatile mpr h;
    public int b;
    public mqg c;
    public boolean e;
    public hvx f;
    public mpf g = mpf.a;
    public moo d = emptyProtobufList();

    static {
        hvv hvvVar = new hvv();
        a = hvvVar;
        mnz.registerDefaultInstance(hvv.class, hvvVar);
    }

    private hvv() {
    }

    public final void a() {
        moo mooVar = this.d;
        if (!mooVar.c()) {
            this.d = mnz.mutableCopy(mooVar);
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (hvv.class) {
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
                return new hvv();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဇ\u0001\u0004ဉ\u0002\u00052", new Object[]{"b", "c", "d", hvn.class, "e", "f", "g", hvu.a});
        }
        return (byte) 1;
    }
}
