package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f303a;

    /* renamed from: b  reason: collision with root package name */
    private final y7.a<o7.r> f304b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f305c;

    /* renamed from: d  reason: collision with root package name */
    private int f306d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f307e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f308f;

    /* renamed from: g  reason: collision with root package name */
    private final List<y7.a<o7.r>> f309g;

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f310h;

    public r(Executor executor, y7.a<o7.r> reportFullyDrawn) {
        kotlin.jvm.internal.k.e(executor, "executor");
        kotlin.jvm.internal.k.e(reportFullyDrawn, "reportFullyDrawn");
        this.f303a = executor;
        this.f304b = reportFullyDrawn;
        this.f305c = new Object();
        this.f309g = new ArrayList();
        this.f310h = new Runnable() { // from class: androidx.activity.q
            @Override // java.lang.Runnable
            public final void run() {
                r.d(r.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(r this$0) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        synchronized (this$0.f305c) {
            this$0.f307e = false;
            if (this$0.f306d == 0 && !this$0.f308f) {
                this$0.f304b.invoke();
                this$0.b();
            }
            o7.r rVar = o7.r.f12379a;
        }
    }

    public final void b() {
        synchronized (this.f305c) {
            this.f308f = true;
            Iterator<T> it = this.f309g.iterator();
            while (it.hasNext()) {
                ((y7.a) it.next()).invoke();
            }
            this.f309g.clear();
            o7.r rVar = o7.r.f12379a;
        }
    }

    public final boolean c() {
        boolean z9;
        synchronized (this.f305c) {
            z9 = this.f308f;
        }
        return z9;
    }
}
