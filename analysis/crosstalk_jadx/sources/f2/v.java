package f2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import f7.d;
/* loaded from: classes.dex */
public class v extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private final d.b f8799a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f8800b;

    public v(d.b bVar) {
        this.f8799a = bVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        d0 d0Var;
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
            if (isProviderEnabled || isProviderEnabled2) {
                d0 d0Var2 = this.f8800b;
                if (d0Var2 != null && d0Var2 != d0.disabled) {
                    return;
                }
                d0Var = d0.enabled;
            } else {
                d0 d0Var3 = this.f8800b;
                if (d0Var3 != null && d0Var3 != d0.enabled) {
                    return;
                }
                d0Var = d0.disabled;
            }
            this.f8800b = d0Var;
            this.f8799a.success(Integer.valueOf(d0Var.ordinal()));
        }
    }
}
