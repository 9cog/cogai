package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: nbo  reason: default package */
/* loaded from: classes.dex */
public final class nbo extends mnv implements mpl {
    public static final nbo a;
    private static volatile mpr h;
    public int b;
    public nbl d;
    public mxl f;
    public boolean g;
    private byte j = 2;
    public moo c = emptyProtobufList();
    public moo e = mnz.emptyProtobufList();

    static {
        nbo nboVar = new nbo();
        a = nboVar;
        mnz.registerDefaultInstance(nbo.class, nboVar);
    }

    private nbo() {
    }

    public final void a() {
        moo mooVar = this.c;
        if (!mooVar.c()) {
            this.c = mnz.mutableCopy(mooVar);
        }
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.j);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.j = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0002\u0000\u0001\u001b\u0002ဉ\u0000\u0004\u001a\u0005ဉ\u0002\u0007ဇ\u0004", new Object[]{"b", "c", nbi.class, "d", "e", "f", "g"});
            case 3:
                return new nbo();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = h;
                if (mprVar == null) {
                    synchronized (nbo.class) {
                        mprVar = h;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            h = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
