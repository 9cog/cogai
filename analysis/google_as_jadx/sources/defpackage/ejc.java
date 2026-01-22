package defpackage;

import android.content.Context;
import j$.util.Optional;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ejc  reason: default package */
/* loaded from: classes.dex */
public final class ejc implements eot {
    public final ejd a;
    public final Optional b;
    private final hdy c;
    private final mep d;

    public ejc(hdy hdyVar, ejd ejdVar, mep mepVar, egr egrVar) {
        this.c = hdyVar;
        this.a = ejdVar;
        this.d = mepVar;
        this.b = Optional.ofNullable(egrVar);
    }

    @Override // defpackage.eot
    public final int a() {
        return 80;
    }

    @Override // defpackage.eot
    public final irk b(Context context, Executor executor) {
        itl itlVar;
        itj itjVar = new itj();
        itjVar.a = ((gnm) this.c.f()).D;
        itjVar.b = context;
        itjVar.d = "AIzaSyAXGikxeIgYratizwYVgSqAocCU8aXvAUA";
        itjVar.c = executor;
        itjVar.e = this.d;
        if (((gnm) this.c.f()).E) {
            itlVar = itp.b;
        } else {
            itlVar = itp.a;
        }
        itjVar.f = itlVar;
        itjVar.g = new mey(new ejb(this));
        return new itp(itjVar);
    }
}
