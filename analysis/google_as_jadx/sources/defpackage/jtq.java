package defpackage;
/* compiled from: PG */
/* renamed from: jtq  reason: default package */
/* loaded from: classes.dex */
public final class jtq extends mnz implements mpl {
    public static final jtq a;
    private static volatile mpr g;
    public int b;
    public moo c = mnz.emptyProtobufList();
    public long d;
    public int e;
    public jsy f;

    static {
        jtq jtqVar = new jtq();
        a = jtqVar;
        mnz.registerDefaultInstance(jtq.class, jtqVar);
    }

    private jtq() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (jtq.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new jtq();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"b", "c", "d", "e", jtp.a, "f"});
        }
        return (byte) 1;
    }
}
