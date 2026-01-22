package defpackage;
/* compiled from: PG */
/* renamed from: gbc  reason: default package */
/* loaded from: classes.dex */
public final class gbc extends mnz implements mpl {
    public static final gbc a;
    private static volatile mpr j;
    public int b;
    public boolean f;
    public int g;
    public boolean h;
    public moo c = emptyProtobufList();
    public moo d = emptyProtobufList();
    public moo e = mnz.emptyProtobufList();
    public moo i = mnz.emptyProtobufList();

    static {
        gbc gbcVar = new gbc();
        a = gbcVar;
        mnz.registerDefaultInstance(gbc.class, gbcVar);
    }

    private gbc() {
    }

    public final void a() {
        moo mooVar = this.d;
        if (!mooVar.c()) {
            this.d = mnz.mutableCopy(mooVar);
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (gbc.class) {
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
                return new gbc();
            }
            return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0004\u0000\u0002\u001b\u0003\u001b\u0004\u001a\u0005ဇ\u0001\u0006᠌\u0002\u0007ဇ\u0003\b\u001a", new Object[]{"b", "c", gay.class, "d", gay.class, "e", "f", "g", gbd.a, "h", "i"});
        }
        return (byte) 1;
    }
}
