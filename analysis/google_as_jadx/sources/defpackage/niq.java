package defpackage;

import java.nio.charset.StandardCharsets;
/* compiled from: PG */
/* renamed from: niq  reason: default package */
/* loaded from: classes.dex */
public final class niq extends niu {
    private final nir e;

    public niq(String str, nir nirVar) {
        super(str, false, nirVar);
        hgz.ak(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        a.x(nirVar, "marshaller");
        this.e = nirVar;
    }

    @Override // defpackage.niu
    public final Object a(byte[] bArr) {
        return this.e.a(new String(bArr, StandardCharsets.US_ASCII));
    }

    @Override // defpackage.niu
    public final byte[] b(Object obj) {
        String b = this.e.b(obj);
        a.x(b, "null marshaller.toAsciiString()");
        return b.getBytes(StandardCharsets.US_ASCII);
    }
}
