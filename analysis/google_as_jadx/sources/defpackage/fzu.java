package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.pecan.service.impl.PecanDumpSysService;
/* compiled from: PG */
/* renamed from: fzu  reason: default package */
/* loaded from: classes.dex */
public final class fzu implements fzp {
    public static final lph a;
    public static final String b;
    private final Context c;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        b = "fzu";
    }

    public fzu(Context context) {
        ogo.e(context, "context");
        this.c = context;
    }

    @Override // defpackage.fzp
    public final void a() {
        fzt fztVar = new fzt();
        if (!this.c.bindService(new Intent(this.c, PecanDumpSysService.class), fztVar, 1)) {
            a.l().v("%s bind service failed.", b);
        }
    }
}
