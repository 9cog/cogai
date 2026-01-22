package androidx.webkit.internal;

import java.lang.reflect.InvocationHandler;
import java.util.Objects;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
/* loaded from: classes.dex */
public class y0 implements WebMessageBoundaryInterface {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f5434b = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* renamed from: a  reason: collision with root package name */
    private b2.m f5435a;

    public y0(b2.m mVar) {
        this.f5435a = mVar;
    }

    public static boolean a(int i10) {
        if (i10 != 0) {
            return i10 == 1 && g1.C.d();
        }
        return true;
    }

    private static b2.n[] b(InvocationHandler[] invocationHandlerArr) {
        b2.n[] nVarArr = new b2.n[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            nVarArr[i10] = new c1(invocationHandlerArr[i10]);
        }
        return nVarArr;
    }

    public static b2.m c(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        b2.n[] b10 = b(webMessageBoundaryInterface.getPorts());
        if (g1.C.d()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) q9.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    return null;
                }
                return new b2.m(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), b10);
            }
            return new b2.m(webMessagePayloadBoundaryInterface.getAsString(), b10);
        }
        return new b2.m(webMessageBoundaryInterface.getData(), b10);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    @Deprecated
    public String getData() {
        return this.f5435a.c();
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler getMessagePayload() {
        b1 b1Var;
        int e10 = this.f5435a.e();
        if (e10 == 0) {
            b1Var = new b1(this.f5435a.c());
        } else if (e10 != 1) {
            throw new IllegalStateException("Unknown web message payload type: " + this.f5435a.e());
        } else {
            byte[] b10 = this.f5435a.b();
            Objects.requireNonNull(b10);
            b1Var = new b1(b10);
        }
        return q9.a.c(b1Var);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageBoundaryInterface
    public InvocationHandler[] getPorts() {
        b2.n[] d10 = this.f5435a.d();
        if (d10 == null) {
            return null;
        }
        InvocationHandler[] invocationHandlerArr = new InvocationHandler[d10.length];
        for (int i10 = 0; i10 < d10.length; i10++) {
            invocationHandlerArr[i10] = d10[i10].c();
        }
        return invocationHandlerArr;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return f5434b;
    }
}
