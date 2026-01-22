package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ouf  reason: default package */
/* loaded from: classes.dex */
public final class ouf implements otk {
    public static final ouf a = new ouf();

    private ouf() {
    }

    @Override // defpackage.otk
    public final ots a(ovb ovbVar) {
        oum oumVar = ovbVar.a;
        synchronized (oumVar) {
            if (oumVar.k) {
                if (!oumVar.j) {
                    if (oumVar.i) {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                throw new IllegalStateException("released");
            }
        }
        oui ouiVar = oumVar.g;
        ogo.b(ouiVar);
        oyz oyzVar = new oyz(oumVar, oumVar.d, ouiVar, ouiVar.a(oumVar.a, ovbVar));
        oumVar.n = oyzVar;
        oumVar.o = oyzVar;
        synchronized (oumVar) {
            oumVar.i = true;
            oumVar.j = true;
        }
        if (!oumVar.l) {
            return ovb.c(ovbVar, 0, oyzVar, null, 61).a(ovbVar.b);
        }
        throw new IOException("Canceled");
    }
}
