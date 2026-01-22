package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: ntv  reason: default package */
/* loaded from: classes.dex */
final class ntv implements nxt {
    private InputStream a;

    public ntv(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // defpackage.nxt
    public final InputStream g() {
        InputStream inputStream = this.a;
        this.a = null;
        return inputStream;
    }
}
