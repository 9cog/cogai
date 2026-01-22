package w3;
/* loaded from: classes.dex */
final class w implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ x f15877e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(x xVar) {
        this.f15877e = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        e eVar;
        e eVar2;
        obj = this.f15877e.f15879b;
        synchronized (obj) {
            x xVar = this.f15877e;
            eVar = xVar.f15880c;
            if (eVar != null) {
                eVar2 = xVar.f15880c;
                eVar2.b();
            }
        }
    }
}
