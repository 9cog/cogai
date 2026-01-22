package q3;

import android.os.IBinder;
import android.os.IInterface;
/* loaded from: classes.dex */
public abstract class ij extends t implements jj {
    public static jj g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return queryLocalInterface instanceof jj ? (jj) queryLocalInterface : new hj(iBinder);
    }
}
