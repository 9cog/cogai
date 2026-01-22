package q3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class hj extends a implements jj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public hj(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // q3.jj
    public final gj q1(k3.a aVar, yi yiVar) {
        gj gjVar;
        Parcel g10 = g();
        o0.b(g10, aVar);
        o0.a(g10, yiVar);
        Parcel j10 = j(1, g10);
        IBinder readStrongBinder = j10.readStrongBinder();
        if (readStrongBinder == null) {
            gjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            gjVar = queryLocalInterface instanceof gj ? (gj) queryLocalInterface : new gj(readStrongBinder);
        }
        j10.recycle();
        return gjVar;
    }
}
