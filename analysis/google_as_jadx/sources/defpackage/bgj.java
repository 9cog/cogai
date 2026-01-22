package defpackage;
/* compiled from: PG */
/* renamed from: bgj  reason: default package */
/* loaded from: classes.dex */
public final class bgj extends mnz implements mpl {
    private static volatile mpr C;
    public static final bgj a;
    public boolean A;
    public float B;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public int j;
    public int k;
    public int l;
    public float m;
    public float n;
    public int o;
    public boolean p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        bgj bgjVar = new bgj();
        a = bgjVar;
        mnz.registerDefaultInstance(bgj.class, bgjVar);
    }

    private bgj() {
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
                                mpr mprVar = C;
                                if (mprVar == null) {
                                    synchronized (bgj.class) {
                                        mprVar = C;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            C = mprVar;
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
                return new bgj();
            }
            return newMessageInfo(a, "\u0001\u001a\u0000\u0001\u0001\u001a\u001a\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဂ\u0006\bင\u0007\tင\b\nင\t\u000bခ\n\fခ\u000b\rင\f\u000eဇ\r\u000fခ\u000e\u0010ခ\u000f\u0011ခ\u0010\u0012ခ\u0011\u0013င\u0012\u0014င\u0013\u0015င\u0014\u0016ဇ\u0015\u0017ဇ\u0016\u0018ဇ\u0017\u0019ဇ\u0018\u001aခ\u0019", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B"});
        }
        return (byte) 1;
    }
}
