package e3;

import b3.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final List f8362a;

    /* renamed from: b  reason: collision with root package name */
    private final e3.a f8363b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f8364c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final List f8365a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private e3.a f8366b;

        /* renamed from: c  reason: collision with root package name */
        private Executor f8367c;

        public a a(z2.g gVar) {
            this.f8365a.add(gVar);
            return this;
        }

        public f b() {
            return new f(this.f8365a, this.f8366b, this.f8367c, true, null);
        }
    }

    /* synthetic */ f(List list, e3.a aVar, Executor executor, boolean z9, k kVar) {
        r.l(list, "APIs must not be null.");
        r.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            r.l(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f8362a = list;
        this.f8363b = aVar;
        this.f8364c = executor;
    }

    public static a d() {
        return new a();
    }

    public List<z2.g> a() {
        return this.f8362a;
    }

    public e3.a b() {
        return this.f8363b;
    }

    public Executor c() {
        return this.f8364c;
    }
}
