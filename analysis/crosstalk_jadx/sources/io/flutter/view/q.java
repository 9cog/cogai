package io.flutter.view;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Objects;
/* loaded from: classes.dex */
public class q {

    /* renamed from: e  reason: collision with root package name */
    private static q f10712e;

    /* renamed from: f  reason: collision with root package name */
    private static b f10713f;

    /* renamed from: b  reason: collision with root package name */
    private FlutterJNI f10715b;

    /* renamed from: a  reason: collision with root package name */
    private long f10714a = -1;

    /* renamed from: c  reason: collision with root package name */
    private c f10716c = new c(0);

    /* renamed from: d  reason: collision with root package name */
    private final FlutterJNI.b f10717d = new a();

    /* loaded from: classes.dex */
    class a implements FlutterJNI.b {
        a() {
        }

        private Choreographer.FrameCallback b(long j10) {
            if (q.this.f10716c != null) {
                q.this.f10716c.f10721a = j10;
                c cVar = q.this.f10716c;
                q.this.f10716c = null;
                return cVar;
            }
            return new c(j10);
        }

        @Override // io.flutter.embedding.engine.FlutterJNI.b
        public void a(long j10) {
            Choreographer.getInstance().postFrameCallback(b(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements DisplayManager.DisplayListener {

        /* renamed from: a  reason: collision with root package name */
        private DisplayManager f10719a;

        b(DisplayManager displayManager) {
            this.f10719a = displayManager;
        }

        void a() {
            this.f10719a.registerDisplayListener(this, null);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                float refreshRate = this.f10719a.getDisplay(0).getRefreshRate();
                q.this.f10714a = (long) (1.0E9d / refreshRate);
                q.this.f10715b.setRefreshRateFPS(refreshRate);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        private long f10721a;

        c(long j10) {
            this.f10721a = j10;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            long nanoTime = System.nanoTime() - j10;
            q.this.f10715b.onVsync(nanoTime < 0 ? 0L : nanoTime, q.this.f10714a, this.f10721a);
            q.this.f10716c = this;
        }
    }

    private q(FlutterJNI flutterJNI) {
        this.f10715b = flutterJNI;
    }

    public static q f(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f10712e == null) {
            f10712e = new q(flutterJNI);
        }
        if (f10713f == null) {
            q qVar = f10712e;
            Objects.requireNonNull(qVar);
            b bVar = new b(displayManager);
            f10713f = bVar;
            bVar.a();
        }
        if (f10712e.f10714a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f10712e.f10714a = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f10712e;
    }

    public void g() {
        this.f10715b.setAsyncWaitForVsyncDelegate(this.f10717d);
    }
}
