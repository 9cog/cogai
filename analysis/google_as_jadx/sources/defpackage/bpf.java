package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bpf  reason: default package */
/* loaded from: classes.dex */
public final class bpf {
    public int a;
    public lhz b;
    public lhz c;
    public Optional d;
    public byte e;
    private String f;
    private float g;

    public bpf() {
        throw null;
    }

    public final bpg a() {
        String str;
        if (this.b == null) {
            this.b = lmi.a;
        }
        if (this.c == null) {
            this.c = lmi.a;
        }
        if (this.e == 3 && (str = this.f) != null) {
            return new bpg(str, this.g, this.a, this.b, this.c, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f == null) {
            sb.append(" entity");
        }
        if ((this.e & 1) == 0) {
            sb.append(" score");
        }
        if ((this.e & 2) == 0) {
            sb.append(" probeSliceId");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(String str) {
        if (str != null) {
            this.f = str;
            return;
        }
        throw new NullPointerException("Null entity");
    }

    public final void c(float f) {
        this.g = f;
        this.e = (byte) (this.e | 1);
    }

    public bpf(byte[] bArr) {
        this.d = Optional.empty();
    }
}
