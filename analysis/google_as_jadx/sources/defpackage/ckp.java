package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: ckp  reason: default package */
/* loaded from: classes.dex */
public abstract class ckp extends bjp implements ckq {
    public ckp() {
        super("com.google.android.apps.miphone.aiai.captions.downloadservice.ICaptionsDownloadServiceListener");
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 1:
                boolean f = bjq.f(parcel);
                bjq.b(parcel);
                f(f);
                break;
            case 2:
                String readString = parcel.readString();
                bjq.b(parcel);
                e(readString);
                break;
            case 3:
                String readString2 = parcel.readString();
                bjq.b(parcel);
                i(readString2);
                break;
            case 4:
                k();
                break;
            case Barcode.PRODUCT /* 5 */:
                l();
                break;
            case Barcode.SMS /* 6 */:
                bjq.b(parcel);
                h((Bundle) bjq.a(parcel, Bundle.CREATOR));
                break;
            case Barcode.TEXT /* 7 */:
                String readString3 = parcel.readString();
                bjq.b(parcel);
                g(readString3);
                break;
            case 8:
                boolean f2 = bjq.f(parcel);
                bjq.b(parcel);
                j(f2);
                break;
            case Barcode.WIFI /* 9 */:
                bjq.b(parcel);
                m((Bundle) bjq.a(parcel, Bundle.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
