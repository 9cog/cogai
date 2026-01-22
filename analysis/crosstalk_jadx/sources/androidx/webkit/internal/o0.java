package androidx.webkit.internal;

import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
/* loaded from: classes.dex */
public class o0 extends b2.b {

    /* renamed from: a  reason: collision with root package name */
    private JsReplyProxyBoundaryInterface f5416a;

    /* loaded from: classes.dex */
    class a implements Callable<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JsReplyProxyBoundaryInterface f5417a;

        a(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
            this.f5417a = jsReplyProxyBoundaryInterface;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return new o0(this.f5417a);
        }
    }

    public o0(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.f5416a = jsReplyProxyBoundaryInterface;
    }

    public static o0 c(InvocationHandler invocationHandler) {
        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) q9.a.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (o0) jsReplyProxyBoundaryInterface.getOrCreatePeer(new a(jsReplyProxyBoundaryInterface));
    }

    @Override // b2.b
    public void a(String str) {
        if (!g1.V.d()) {
            throw g1.a();
        }
        this.f5416a.postMessage(str);
    }

    @Override // b2.b
    public void b(byte[] bArr) {
        Objects.requireNonNull(bArr, "ArrayBuffer must be non-null");
        if (!g1.C.d()) {
            throw g1.a();
        }
        this.f5416a.postMessageWithPayload(q9.a.c(new b1(bArr)));
    }
}
