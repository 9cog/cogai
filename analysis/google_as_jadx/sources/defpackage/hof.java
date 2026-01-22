package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hof  reason: default package */
/* loaded from: classes.dex */
public final class hof extends bjp implements IInterface {
    private final ico a;

    public hof(ico icoVar) {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
        this.a = icoVar;
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case 2:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case 3:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case 4:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnj) bjq.a(parcel, hnj.CREATOR), this.a);
                return true;
            case Barcode.PRODUCT /* 5 */:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case Barcode.SMS /* 6 */:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnn) bjq.a(parcel, hnn.CREATOR), this.a);
                return true;
            case Barcode.TEXT /* 7 */:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnl) bjq.a(parcel, hnl.CREATOR), this.a);
                return true;
            case 8:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case Barcode.WIFI /* 9 */:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnq) bjq.a(parcel, hnq.CREATOR), this.a);
                return true;
            case Barcode.GEO /* 10 */:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnj) bjq.a(parcel, hnj.CREATOR), this.a);
                return true;
            case Barcode.CALENDAR_EVENT /* 11 */:
                parcel.readLong();
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), null, this.a);
                return true;
            case Barcode.DRIVER_LICENSE /* 12 */:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case Barcode.BOARDING_PASS /* 13 */:
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), (hnu) bjq.a(parcel, hnu.CREATOR), this.a);
                return true;
            case 14:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case 15:
                bjq.b(parcel);
                grx.r((Status) bjq.a(parcel, Status.CREATOR), this.a);
                return true;
            case 16:
                long readLong = parcel.readLong();
                bjq.b(parcel);
                grx.s((Status) bjq.a(parcel, Status.CREATOR), Long.valueOf(readLong), this.a);
                return true;
            default:
                return false;
        }
    }

    public hof() {
        super("com.google.android.gms.phenotype.internal.IPhenotypeCallbacks");
    }
}
