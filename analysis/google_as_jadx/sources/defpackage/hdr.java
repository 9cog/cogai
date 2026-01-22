package defpackage;
/* compiled from: PG */
/* renamed from: hdr  reason: default package */
/* loaded from: classes.dex */
public final class hdr {
    public Cfor a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private byte g;

    public final hds a() {
        Cfor cfor;
        if (this.g == 31 && (cfor = this.a) != null) {
            return new hds(this.b, this.c, this.d, this.e, cfor, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" visualCortexEnabled");
        }
        if ((this.g & 2) == 0) {
            sb.append(" shouldTrackViewHierarchy");
        }
        if ((this.g & 4) == 0) {
            sb.append(" shouldProvideFakeContents");
        }
        if ((this.g & 8) == 0) {
            sb.append(" screenContentRelaxedMatchingEnabled");
        }
        if (this.a == null) {
            sb.append(" fakeScreenContents");
        }
        if ((this.g & 16) == 0) {
            sb.append(" allowlistAllApps");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.f = z;
        this.g = (byte) (this.g | 16);
    }

    public final void c(boolean z) {
        this.e = z;
        this.g = (byte) (this.g | 8);
    }

    public final void d(boolean z) {
        this.d = z;
        this.g = (byte) (this.g | 4);
    }

    public final void e(boolean z) {
        this.c = z;
        this.g = (byte) (this.g | 2);
    }

    public final void f(boolean z) {
        this.b = z;
        this.g = (byte) (this.g | 1);
    }
}
