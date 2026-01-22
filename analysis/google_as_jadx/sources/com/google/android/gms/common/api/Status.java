package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.libraries.barhopper.Barcode;
import java.util.ArrayList;
import java.util.Arrays;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class Status extends hmw implements ReflectedParcelable, hjy {
    public static final Parcelable.Creator CREATOR = new hkb();
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final his d;

    public Status(int i, String str, PendingIntent pendingIntent, his hisVar) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = hisVar;
    }

    public final boolean b() {
        if (this.a <= 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.a != status.a || !a.m(this.b, status.b) || !a.m(this.c, status.c) || !a.m(this.d, status.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        String str = this.b;
        if (str == null) {
            int i = this.a;
            switch (i) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case Barcode.WIFI /* 9 */:
                case Barcode.CALENDAR_EVENT /* 11 */:
                case Barcode.DRIVER_LICENSE /* 12 */:
                default:
                    str = a.ak(i, "unknown status code: ");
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
                case Barcode.GEO /* 10 */:
                    str = "DEVELOPER_ERROR";
                    break;
                case Barcode.BOARDING_PASS /* 13 */:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        grx.p("statusCode", str, arrayList);
        grx.p("resolution", this.c, arrayList);
        return grx.o(arrayList, this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int c = hnd.c(parcel);
        hnd.h(parcel, 1, i2);
        hnd.p(parcel, 2, this.b);
        hnd.o(parcel, 3, this.c, i);
        hnd.o(parcel, 4, this.d, i);
        hnd.e(parcel, c);
    }

    public Status(int i, String str) {
        this(i, str, null, null);
    }

    @Override // defpackage.hjy
    public final void a() {
    }
}
