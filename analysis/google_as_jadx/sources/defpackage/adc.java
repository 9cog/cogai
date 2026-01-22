package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: adc  reason: default package */
/* loaded from: classes.dex */
public final class adc implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ add b;

    public adc(add addVar, Object obj) {
        this.b = addVar;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        add addVar = this.b;
        if (addVar.f()) {
            addVar.c();
        } else {
            addVar.b(this.a);
        }
        addVar.f = 3;
    }
}
