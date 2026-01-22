package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import java.util.List;
import k3.a;
/* loaded from: classes.dex */
public abstract class m0 extends b0 implements n0 {
    public m0() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b0
    protected final boolean g(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            a();
        } else if (i10 != 2) {
            if (i10 != 3) {
                return false;
            }
            c1.b(parcel);
            List j02 = j0(a.AbstractBinderC0158a.j(parcel.readStrongBinder()), (w0) c1.a(parcel, w0.CREATOR));
            parcel2.writeNoException();
            parcel2.writeTypedList(j02);
            return true;
        } else {
            c();
        }
        parcel2.writeNoException();
        return true;
    }
}
