package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: niw  reason: default package */
/* loaded from: classes.dex */
public final class niw extends niu {
    private final nix e;

    public niw(String str, boolean z, nix nixVar) {
        super(str, z, nixVar);
        hgz.ak(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        a.x(nixVar, "marshaller");
        this.e = nixVar;
    }

    @Override // defpackage.niu
    public final Object a(byte[] bArr) {
        return this.e.a(bArr);
    }

    @Override // defpackage.niu
    public final byte[] b(Object obj) {
        byte[] b = this.e.b(obj);
        a.x(b, "null marshaller.toAsciiString()");
        return b;
    }
}
