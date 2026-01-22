package defpackage;

import android.content.Context;
import android.os.UserManager;
/* compiled from: PG */
/* renamed from: cjb  reason: default package */
/* loaded from: classes.dex */
public final class cjb extends ciw {
    private final Context a;
    private final cji b;

    public cjb(Context context, cji cjiVar) {
        this.a = context;
        this.b = cjiVar;
    }

    @Override // defpackage.ciw
    public final cix a() {
        if (((UserManager) this.a.getSystemService(UserManager.class)).isManagedProfile()) {
            this.b.ak();
            return cix.a("Running under managed profile");
        }
        return cix.b();
    }
}
