package c5;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private final z f5873e;

    /* renamed from: f  reason: collision with root package name */
    private final j5.b f5874f;

    private j(z zVar, j5.b bVar) {
        this.f5873e = zVar;
        this.f5874f = bVar;
    }

    public static Runnable a(z zVar, j5.b bVar) {
        return new j(zVar, bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5873e.d(this.f5874f);
    }
}
