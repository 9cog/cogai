package q3;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class k extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final uh[] G1(k3.a aVar, o oVar) {
        Parcel g10 = g();
        o0.b(g10, aVar);
        o0.a(g10, oVar);
        Parcel j10 = j(1, g10);
        uh[] uhVarArr = (uh[]) j10.createTypedArray(uh.CREATOR);
        j10.recycle();
        return uhVarArr;
    }

    public final uh[] H1(k3.a aVar, o oVar) {
        Parcel g10 = g();
        o0.b(g10, aVar);
        o0.a(g10, oVar);
        Parcel j10 = j(2, g10);
        uh[] uhVarArr = (uh[]) j10.createTypedArray(uh.CREATOR);
        j10.recycle();
        return uhVarArr;
    }

    public final void c() {
        l(3, g());
    }
}
