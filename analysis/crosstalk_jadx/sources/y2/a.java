package y2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import b3.q;
/* loaded from: classes.dex */
public final class a extends c3.a {

    /* renamed from: e  reason: collision with root package name */
    final int f16436e;

    /* renamed from: f  reason: collision with root package name */
    private final int f16437f;

    /* renamed from: g  reason: collision with root package name */
    private final PendingIntent f16438g;

    /* renamed from: h  reason: collision with root package name */
    private final String f16439h;

    /* renamed from: i  reason: collision with root package name */
    public static final a f16435i = new a(0);
    public static final Parcelable.Creator<a> CREATOR = new l();

    public a(int i10) {
        this(i10, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i10, int i11, PendingIntent pendingIntent, String str) {
        this.f16436e = i10;
        this.f16437f = i11;
        this.f16438g = pendingIntent;
        this.f16439h = str;
    }

    public a(int i10, PendingIntent pendingIntent) {
        this(i10, pendingIntent, null);
    }

    public a(int i10, PendingIntent pendingIntent, String str) {
        this(1, i10, pendingIntent, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String h(int i10) {
        if (i10 != 99) {
            if (i10 != 1500) {
                switch (i10) {
                    case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case 9:
                        return "SERVICE_INVALID";
                    case 10:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i10) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case 16:
                                return "API_UNAVAILABLE";
                            case 17:
                                return "SIGN_IN_FAILED";
                            case 18:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            default:
                                return "UNKNOWN_ERROR_CODE(" + i10 + ")";
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public int b() {
        return this.f16437f;
    }

    public String c() {
        return this.f16439h;
    }

    public PendingIntent d() {
        return this.f16438g;
    }

    public boolean e() {
        return (this.f16437f == 0 || this.f16438g == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f16437f == aVar.f16437f && b3.q.a(this.f16438g, aVar.f16438g) && b3.q.a(this.f16439h, aVar.f16439h);
        }
        return false;
    }

    public boolean f() {
        return this.f16437f == 0;
    }

    public int hashCode() {
        return b3.q.b(Integer.valueOf(this.f16437f), this.f16438g, this.f16439h);
    }

    public String toString() {
        q.a c10 = b3.q.c(this);
        c10.a("statusCode", h(this.f16437f));
        c10.a("resolution", this.f16438g);
        c10.a("message", this.f16439h);
        return c10.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.f16436e;
        int a10 = c3.c.a(parcel);
        c3.c.i(parcel, 1, i11);
        c3.c.i(parcel, 2, b());
        c3.c.m(parcel, 3, d(), i10, false);
        c3.c.n(parcel, 4, c(), false);
        c3.c.b(parcel, a10);
    }
}
