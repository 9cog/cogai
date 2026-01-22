package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: avi  reason: default package */
/* loaded from: classes.dex */
public final class avi extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ avj a;

    public avi(avj avjVar) {
        this.a = avjVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        ogo.e(network, "network");
        ogo.e(networkCapabilities, "capabilities");
        apt.b();
        String str = avk.a;
        Objects.toString(networkCapabilities);
        ogo.e(networkCapabilities, "<this>");
        this.a.f(new aud(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ogo.e(network, "network");
        apt.b();
        String str = avk.a;
        avj avjVar = this.a;
        avjVar.f(avk.a(avjVar.e));
    }
}
