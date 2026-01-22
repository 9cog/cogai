package defpackage;

import java.io.IOException;
import java.net.Socket;
/* compiled from: PG */
/* renamed from: nya  reason: default package */
/* loaded from: classes.dex */
final class nya implements Runnable {
    final /* synthetic */ nyc a;

    public nya(nyc nycVar) {
        this.a = nycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            nyc nycVar = this.a;
            ozg ozgVar = nycVar.f;
            if (ozgVar != null) {
                oyj oyjVar = nycVar.b;
                long j = oyjVar.b;
                if (j > 0) {
                    ozgVar.bV(oyjVar, j);
                }
            }
        } catch (IOException e) {
            this.a.c.a(e);
        }
        try {
            ozg ozgVar2 = this.a.f;
            if (ozgVar2 != null) {
                ozgVar2.close();
            }
        } catch (IOException e2) {
            this.a.c.a(e2);
        }
        try {
            Socket socket = this.a.g;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e3) {
            this.a.c.a(e3);
        }
    }
}
