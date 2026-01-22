package defpackage;
/* compiled from: PG */
/* renamed from: nbe  reason: default package */
/* loaded from: classes.dex */
public final class nbe extends mnz implements mpl {
    public static final nbe a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        nbe nbeVar = new nbe();
        a = nbeVar;
        mnz.registerDefaultInstance(nbe.class, nbeVar);
    }

    private nbe() {
    }

    public final void a() {
        moo mooVar = this.b;
        if (!mooVar.c()) {
            this.b = mnz.mutableCopy(mooVar);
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (nbe.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new nbe();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001c", new Object[]{"b"});
        }
        return (byte) 1;
    }
}
