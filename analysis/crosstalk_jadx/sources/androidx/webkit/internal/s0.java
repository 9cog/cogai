package androidx.webkit.internal;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
/* loaded from: classes.dex */
public class s0 extends b2.g {

    /* renamed from: a  reason: collision with root package name */
    private ScriptHandlerBoundaryInterface f5422a;

    private s0(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.f5422a = scriptHandlerBoundaryInterface;
    }

    public static s0 b(InvocationHandler invocationHandler) {
        return new s0((ScriptHandlerBoundaryInterface) q9.a.a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }

    @Override // b2.g
    public void a() {
        this.f5422a.remove();
    }
}
