package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hon  reason: default package */
/* loaded from: classes.dex */
public class hon extends bjp implements IInterface {
    public hon() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // defpackage.bjp
    protected final boolean x(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                his hisVar = (his) bjq.a(parcel, his.CREATOR);
                hol holVar = (hol) bjq.a(parcel, hol.CREATOR);
                bjq.b(parcel);
                break;
            case 4:
                Status status = (Status) bjq.a(parcel, Status.CREATOR);
                bjq.b(parcel);
                break;
            case Barcode.PRODUCT /* 5 */:
            default:
                return false;
            case Barcode.SMS /* 6 */:
                Status status2 = (Status) bjq.a(parcel, Status.CREATOR);
                bjq.b(parcel);
                break;
            case Barcode.TEXT /* 7 */:
                Status status3 = (Status) bjq.a(parcel, Status.CREATOR);
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) bjq.a(parcel, GoogleSignInAccount.CREATOR);
                bjq.b(parcel);
                break;
            case 8:
                bjq.b(parcel);
                c((hou) bjq.a(parcel, hou.CREATOR));
                break;
            case Barcode.WIFI /* 9 */:
                hop hopVar = (hop) bjq.a(parcel, hop.CREATOR);
                bjq.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }

    public void c(hou houVar) {
    }
}
