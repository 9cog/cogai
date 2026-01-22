package defpackage;

import j$.util.Objects;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: fbk  reason: default package */
/* loaded from: classes.dex */
public final class fbk implements eyt {
    final /* synthetic */ fbo a;

    public fbk(fbo fboVar) {
        this.a = fboVar;
    }

    @Override // defpackage.eyt
    public final void n() {
        fbo fboVar = this.a;
        List list = fboVar.c;
        Objects.requireNonNull(list);
        fboVar.b.execute(new fbj(list, 0));
    }

    @Override // defpackage.eyt
    public final void o(ewl ewlVar) {
        if (ewlVar instanceof ewq) {
            fbo fboVar = this.a;
            fboVar.b.execute(new fbl(this, ewlVar, 1));
        }
    }

    @Override // defpackage.eyt
    public final void p() {
        this.a.i();
    }

    @Override // defpackage.eyt
    public final void q() {
        this.a.i();
    }
}
