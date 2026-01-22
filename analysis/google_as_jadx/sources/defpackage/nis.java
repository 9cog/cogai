package defpackage;
/* compiled from: PG */
/* renamed from: nis  reason: default package */
/* loaded from: classes.dex */
public final class nis extends niu {
    private final ftc e;

    public nis(ftc ftcVar) {
        super("grpc-status-details-bin", false, ftcVar);
        hgz.ak(true, "Binary header is named %s. It must end with %s", "grpc-status-details-bin", "-bin");
        hgz.ab(true, "empty key name");
        this.e = ftcVar;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [mpk, java.lang.Object] */
    @Override // defpackage.niu
    public final Object a(byte[] bArr) {
        try {
            return this.e.a.getParserForType().h(bArr, oam.a);
        } catch (mor e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.niu
    public final byte[] b(Object obj) {
        return ((mpk) obj).toByteArray();
    }
}
