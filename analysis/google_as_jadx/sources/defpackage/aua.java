package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
/* compiled from: PG */
/* renamed from: aua  reason: default package */
/* loaded from: classes.dex */
public final class aua extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ olm a;
    final /* synthetic */ onn b;

    public aua(olm olmVar, onn onnVar) {
        this.a = olmVar;
        this.b = onnVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        ogo.e(network, "network");
        ogo.e(networkCapabilities, "networkCapabilities");
        this.a.s(null);
        apt.b();
        long j = aul.a;
        this.b.h(atw.a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ogo.e(network, "network");
        this.a.s(null);
        apt.b();
        long j = aul.a;
        this.b.h(new atx(7));
    }
}
