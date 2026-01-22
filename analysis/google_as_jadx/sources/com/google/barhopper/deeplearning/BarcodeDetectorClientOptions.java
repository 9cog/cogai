package com.google.barhopper.deeplearning;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class BarcodeDetectorClientOptions extends mnz implements mpl {
    public static final BarcodeDetectorClientOptions a;
    private static volatile mpr b;

    static {
        BarcodeDetectorClientOptions barcodeDetectorClientOptions = new BarcodeDetectorClientOptions();
        a = barcodeDetectorClientOptions;
        mnz.registerDefaultInstance(BarcodeDetectorClientOptions.class, barcodeDetectorClientOptions);
    }

    private BarcodeDetectorClientOptions() {
        mmy mmyVar = mmy.b;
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (BarcodeDetectorClientOptions.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new BarcodeDetectorClientOptions();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
