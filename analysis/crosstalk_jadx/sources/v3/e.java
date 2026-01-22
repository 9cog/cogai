package v3;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public abstract class e extends m3.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // m3.b
    protected final boolean G1(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                y2.a aVar = (y2.a) m3.c.a(parcel, y2.a.CREATOR);
                b bVar = (b) m3.c.a(parcel, b.CREATOR);
                m3.c.b(parcel);
                break;
            case 4:
            case 6:
                Status status = (Status) m3.c.a(parcel, Status.CREATOR);
                m3.c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 7:
                Status status2 = (Status) m3.c.a(parcel, Status.CREATOR);
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) m3.c.a(parcel, GoogleSignInAccount.CREATOR);
                m3.c.b(parcel);
                break;
            case 8:
                m3.c.b(parcel);
                p((l) m3.c.a(parcel, l.CREATOR));
                break;
            case 9:
                h hVar = (h) m3.c.a(parcel, h.CREATOR);
                m3.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
