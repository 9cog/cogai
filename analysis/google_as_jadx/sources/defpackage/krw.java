package defpackage;
/* compiled from: PG */
/* renamed from: krw  reason: default package */
/* loaded from: classes.dex */
public final class krw extends krr {
    @ksp(a = "aud")
    public Object audience;
    @ksp(a = "exp")
    private Long expirationTimeSeconds;
    @ksp(a = "iat")
    public Long issuedAtTimeSeconds;
    @ksp(a = "iss")
    public String issuer;
    @ksp(a = "jti")
    private String jwtId;
    @ksp(a = "nbf")
    private Long notBeforeTimeSeconds;
    @ksp(a = "sub")
    private String subject;
    @ksp(a = "typ")
    public String type;

    @Override // defpackage.krr, defpackage.kso
    public final /* synthetic */ void c(String str, Object obj) {
        super.c(str, obj);
    }

    @Override // defpackage.krr, defpackage.kso, java.util.AbstractMap
    /* renamed from: e */
    public final krw clone() {
        return (krw) super.clone();
    }

    public final void f(String str, Object obj) {
        super.c(str, obj);
    }
}
