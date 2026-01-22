package defpackage;

import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: npy  reason: default package */
/* loaded from: classes.dex */
public final class npy extends ogl {
    public volatile boolean a;
    public List b = new ArrayList();
    public final ogl c;

    public npy(ogl oglVar) {
        this.c = oglVar;
    }

    private final void f(Runnable runnable) {
        synchronized (this) {
            if (!this.a) {
                this.b.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // defpackage.ogl
    public final void ad(nkf nkfVar, niy niyVar) {
        f(new npw(this, nkfVar, niyVar, 0));
    }

    @Override // defpackage.ogl
    public final void ae(niy niyVar) {
        if (this.a) {
            this.c.ae(niyVar);
        } else {
            f(new nps(this, niyVar, 3));
        }
    }

    @Override // defpackage.ogl
    public final void af(Object obj) {
        if (this.a) {
            this.c.af(obj);
        } else {
            f(new nps(this, obj, 4, null));
        }
    }

    @Override // defpackage.ogl
    public final void ag() {
        if (this.a) {
            this.c.ag();
        } else {
            f(new npx(this, 0));
        }
    }
}
