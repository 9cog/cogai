package androidx.webkit.internal;

import b2.n;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;
/* loaded from: classes.dex */
public class z0 implements WebMessageCallbackBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private final n.a f5436a;

    public z0(n.a aVar) {
        this.f5436a = aVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_CALLBACK_ON_MESSAGE"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface
    public void onMessage(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        b2.m c10 = y0.c((WebMessageBoundaryInterface) q9.a.a(WebMessageBoundaryInterface.class, invocationHandler2));
        if (c10 != null) {
            this.f5436a.onMessage(new c1(invocationHandler), c10);
        }
    }
}
