package defpackage;
/* compiled from: PG */
/* renamed from: mwn  reason: default package */
/* loaded from: classes.dex */
public final class mwn extends mnz implements mpl {
    public static final mwn a;
    private static volatile mpr j;
    public int b;
    public mwj c;
    public mvt d;
    public mvx e;
    public mwo f;
    public moo g = emptyProtobufList();
    public mof h = emptyIntList();
    public mwk i;

    static {
        mwn mwnVar = new mwn();
        a = mwnVar;
        mnz.registerDefaultInstance(mwn.class, mwnVar);
    }

    private mwn() {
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
                                    synchronized (mwn.class) {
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
                return new mwn();
            }
            return newMessageInfo(a, "\u0004\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0007,\tဉ\u0004", new Object[]{"b", "c", "d", "e", "f", "g", mwt.class, "h", "i"});
        }
        return (byte) 1;
    }
}
