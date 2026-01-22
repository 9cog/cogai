package defpackage;
/* compiled from: PG */
/* renamed from: lxe  reason: default package */
/* loaded from: classes.dex */
public final class lxe extends mnz implements mpl {
    public static final lxe a;
    private static volatile mpr k;
    public int b;
    public moo c = emptyProtobufList();
    public moi d = emptyLongList();
    public moi e = emptyLongList();
    public moi f = emptyLongList();
    public moi g = emptyLongList();
    public long h;
    public long i;
    public int j;

    static {
        lxe lxeVar = new lxe();
        a = lxeVar;
        mnz.registerDefaultInstance(lxe.class, lxeVar);
    }

    private lxe() {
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
                                    synchronized (lxe.class) {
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
                return new lxe();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0005\u0000\u0001\u001b\u0002\u0015\u0003\u0015\u0004ဃ\u0000\u0005ဃ\u0001\u0006င\u0002\u0007&\b&", new Object[]{"b", "c", lwo.class, "d", "f", "h", "i", "j", "e", "g"});
        }
        return (byte) 1;
    }
}
