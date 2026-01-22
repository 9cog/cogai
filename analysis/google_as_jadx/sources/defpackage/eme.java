package defpackage;

import android.os.RemoteException;
/* compiled from: PG */
/* renamed from: eme  reason: default package */
/* loaded from: classes.dex */
public final class eme {
    public static final /* synthetic */ int a = 0;
    private static final lph b = fly.a;

    public static final void a(ftc ftcVar, elw elwVar, eln elnVar) {
        ogo.e(ftcVar, "<this>");
        ogo.e(elnVar, "callback");
        try {
            b.l().G("Manager getting %s: %s", elwVar.b, elwVar);
            d(elnVar, "getting", elwVar.d(ftcVar));
        } catch (Throwable th) {
            c(elnVar, "getting", elwVar, th);
        }
    }

    public static final void b(ftc ftcVar, elw elwVar, eln elnVar) {
        ogo.e(ftcVar, "<this>");
        ogo.e(elnVar, "callback");
        try {
            b.l().G("Manager setting %s to %s", elwVar.b, elwVar);
            elwVar.e(ftcVar);
            d(elnVar, "setting", elwVar);
        } catch (Throwable th) {
            c(elnVar, "setting", elwVar, th);
        }
    }

    private static final void c(eln elnVar, String str, elw elwVar, Throwable th) {
        try {
            int i = elwVar.a;
            String str2 = elwVar.b;
            String name = th.getClass().getName();
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            elnVar.f(i, str2, name, message);
            ((lpe) ((lpe) b.h()).i(th)).K("Error occurred %s: %s in repository: %d", str, elwVar.b, Integer.valueOf(elwVar.a));
        } catch (RemoteException unused) {
            ((lpe) ((lpe) b.g()).i(th)).K("Error occurred %s: %s in repository: %d", str, elwVar.b, Integer.valueOf(elwVar.a));
        }
    }

    private static final void d(eln elnVar, String str, elw elwVar) {
        try {
            elwVar.c(elnVar);
        } catch (RemoteException e) {
            ((lpe) ((lpe) b.h()).i(e)).K("Could not call back to the activity for %s: %s in repository: %d", str, elwVar.b, Integer.valueOf(elwVar.a));
        }
    }
}
