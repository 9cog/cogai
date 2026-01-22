package f2;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import java.util.Calendar;
/* loaded from: classes.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8743a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f8744b;

    /* renamed from: c  reason: collision with root package name */
    private final t f8745c;
    @TargetApi(24)

    /* renamed from: d  reason: collision with root package name */
    private OnNmeaMessageListener f8746d;
    @TargetApi(24)

    /* renamed from: e  reason: collision with root package name */
    private GnssStatus.Callback f8747e;

    /* renamed from: f  reason: collision with root package name */
    private String f8748f;

    /* renamed from: g  reason: collision with root package name */
    private double f8749g;

    /* renamed from: h  reason: collision with root package name */
    private double f8750h;

    /* renamed from: i  reason: collision with root package name */
    private Calendar f8751i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8752j = false;

    /* loaded from: classes.dex */
    class a extends GnssStatus.Callback {
        a() {
        }

        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            b0.this.f8749g = gnssStatus.getSatelliteCount();
            b0.this.f8750h = 0.0d;
            for (int i10 = 0; i10 < b0.this.f8749g; i10++) {
                if (gnssStatus.usedInFix(i10)) {
                    b0.e(b0.this);
                }
            }
        }
    }

    public b0(Context context, t tVar) {
        this.f8743a = context;
        this.f8745c = tVar;
        this.f8744b = (LocationManager) context.getSystemService("location");
        if (Build.VERSION.SDK_INT >= 24) {
            this.f8746d = new OnNmeaMessageListener() { // from class: f2.a0
                public final void onNmeaMessage(String str, long j10) {
                    b0.this.g(str, j10);
                }
            };
            this.f8747e = new a();
        }
    }

    static /* synthetic */ double e(b0 b0Var) {
        double d10 = b0Var.f8750h + 1.0d;
        b0Var.f8750h = d10;
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, long j10) {
        if (str.trim().matches("^\\$..GGA.*$")) {
            this.f8748f = str;
            this.f8751i = Calendar.getInstance();
        }
    }

    public void f(Location location) {
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.f8749g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f8750h);
        if (this.f8748f == null || this.f8745c == null || !this.f8752j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.f8751i;
        if ((calendar2 == null || !calendar2.before(calendar)) && this.f8745c.d()) {
            String[] split = this.f8748f.split(",");
            String str = split[0];
            if (!this.f8748f.trim().matches("^\\$..GGA.*$") || split.length <= 9 || split[9].isEmpty()) {
                return;
            }
            double parseDouble = Double.parseDouble(split[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", parseDouble);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void h() {
        int checkSelfPermission;
        if (this.f8752j || this.f8745c == null || Build.VERSION.SDK_INT < 24 || this.f8744b == null) {
            return;
        }
        checkSelfPermission = this.f8743a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION");
        if (checkSelfPermission == 0) {
            this.f8744b.addNmeaListener(this.f8746d, (Handler) null);
            this.f8744b.registerGnssStatusCallback(this.f8747e, (Handler) null);
            this.f8752j = true;
        }
    }

    public void i() {
        LocationManager locationManager;
        if (this.f8745c == null || Build.VERSION.SDK_INT < 24 || (locationManager = this.f8744b) == null) {
            return;
        }
        locationManager.removeNmeaListener(this.f8746d);
        this.f8744b.unregisterGnssStatusCallback(this.f8747e);
        this.f8752j = false;
    }
}
