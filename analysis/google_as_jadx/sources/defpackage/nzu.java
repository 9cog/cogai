package defpackage;
/* compiled from: PG */
/* renamed from: nzu  reason: default package */
/* loaded from: classes.dex */
public enum nzu {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");
    
    final String f;

    nzu(String str) {
        this.f = str;
    }
}
