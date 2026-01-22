package defpackage;

import android.content.Intent;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: atr  reason: default package */
/* loaded from: classes.dex */
final class atr implements Runnable {
    private final ats a;

    public atr(ats atsVar) {
        this.a = atsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        boolean isEmpty2;
        apt.b();
        ats.e();
        ats atsVar = this.a;
        synchronized (atsVar.g) {
            if (atsVar.h != null) {
                apt.b();
                Objects.toString(atsVar.h);
                if (((Intent) atsVar.g.remove(0)).equals(atsVar.h)) {
                    atsVar.h = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            Object obj = atsVar.j.d;
            ati atiVar = atsVar.f;
            synchronized (atiVar.d) {
                isEmpty = atiVar.c.isEmpty();
            }
            if (isEmpty && atsVar.g.isEmpty()) {
                synchronized (((axz) obj).b) {
                    isEmpty2 = ((axz) obj).a.isEmpty();
                }
                if (isEmpty2) {
                    apt.b();
                    atq atqVar = atsVar.i;
                    if (atqVar != null) {
                        atqVar.a();
                    }
                }
            }
            if (!atsVar.g.isEmpty()) {
                atsVar.c();
            }
        }
    }
}
