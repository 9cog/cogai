package defpackage;
/* compiled from: PG */
/* renamed from: myt  reason: default package */
/* loaded from: classes.dex */
public final class myt extends mnz implements mpl {
    public static final myt a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public moo d = mnz.emptyProtobufList();
    private boolean f;

    static {
        myt mytVar = new myt();
        a = mytVar;
        mnz.registerDefaultInstance(myt.class, mytVar);
    }

    private myt() {
    }

    public static /* synthetic */ void a(myt mytVar) {
        mytVar.b |= 1;
        mytVar.f = true;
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (myt.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new myt();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဇ\u0000\u0002ဈ\u0001\u0003\u001a", new Object[]{"b", "f", "c", "d"});
        }
        return (byte) 1;
    }
}
