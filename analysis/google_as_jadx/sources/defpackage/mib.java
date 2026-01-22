package defpackage;
/* compiled from: PG */
/* renamed from: mib  reason: default package */
/* loaded from: classes.dex */
public final class mib extends mnz implements mpl {
    public static final mib a;
    private static volatile mpr l;
    public int b;
    public int h;
    public int i;
    public float j;
    public moo c = mnz.emptyProtobufList();
    public moo d = emptyProtobufList();
    public String e = "";
    public String f = "";
    public moo g = mnz.emptyProtobufList();
    public moo k = emptyProtobufList();

    static {
        mib mibVar = new mib();
        a = mibVar;
        mnz.registerDefaultInstance(mib.class, mibVar);
    }

    private mib() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (mib.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new mib();
            }
            return newMessageInfo(a, "\u0004\t\u0000\u0001\u0001\n\t\u0000\u0004\u0000\u0001\u001a\u0003ဈ\u0000\u0004ဈ\u0001\u0005\u001a\u0006င\u0002\u0007င\u0003\b\u001b\tခ\u0004\n\u001b", new Object[]{"b", "c", "e", "f", "g", "h", "i", "d", mve.class, "j", "k", mva.class});
        }
        return (byte) 1;
    }
}
