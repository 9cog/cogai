package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: his  reason: default package */
/* loaded from: classes.dex */
public final class his extends hmw {
    final int b;
    public final int c;
    public final PendingIntent d;
    public final String e;
    public static final his a = new his(0);
    public static final Parcelable.Creator CREATOR = new hit();

    public his(int i, int i2, PendingIntent pendingIntent, String str) {
        this.b = i;
        this.c = i2;
        this.d = pendingIntent;
        this.e = str;
    }

    public final boolean a() {
        if (this.c != 0 && this.d != null) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof his)) {
            return false;
        }
        his hisVar = (his) obj;
        if (this.c == hisVar.c && a.m(this.d, hisVar.d) && a.m(this.e, hisVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.c), this.d, this.e});
    }

    public final String toString() {
        String str;
        ArrayList arrayList = new ArrayList();
        int i = this.c;
        if (i != 99) {
            if (i != 1500) {
                switch (i) {
                    case -1:
                        str = "UNKNOWN";
                        break;
                    case 0:
                        str = "SUCCESS";
                        break;
                    case 1:
                        str = "SERVICE_MISSING";
                        break;
                    case 2:
                        str = "SERVICE_VERSION_UPDATE_REQUIRED";
                        break;
                    case 3:
                        str = "SERVICE_DISABLED";
                        break;
                    case 4:
                        str = "SIGN_IN_REQUIRED";
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        str = "INVALID_ACCOUNT";
                        break;
                    case Barcode.SMS /* 6 */:
                        str = "RESOLUTION_REQUIRED";
                        break;
                    case Barcode.TEXT /* 7 */:
                        str = "NETWORK_ERROR";
                        break;
                    case 8:
                        str = "INTERNAL_ERROR";
                        break;
                    case Barcode.WIFI /* 9 */:
                        str = "SERVICE_INVALID";
                        break;
                    case Barcode.GEO /* 10 */:
                        str = "DEVELOPER_ERROR";
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        str = "LICENSE_CHECK_FAILED";
                        break;
                    default:
                        switch (i) {
                            case Barcode.BOARDING_PASS /* 13 */:
                                str = "CANCELED";
                                break;
                            case 14:
                                str = "TIMEOUT";
                                break;
                            case 15:
                                str = "INTERRUPTED";
                                break;
                            case 16:
                                str = "API_UNAVAILABLE";
                                break;
                            case 17:
                                str = "SIGN_IN_FAILED";
                                break;
                            case 18:
                                str = "SERVICE_UPDATING";
                                break;
                            case 19:
                                str = "SERVICE_MISSING_PERMISSION";
                                break;
                            case 20:
                                str = "RESTRICTED_PROFILE";
                                break;
                            case 21:
                                str = "API_VERSION_UPDATE_REQUIRED";
                                break;
                            case 22:
                                str = "RESOLUTION_ACTIVITY_NOT_FOUND";
                                break;
                            case 23:
                                str = "API_DISABLED";
                                break;
                            case 24:
                                str = "API_DISABLED_FOR_CONNECTION";
                                break;
                            case 25:
                                str = "API_INSTALL_REQUIRED";
                                break;
                            default:
                                str = a.ar(i, "UNKNOWN_ERROR_CODE(", ")");
                                break;
                        }
                }
            } else {
                str = "DRIVE_EXTERNAL_STORAGE_REQUIRED";
            }
        } else {
            str = "UNFINISHED";
        }
        grx.p("statusCode", str, arrayList);
        grx.p("resolution", this.d, arrayList);
        grx.p("message", this.e, arrayList);
        return grx.o(arrayList, this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, this.b);
        hnd.h(parcel, 2, this.c);
        hnd.o(parcel, 3, this.d, i);
        hnd.p(parcel, 4, this.e);
        hnd.e(parcel, c);
    }

    public his(int i) {
        this(i, null, null);
    }

    public his(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public his(int i, PendingIntent pendingIntent, byte[] bArr) {
        this(1, i, pendingIntent, null);
    }
}
