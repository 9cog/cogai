package defpackage;
/* compiled from: PG */
/* renamed from: hkr  reason: default package */
/* loaded from: classes.dex */
public final class hkr implements Runnable {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public hkr(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((hks) this.a).h();
            return;
        }
        hjo hjoVar = ((hks) ((pac) this.a).a).b;
        hjoVar.e(String.valueOf(hjoVar.getClass().getName()).concat(" disconnecting because it was signed out."));
    }
}
