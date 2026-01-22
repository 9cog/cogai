package defpackage;

import java.io.ByteArrayInputStream;
/* compiled from: PG */
/* renamed from: niv  reason: default package */
/* loaded from: classes.dex */
public final class niv extends niu {
    private final nit e;

    public niv(nit nitVar) {
        super("writeable-file-bin", false, nitVar);
        hgz.ak(true, "Binary header is named %s. It must end with %s", "writeable-file-bin", "-bin");
        hgz.ab(true, "empty key name");
        this.e = nitVar;
    }

    @Override // defpackage.niu
    public final Object a(byte[] bArr) {
        return this.e.b(new ByteArrayInputStream(bArr));
    }

    @Override // defpackage.niu
    public final byte[] b(Object obj) {
        return niy.h(this.e.a(obj));
    }

    @Override // defpackage.niu
    public final boolean c() {
        return true;
    }
}
