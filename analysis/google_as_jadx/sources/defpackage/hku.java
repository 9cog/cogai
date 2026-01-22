package defpackage;

import android.util.Log;
/* compiled from: PG */
/* renamed from: hku  reason: default package */
/* loaded from: classes.dex */
final class hku implements Runnable {
    final /* synthetic */ his a;
    final /* synthetic */ hkv b;

    public hku(hkv hkvVar, his hisVar) {
        this.a = hisVar;
        this.b = hkvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hkv hkvVar = this.b;
        hks hksVar = (hks) hkvVar.e.j.get(hkvVar.b);
        if (hksVar == null) {
            return;
        }
        his hisVar = this.a;
        if (hisVar.b()) {
            hkv hkvVar2 = this.b;
            hkvVar2.d = true;
            if (hkvVar2.a.h()) {
                this.b.c();
                return;
            }
            try {
                hjo hjoVar = this.b.a;
                hjoVar.l(null, hjoVar.c());
                return;
            } catch (SecurityException e) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                this.b.a.e("Failed to get service from broker.");
                hksVar.i(new his(10));
                return;
            }
        }
        hksVar.i(hisVar);
    }
}
