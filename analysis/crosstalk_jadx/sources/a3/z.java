package a3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ c0 f100e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(c0 c0Var) {
        this.f100e = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var;
        b0Var = this.f100e.f52l;
        b0Var.d(new y2.a(4));
    }
}
