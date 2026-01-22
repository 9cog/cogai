package defpackage;
/* compiled from: PG */
/* renamed from: foz  reason: default package */
/* loaded from: classes.dex */
public final class foz extends mnz implements mpl {
    public static final foz a;
    private static volatile mpr v;
    public int b;
    public float j;
    public int k;
    public int l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int s;
    public boolean t;
    public String c = "";
    public moo d = emptyProtobufList();
    public moo e = emptyProtobufList();
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String r = "";
    public moo u = mnz.emptyProtobufList();

    static {
        foz fozVar = new foz();
        a = fozVar;
        mnz.registerDefaultInstance(foz.class, fozVar);
    }

    private foz() {
    }

    public final void a() {
        moo mooVar = this.d;
        if (!mooVar.c()) {
            this.d = mnz.mutableCopy(mooVar);
        }
    }

    public final void b() {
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
                                mpr mprVar = v;
                                if (mprVar == null) {
                                    synchronized (foz.class) {
                                        mprVar = v;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            v = mprVar;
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
                return new foz();
            }
            return newMessageInfo(a, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0003\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဈ\u0001\u0005ဈ\u0002\u0006ဈ\u0003\u0007ဈ\u0004\bခ\u0005\tင\u0006\nင\u0007\u000bဇ\b\fင\t\rင\n\u000eင\u000b\u000fင\f\u0010ဈ\r\u0011᠌\u000e\u0012ဇ\u000f\u0013\u001a", new Object[]{"b", "c", "d", fov.class, "e", fpa.class, "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", fpb.e, "t", "u"});
        }
        return (byte) 1;
    }
}
