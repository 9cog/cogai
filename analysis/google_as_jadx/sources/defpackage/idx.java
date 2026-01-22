package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: idx  reason: default package */
/* loaded from: classes.dex */
public final class idx implements ned {
    private final idq a;
    private final obt b;
    private final obt c;

    public idx(idq idqVar, obt obtVar, obt obtVar2) {
        this.a = idqVar;
        this.b = obtVar;
        this.c = obtVar2;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        Context a = ((icp) this.b).a();
        kzi kziVar = (kzi) this.c.a();
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(a);
        jxkVar.c("mdd_pds_config");
        jxkVar.d(hie.e("LoggingState", kziVar));
        Uri a2 = jxkVar.a();
        jzj a3 = jzk.a();
        a3.e(a2);
        a3.d(hvv.a);
        a3.f(false);
        idq idqVar = this.a;
        kaa a4 = kac.a(a, idqVar.a);
        a4.c = gsc.u("gms_icing_mdd_network_usage_monitor", kziVar);
        a4.b();
        a4.c(new ifp());
        a3.b(a4.a());
        return ((jzm) idqVar.b).a(a3.a());
    }
}
