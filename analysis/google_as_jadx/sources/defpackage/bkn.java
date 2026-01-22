package defpackage;

import android.app.Application;
import com.google.android.apps.miphone.aiai.AiaiApplication;
import java.lang.Thread;
/* compiled from: PG */
/* renamed from: bkn  reason: default package */
/* loaded from: classes.dex */
public class bkn extends Application implements ndy {
    private boolean a = false;
    private final ndh b = new ndh(new pac(this, null));

    @Override // defpackage.ndy
    public final /* synthetic */ ndx aV() {
        return this.b;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return this.b.bh();
    }

    @Override // android.app.Application
    public void onCreate() {
        if (!this.a) {
            this.a = true;
            Object bh = bh();
            AiaiApplication aiaiApplication = (AiaiApplication) this;
            bjw bjwVar = new bjw();
            bkc bkcVar = (bkc) bh;
            bjwVar.a = nec.b(bkcVar.D);
            bjwVar.b = nec.b(nei.a);
            bjwVar.c = nec.b(nei.a);
            bjwVar.d = nec.b(bkcVar.bU);
            bjwVar.e = nec.b(nei.a);
            bjwVar.f = nec.b(bkcVar.bY);
            bjwVar.g = (eqg) bkcVar.cb.a();
            aiaiApplication.a = bjwVar;
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            ogl.V(defaultUncaughtExceptionHandler);
            bkcVar.e();
            aiaiApplication.b = new bke(defaultUncaughtExceptionHandler, nec.b(bkcVar.cc), (hdy) bkcVar.ce.a());
            aiaiApplication.c = (aql) bkcVar.cq.a();
            aiaiApplication.d = nec.b(bkcVar.cr);
            nec.b(bkcVar.cs);
            hdy hdyVar = (hdy) bkcVar.cu.a();
            aiaiApplication.e = (ftc) bkcVar.cy.a();
        }
        super.onCreate();
    }
}
