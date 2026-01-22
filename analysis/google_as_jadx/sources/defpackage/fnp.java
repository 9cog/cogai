package defpackage;
/* compiled from: PG */
/* renamed from: fnp  reason: default package */
/* loaded from: classes.dex */
public final class fnp extends mnz implements mpl {
    public static final fnp a;
    private static volatile mpr h;
    public int b;
    public int f;
    public moo c = emptyProtobufList();
    public moo d = emptyProtobufList();
    public String e = "";
    public moo g = emptyProtobufList();

    static {
        fnp fnpVar = new fnp();
        a = fnpVar;
        mnz.registerDefaultInstance(fnp.class, fnpVar);
    }

    private fnp() {
    }

    public final void a() {
        moo mooVar = this.c;
        if (!mooVar.c()) {
            this.c = mnz.mutableCopy(mooVar);
        }
    }

    public final void b() {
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
                                    synchronized (fnp.class) {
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
                return new fnp();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003ဈ\u0000\u0004င\u0001\u0005\u001b", new Object[]{"b", "c", fow.class, "d", fnt.class, "e", "f", "g", fns.class});
        }
        return (byte) 1;
    }
}
