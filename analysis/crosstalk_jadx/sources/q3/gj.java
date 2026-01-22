package q3;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class gj extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public gj(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    public final List G1(k3.a aVar, qj qjVar) {
        Parcel g10 = g();
        o0.b(g10, aVar);
        o0.a(g10, qjVar);
        Parcel j10 = j(3, g10);
        ArrayList createTypedArrayList = j10.createTypedArrayList(wi.CREATOR);
        j10.recycle();
        return createTypedArrayList;
    }

    public final void b() {
        l(1, g());
    }

    public final void e() {
        l(2, g());
    }
}
