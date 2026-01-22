package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: nnu  reason: default package */
/* loaded from: classes.dex */
final class nnu implements nxt {
    private InputStream a;

    public nnu(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // defpackage.nxt
    public final InputStream g() {
        InputStream inputStream = this.a;
        this.a = null;
        return inputStream;
    }
}
