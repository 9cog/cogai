package a3;

import java.util.Set;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    private final l0.a f54a;

    /* renamed from: b  reason: collision with root package name */
    private final l0.a f55b;

    /* renamed from: c  reason: collision with root package name */
    private final w3.m f56c;

    /* renamed from: d  reason: collision with root package name */
    private int f57d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f58e;

    public final Set a() {
        return this.f54a.keySet();
    }

    public final void b(b bVar, y2.a aVar, String str) {
        this.f54a.put(bVar, aVar);
        this.f55b.put(bVar, str);
        this.f57d--;
        if (!aVar.f()) {
            this.f58e = true;
        }
        if (this.f57d == 0) {
            if (!this.f58e) {
                this.f56c.c(this.f55b);
                return;
            }
            this.f56c.b(new z2.c(this.f54a));
        }
    }
}
