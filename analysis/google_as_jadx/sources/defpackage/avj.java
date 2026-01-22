package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
/* compiled from: PG */
/* renamed from: avj  reason: default package */
/* loaded from: classes.dex */
public final class avj extends avg {
    public final ConnectivityManager e;
    private final avi f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avj(Context context, anm anmVar) {
        super(context, anmVar);
        ogo.e(context, "context");
        Object systemService = this.a.getSystemService("connectivity");
        ogo.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.e = (ConnectivityManager) systemService;
        this.f = new avi(this);
    }

    @Override // defpackage.avg
    public final /* bridge */ /* synthetic */ Object b() {
        return avk.a(this.e);
    }

    @Override // defpackage.avg
    public final void d() {
        try {
            apt.b();
            String str = avk.a;
            ConnectivityManager connectivityManager = this.e;
            avi aviVar = this.f;
            ogo.e(connectivityManager, "<this>");
            ogo.e(aviVar, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(aviVar);
        } catch (IllegalArgumentException e) {
            apt.b();
            Log.e(avk.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            apt.b();
            Log.e(avk.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.avg
    public final void e() {
        try {
            apt.b();
            String str = avk.a;
            ConnectivityManager connectivityManager = this.e;
            avi aviVar = this.f;
            ogo.e(connectivityManager, "<this>");
            ogo.e(aviVar, "networkCallback");
            connectivityManager.unregisterNetworkCallback(aviVar);
        } catch (IllegalArgumentException e) {
            apt.b();
            Log.e(avk.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            apt.b();
            Log.e(avk.a, "Received exception while unregistering network callback", e2);
        }
    }
}
