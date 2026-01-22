package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: myz  reason: default package */
/* loaded from: classes.dex */
public final class myz extends mnv implements mpl {
    public static final myz a;
    private static volatile mpr u;
    public int b;
    public int c;
    public nao d;
    public String f;
    public boolean g;
    public boolean h;
    public boolean j;
    public int k;
    public myt l;
    public myx m;
    public int n;
    public boolean o;
    public myq p;
    public String q;
    public boolean r;
    public boolean s;
    public boolean t;
    private boolean v;
    private byte w = 2;
    public boolean e = true;

    static {
        myz myzVar = new myz();
        a = myzVar;
        mnz.registerDefaultInstance(myz.class, myzVar);
    }

    private myz() {
        emptyFloatList();
        emptyFloatList();
        this.f = "";
        this.j = true;
        this.q = "";
    }

    public static /* synthetic */ void a(myz myzVar) {
        myzVar.b |= 67108864;
        myzVar.v = true;
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.w);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.w = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0011\u0000\u0002\nϧ\u0011\u0000\u0000\u0001\nဇ\t\rဈ\u0010\u000fဇ\u0012\u0010ဇ\u0013\u0011ဇ\u0014\u0012᠌\u0016\u0013ဉ\u0017\u0014ဇ\u001a\u0016ᐉ \u0017ဉ\b\u0018ဈ!\u0019ဇ\"\u001aဇ\u001c\u001bဉ\u0018\u001f᠌\u001b/ဇ(ϧဇ+", new Object[]{"b", "c", "e", "f", "g", "h", "j", "k", mxt.a, "l", "v", "p", "d", "q", "r", "o", "m", "n", myp.e, "s", "t"});
            case 3:
                return new myz();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = u;
                if (mprVar == null) {
                    synchronized (myz.class) {
                        mprVar = u;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            u = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
