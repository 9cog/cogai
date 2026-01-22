package defpackage;

import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: npo  reason: default package */
/* loaded from: classes.dex */
public final class npo {
    private ArrayList a = new ArrayList();
    private volatile ngi b = ngi.IDLE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ngi ngiVar) {
        a.x(ngiVar, "newState");
        if (this.b != ngiVar && this.b != ngi.SHUTDOWN) {
            this.b = ngiVar;
            if (!this.a.isEmpty()) {
                ArrayList arrayList = this.a;
                this.a = new ArrayList();
                if (arrayList.size() > 0) {
                    nxl nxlVar = (nxl) arrayList.get(0);
                    throw null;
                }
            }
        }
    }
}
