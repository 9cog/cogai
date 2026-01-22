package defpackage;
/* compiled from: PG */
/* renamed from: fny  reason: default package */
/* loaded from: classes.dex */
public final class fny extends mnz implements mpl {
    public static final fny a;
    private static volatile mpr j;
    public int b;
    public int c;
    public foz d;
    public moo e = emptyProtobufList();
    public fov f;
    public int g;
    public int h;
    public foj i;

    static {
        fny fnyVar = new fny();
        a = fnyVar;
        mnz.registerDefaultInstance(fny.class, fnyVar);
    }

    private fny() {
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
                                    synchronized (fny.class) {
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
                return new fny();
            }
            return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003\u001b\u0004ဉ\u0002\u0005᠌\u0003\u0006င\u0004\u0007ဉ\u0005", new Object[]{"b", "c", fnx.i, "d", "e", fov.class, "f", "g", fnx.a, "h", "i"});
        }
        return (byte) 1;
    }
}
