package defpackage;

import android.view.View;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: u  reason: default package */
/* loaded from: classes.dex */
public final class u implements abm {
    final /* synthetic */ w a;

    public u(w wVar) {
        this.a = wVar;
    }

    @Override // defpackage.abm
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        if (((abc) obj) != null) {
            w wVar = this.a;
            if (wVar.b) {
                View I = wVar.I();
                if (I.getParent() == null) {
                    if (this.a.c != null) {
                        if (bd.V(3)) {
                            toString();
                            Objects.toString(this.a.c);
                        }
                        this.a.c.setContentView(I);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
    }
}
