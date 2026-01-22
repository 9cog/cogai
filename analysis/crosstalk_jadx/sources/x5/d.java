package x5;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final j5.b f16343a;

    public d(j5.b bVar) {
        this.f16343a = bVar;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.f16343a.get();
    }
}
