package n6;

import android.os.Handler;
import android.os.Looper;
import f7.d;
import java.util.Map;
/* loaded from: classes.dex */
public final class d implements d.InterfaceC0126d {

    /* renamed from: e  reason: collision with root package name */
    private d.b f12019e;

    /* renamed from: f  reason: collision with root package name */
    private final f7.d f12020f;

    public d(f7.c binaryMessenger) {
        kotlin.jvm.internal.k.e(binaryMessenger, "binaryMessenger");
        f7.d dVar = new f7.d(binaryMessenger, "dev.steenbakker.mobile_scanner/scanner/event");
        this.f12020f = dVar;
        dVar.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(d this$0, Map event) {
        kotlin.jvm.internal.k.e(this$0, "this$0");
        kotlin.jvm.internal.k.e(event, "$event");
        d.b bVar = this$0.f12019e;
        if (bVar != null) {
            bVar.success(event);
        }
    }

    @Override // f7.d.InterfaceC0126d
    public void a(Object obj) {
        this.f12019e = null;
    }

    @Override // f7.d.InterfaceC0126d
    public void b(Object obj, d.b bVar) {
        this.f12019e = bVar;
    }

    public final void d(final Map<String, ? extends Object> event) {
        kotlin.jvm.internal.k.e(event, "event");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: n6.c
            @Override // java.lang.Runnable
            public final void run() {
                d.e(d.this, event);
            }
        });
    }
}
