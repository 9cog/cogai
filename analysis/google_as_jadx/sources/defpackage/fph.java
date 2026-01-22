package defpackage;
/* compiled from: PG */
/* renamed from: fph  reason: default package */
/* loaded from: classes.dex */
public final class fph extends mnz implements mpl {
    public static final fph a;
    private static volatile mpr f;
    public int b;
    public int c;
    public String d = "";
    public moo e = emptyProtobufList();

    static {
        fph fphVar = new fph();
        a = fphVar;
        mnz.registerDefaultInstance(fph.class, fphVar);
    }

    private fph() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (fph.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new fph();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"b", "c", fpb.a, "d", "e", fpd.class});
        }
        return (byte) 1;
    }
}
