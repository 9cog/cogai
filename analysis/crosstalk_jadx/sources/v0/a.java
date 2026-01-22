package v0;

import android.graphics.Typeface;
import android.os.Handler;
import v0.h;
import v0.i;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final i.c f15684a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f15685b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0221a implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ i.c f15686e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Typeface f15687f;

        RunnableC0221a(i.c cVar, Typeface typeface) {
            this.f15686e = cVar;
            this.f15687f = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15686e.b(this.f15687f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ i.c f15689e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ int f15690f;

        b(i.c cVar, int i10) {
            this.f15689e = cVar;
            this.f15690f = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15689e.a(this.f15690f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(i.c cVar, Handler handler) {
        this.f15684a = cVar;
        this.f15685b = handler;
    }

    private void a(int i10) {
        this.f15685b.post(new b(this.f15684a, i10));
    }

    private void c(Typeface typeface) {
        this.f15685b.post(new RunnableC0221a(this.f15684a, typeface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(h.e eVar) {
        if (eVar.a()) {
            c(eVar.f15715a);
        } else {
            a(eVar.f15716b);
        }
    }
}
