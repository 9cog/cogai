package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mlu  reason: default package */
/* loaded from: classes.dex */
public final class mlu extends mnz implements mpl {
    public static final mlu a;
    private static volatile mpr i;
    public int b;
    public int c;
    public int f;
    public mlw g;
    private mma j;
    private mmc k;
    private mmb l;
    private mly m;
    private byte n = 2;
    public mmy d = mmy.b;
    public String e = "";
    public moo h = emptyProtobufList();

    static {
        mlu mluVar = new mlu();
        a = mluVar;
        mnz.registerDefaultInstance(mlu.class, mluVar);
    }

    private mlu() {
        emptyIntList();
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.n);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.n = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\n\u0000\u0001\u0001\u0013\n\u0000\u0001\t\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\u000fᐉ\u000b\u0013ဉ\u000e", new Object[]{"b", "c", mlv.b, "d", "e", "f", mlv.a, "j", "k", "l", "h", mlz.class, "m", "g"});
            case 3:
                return new mlu();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = i;
                if (mprVar == null) {
                    synchronized (mlu.class) {
                        mprVar = i;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            i = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
