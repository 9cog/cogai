package androidx.window.layout;

import android.app.Activity;
import androidx.profileinstaller.h;
import kotlin.coroutines.jvm.internal.k;
import o7.l;
import o7.r;
import y7.p;
@kotlin.coroutines.jvm.internal.f(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", l = {54, 55}, m = "invokeSuspend")
/* loaded from: classes.dex */
final class WindowInfoTrackerImpl$windowLayoutInfo$1 extends k implements p<l8.c<? super WindowLayoutInfo>, q7.d<? super r>, Object> {
    final /* synthetic */ Activity $activity;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WindowInfoTrackerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInfoTrackerImpl$windowLayoutInfo$1(WindowInfoTrackerImpl windowInfoTrackerImpl, Activity activity, q7.d<? super WindowInfoTrackerImpl$windowLayoutInfo$1> dVar) {
        super(2, dVar);
        this.this$0 = windowInfoTrackerImpl;
        this.$activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invokeSuspend$lambda-0  reason: not valid java name */
    public static final void m7invokeSuspend$lambda0(k8.d dVar, WindowLayoutInfo info) {
        kotlin.jvm.internal.k.d(info, "info");
        dVar.c(info);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final q7.d<r> create(Object obj, q7.d<?> dVar) {
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1 = new WindowInfoTrackerImpl$windowLayoutInfo$1(this.this$0, this.$activity, dVar);
        windowInfoTrackerImpl$windowLayoutInfo$1.L$0 = obj;
        return windowInfoTrackerImpl$windowLayoutInfo$1;
    }

    @Override // y7.p
    public final Object invoke(l8.c<? super WindowLayoutInfo> cVar, q7.d<? super r> dVar) {
        return ((WindowInfoTrackerImpl$windowLayoutInfo$1) create(cVar, dVar)).invokeSuspend(r.f12379a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:17:0x0064, B:21:0x0076, B:23:0x007e), top: B:35:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0093 -> B:35:0x0064). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object c10;
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1;
        WindowBackend windowBackend;
        l8.c cVar;
        w0.a<WindowLayoutInfo> aVar;
        WindowBackend windowBackend2;
        k8.e it;
        WindowBackend windowBackend3;
        Object a10;
        c10 = r7.d.c();
        int i10 = this.label;
        try {
            try {
                if (i10 == 0) {
                    l.b(obj);
                    cVar = (l8.c) this.L$0;
                    final k8.d b10 = k8.f.b(10, k8.a.DROP_OLDEST, null, 4, null);
                    aVar = new w0.a() { // from class: androidx.window.layout.f
                        @Override // w0.a
                        public final void accept(Object obj2) {
                            WindowInfoTrackerImpl$windowLayoutInfo$1.m7invokeSuspend$lambda0(k8.d.this, (WindowLayoutInfo) obj2);
                        }
                    };
                    windowBackend2 = this.this$0.windowBackend;
                    windowBackend2.registerLayoutChangeCallback(this.$activity, new h(), aVar);
                    it = b10.iterator();
                } else if (i10 == 1) {
                    it = (k8.e) this.L$2;
                    aVar = (w0.a) this.L$1;
                    l8.c cVar2 = (l8.c) this.L$0;
                    l.b(obj);
                    l8.c cVar3 = cVar2;
                    windowInfoTrackerImpl$windowLayoutInfo$1 = this;
                    if (!((Boolean) obj).booleanValue()) {
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$0 = cVar3;
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$1 = aVar;
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$2 = it;
                        windowInfoTrackerImpl$windowLayoutInfo$1.label = 2;
                        if (cVar3.emit((WindowLayoutInfo) it.next(), windowInfoTrackerImpl$windowLayoutInfo$1) == c10) {
                            return c10;
                        }
                        cVar = cVar3;
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$0 = cVar;
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$1 = aVar;
                        windowInfoTrackerImpl$windowLayoutInfo$1.L$2 = it;
                        windowInfoTrackerImpl$windowLayoutInfo$1.label = 1;
                        a10 = it.a(windowInfoTrackerImpl$windowLayoutInfo$1);
                        if (a10 != c10) {
                            return c10;
                        }
                        cVar3 = cVar;
                        obj = a10;
                        if (!((Boolean) obj).booleanValue()) {
                            windowBackend3 = windowInfoTrackerImpl$windowLayoutInfo$1.this$0.windowBackend;
                            windowBackend3.unregisterLayoutChangeCallback(aVar);
                            return r.f12379a;
                        }
                    }
                } else if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    it = (k8.e) this.L$2;
                    aVar = (w0.a) this.L$1;
                    l8.c cVar4 = (l8.c) this.L$0;
                    l.b(obj);
                    cVar = cVar4;
                }
                windowInfoTrackerImpl$windowLayoutInfo$1.L$0 = cVar;
                windowInfoTrackerImpl$windowLayoutInfo$1.L$1 = aVar;
                windowInfoTrackerImpl$windowLayoutInfo$1.L$2 = it;
                windowInfoTrackerImpl$windowLayoutInfo$1.label = 1;
                a10 = it.a(windowInfoTrackerImpl$windowLayoutInfo$1);
                if (a10 != c10) {
                }
            } catch (Throwable th) {
                th = th;
                windowBackend = windowInfoTrackerImpl$windowLayoutInfo$1.this$0.windowBackend;
                windowBackend.unregisterLayoutChangeCallback(aVar);
                throw th;
            }
            windowInfoTrackerImpl$windowLayoutInfo$1 = this;
        } catch (Throwable th2) {
            th = th2;
            windowInfoTrackerImpl$windowLayoutInfo$1 = this;
        }
    }
}
