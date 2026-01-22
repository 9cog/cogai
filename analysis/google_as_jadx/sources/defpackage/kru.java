package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: kru  reason: default package */
/* loaded from: classes.dex */
public final class kru extends krv {
    @ksp(a = "alg")
    public String algorithm;
    @ksp(a = "crit")
    private List critical;
    @ksp(a = "jwk")
    private String jwk;
    @ksp(a = "jku")
    private String jwkUrl;
    @ksp(a = "kid")
    private String keyId;
    @ksp(a = "x5c")
    private ArrayList x509Certificates;
    @ksp(a = "x5t")
    private String x509Thumbprint;
    @ksp(a = "x5u")
    private String x509Url;

    @Override // defpackage.krv, defpackage.krr, defpackage.kso
    public final /* synthetic */ void c(String str, Object obj) {
        super.d(str, obj);
    }

    @Override // defpackage.krv, defpackage.krr
    public final /* synthetic */ void d(String str, Object obj) {
        super.d(str, obj);
    }

    @Override // defpackage.krv
    /* renamed from: e */
    public final kru f() {
        return (kru) super.clone();
    }

    @Override // defpackage.krv
    public final /* synthetic */ void g(String str, Object obj) {
        super.d(str, obj);
    }
}
