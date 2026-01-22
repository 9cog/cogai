package defpackage;
/* compiled from: PG */
/* renamed from: fpa  reason: default package */
/* loaded from: classes.dex */
public final class fpa extends mnz implements mpl {
    public static final fpa a;
    private static volatile mpr f;
    public int b;
    public moo c = emptyProtobufList();
    public String d = "";
    public mof e = emptyIntList();

    static {
        fpa fpaVar = new fpa();
        a = fpaVar;
        mnz.registerDefaultInstance(fpa.class, fpaVar);
    }

    private fpa() {
    }

    public final void a() {
        mof mofVar = this.e;
        if (!mofVar.c()) {
            this.e = mnz.mutableCopy(mofVar);
        }
    }

    public final void b() {
        moo mooVar = this.c;
        if (!mooVar.c()) {
            this.c = mnz.mutableCopy(mooVar);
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
                                    synchronized (fpa.class) {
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
                return new fpa();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002ဈ\u0000\u0003\u0016", new Object[]{"b", "c", fow.class, "d", "e"});
        }
        return (byte) 1;
    }
}
