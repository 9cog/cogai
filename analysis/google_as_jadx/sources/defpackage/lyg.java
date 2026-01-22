package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lyg  reason: default package */
/* loaded from: classes.dex */
public final class lyg implements Runnable {
    final lyo a;
    final man b;

    public lyg(lyo lyoVar, man manVar) {
        this.a = lyoVar;
        this.b = manVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lya lyaVar = lyo.j;
        if (this.a.value == this) {
            man manVar = this.b;
            if (lyo.j.f(this.a, this, lyo.i(manVar))) {
                lyo.k(this.a, false);
            }
        }
    }
}
