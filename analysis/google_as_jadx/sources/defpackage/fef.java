package defpackage;

import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: fef  reason: default package */
/* loaded from: classes.dex */
public final class fef implements fdc {
    public boolean a;
    private final Context b;
    private final faj c;
    private final UserManager d;
    private final fjp e;

    public fef(Context context, faj fajVar, fjp fjpVar) {
        List<UserHandle> userProfiles;
        ogo.e(context, "context");
        ogo.e(fajVar, "echoBroadcastReceiver");
        ogo.e(fjpVar, "systemRequest");
        this.b = context;
        this.c = fajVar;
        this.e = fjpVar;
        fajVar.a(fad.b, new fed(this));
        UserManager userManager = (UserManager) context.getSystemService(UserManager.class);
        this.d = userManager;
        boolean z = false;
        if (userManager != null && (userProfiles = userManager.getUserProfiles()) != null) {
            Iterator<UserHandle> it = userProfiles.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UserHandle next = it.next();
                if (!ogo.i(Process.myUserHandle(), next) && this.d.isQuietModeEnabled(next)) {
                    z = true;
                    break;
                }
            }
        }
        this.a = !z;
    }

    @Override // defpackage.fdc
    public final ewx e(ewx ewxVar) {
        ogo.e(ewxVar, "predictionUpdate");
        fjp fjpVar = this.e;
        if (fjpVar.e == null) {
            fjpVar.e = fha.l(fjpVar.a);
        }
        UserHandle userHandle = fjpVar.e;
        if (userHandle != null) {
            int identifier = userHandle.getIdentifier();
            if (!this.a) {
                obr.aH(ewxVar.b, new fee(identifier));
            }
        }
        return ewxVar;
    }
}
