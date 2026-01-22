package defpackage;
/* compiled from: PG */
/* renamed from: huv  reason: default package */
/* loaded from: classes.dex */
public final class huv {
    public kzi a;
    public kzi b;
    public kzi c;
    public kzi d;
    public boolean e;
    public byte f;
    public int g;
    private String h;
    private kzi i;
    private kzi j;
    private kzi k;
    private long l;

    public huv() {
        throw null;
    }

    public final huw a() {
        String str;
        int i;
        if (this.f == 15 && (str = this.h) != null && (i = this.g) != 0) {
            return new huw(str, this.i, this.j, this.a, this.b, this.k, this.c, this.d, this.l, i, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.h == null) {
            sb.append(" groupName");
        }
        if ((this.f & 1) == 0) {
            sb.append(" groupSizeBytes");
        }
        if ((this.f & 2) == 0) {
            sb.append(" groupSizeBytesLong");
        }
        if (this.g == 0) {
            sb.append(" showNotifications");
        }
        if ((this.f & 4) == 0) {
            sb.append(" preserveZipDirectories");
        }
        if ((this.f & 8) == 0) {
            sb.append(" verifyIsolatedStructure");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(String str) {
        if (str != null) {
            this.h = str;
            return;
        }
        throw new NullPointerException("Null groupName");
    }

    public final void c(long j) {
        this.l = j;
        this.f = (byte) (this.f | 2);
    }

    public huv(byte[] bArr) {
        kyi kyiVar = kyi.a;
        this.i = kyiVar;
        this.j = kyiVar;
        this.a = kyiVar;
        this.b = kyiVar;
        this.k = kyiVar;
        this.c = kyiVar;
        this.d = kyiVar;
    }
}
