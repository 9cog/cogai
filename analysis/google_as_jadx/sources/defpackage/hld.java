package defpackage;

import android.util.Log;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hld  reason: default package */
/* loaded from: classes.dex */
final class hld implements Runnable {
    final /* synthetic */ hou a;
    final /* synthetic */ hle b;

    public hld(hle hleVar, hou houVar) {
        this.a = houVar;
        this.b = hleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hou houVar = this.a;
        his hisVar = houVar.b;
        boolean b = hisVar.b();
        hle hleVar = this.b;
        if (b) {
            hms hmsVar = houVar.c;
            grx.n(hmsVar);
            his hisVar2 = hmsVar.c;
            if (!hisVar2.b()) {
                String valueOf = String.valueOf(String.valueOf(hisVar2));
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                hleVar.f.b(hisVar2);
                hleVar.e.t();
                return;
            }
            hkv hkvVar = hleVar.f;
            hmh a = hmsVar.a();
            Set set = hleVar.c;
            if (a != null && set != null) {
                hkvVar.f = a;
                hkvVar.c = set;
                hkvVar.c();
            } else {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                hkvVar.b(new his(4));
            }
        } else {
            hleVar.f.b(hisVar);
        }
        hleVar.e.t();
    }
}
