package c5;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    private final Map.Entry f5897e;

    /* renamed from: f  reason: collision with root package name */
    private final i5.a f5898f;

    private r(Map.Entry entry, i5.a aVar) {
        this.f5897e = entry;
        this.f5898f = aVar;
    }

    public static Runnable a(Map.Entry entry, i5.a aVar) {
        return new r(entry, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((i5.b) this.f5897e.getKey()).a(this.f5898f);
    }
}
