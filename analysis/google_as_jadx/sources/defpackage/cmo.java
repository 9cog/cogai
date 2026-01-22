package defpackage;

import j$.util.Iterator$EL;
/* compiled from: PG */
/* renamed from: cmo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmo implements Runnable {
    public final /* synthetic */ cmw a;
    private final /* synthetic */ int b;

    public /* synthetic */ cmo(cmw cmwVar, int i) {
        this.b = i;
        this.a = cmwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            cmw cmwVar = this.a;
            cmwVar.d.p(true);
            Iterator$EL.forEachRemaining(cmwVar.o.iterator(), new cme(1));
            return;
        }
        cmw cmwVar2 = this.a;
        cmwVar2.d.p(false);
        Iterator$EL.forEachRemaining(cmwVar2.o.iterator(), new cme(4));
    }
}
