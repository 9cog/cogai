package defpackage;

import android.content.Intent;
/* compiled from: PG */
/* renamed from: dkm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dkm implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dkm(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                dko dkoVar = (dko) this.a;
                dit ditVar = dkoVar.g.j.d;
                if (ditVar.g.y()) {
                    ditVar.y.c();
                    ditVar.g.n();
                    ditVar.y.d();
                }
                dkoVar.g.a();
                return;
            }
            ((dkk) this.a).a();
            return;
        }
        adg.a(((dig) this.a).d.H).d(new Intent("com.google.android.apps.miphone.aiai.captions.DISMISS_CAPTIONS"));
    }
}
