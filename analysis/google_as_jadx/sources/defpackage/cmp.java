package defpackage;

import j$.util.Iterator$EL;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cmp  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cmp implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cmp(cmw cmwVar, ckc ckcVar, int i) {
        this.c = i;
        this.a = cmwVar;
        this.b = ckcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            Object obj = this.b;
            cmw cmwVar = (cmw) obj;
            cpd cpdVar = cmwVar.d;
            Object obj2 = this.a;
            Locale locale = (Locale) obj2;
            cpdVar.o(locale);
            cmwVar.k.set(obj2);
            cmwVar.m.set(true);
            cmwVar.g.ifPresent(new cms(obj, locale, 1));
            Iterator$EL.forEachRemaining(cmwVar.o.iterator(), new cmf(obj2, 2));
            return;
        }
        ((cmw) this.a).o.remove(this.b);
    }

    public /* synthetic */ cmp(cmw cmwVar, Locale locale, int i) {
        this.c = i;
        this.b = cmwVar;
        this.a = locale;
    }
}
