package c5;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private final v f5875e;

    /* renamed from: f  reason: collision with root package name */
    private final j5.b f5876f;

    private k(v vVar, j5.b bVar) {
        this.f5875e = vVar;
        this.f5876f = bVar;
    }

    public static Runnable a(v vVar, j5.b bVar) {
        return new k(vVar, bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5875e.a(this.f5876f);
    }
}
