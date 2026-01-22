package defpackage;
/* compiled from: PG */
/* renamed from: jcf  reason: default package */
/* loaded from: classes.dex */
public final class jcf extends mnz implements mpl {
    public static final jcf a;
    private static volatile mpr h;
    public int b;
    public jcn c;
    public moo d = mnz.emptyProtobufList();
    public int e;
    public long f;
    public String g;

    static {
        jcf jcfVar = new jcf();
        a = jcfVar;
        mnz.registerDefaultInstance(jcf.class, jcfVar);
    }

    private jcf() {
        mnz.emptyProtobufList();
        this.g = "";
    }

    public final void a() {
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
                                    synchronized (jcf.class) {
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
                return new jcf();
            }
            return newMessageInfo(a, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002Ț\u0003ဌ\u0001\u0004ဃ\u0002\u0006ለ\u0003", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
