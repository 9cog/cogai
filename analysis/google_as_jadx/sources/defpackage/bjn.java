package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: bjn  reason: default package */
/* loaded from: classes.dex */
public final class bjn extends mnz implements mpl {
    public static final bjn a;
    private static volatile mpr e;
    public int b;
    public int c;
    public bjl d;
    private lwm f;
    private byte g = 2;

    static {
        bjn bjnVar = new bjn();
        a = bjnVar;
        mnz.registerDefaultInstance(bjn.class, bjnVar);
    }

    private bjn() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.g);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.g = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0000\u0001\u0001᠌\u0000\u0003ဉ\u0003\u0006ᐉ\u0002", new Object[]{"b", "c", bjm.a, "d", "f"});
            case 3:
                return new bjn();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = e;
                if (mprVar == null) {
                    synchronized (bjn.class) {
                        mprVar = e;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            e = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
