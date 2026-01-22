package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: khb  reason: default package */
/* loaded from: classes.dex */
public final class khb extends mnz implements mpl {
    public static final khb a;
    public static final mnx b;
    private static volatile mpr d;
    public kgz c;
    private int e;
    private byte f = 2;

    static {
        khb khbVar = new khb();
        a = khbVar;
        mnz.registerDefaultInstance(khb.class, khbVar);
        b = mnz.newSingularGeneratedExtension(kgv.a, khbVar, khbVar, null, 242746843, mqr.MESSAGE, khb.class);
    }

    private khb() {
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.f);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.f = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0000", new Object[]{"e", "c"});
            case 3:
                return new khb();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = d;
                if (mprVar == null) {
                    synchronized (khb.class) {
                        mprVar = d;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            d = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
