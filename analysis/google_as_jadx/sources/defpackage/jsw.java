package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jsw  reason: default package */
/* loaded from: classes.dex */
public final class jsw {
    public byte a;
    private Optional b;
    private Optional c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    public jsw() {
        throw null;
    }

    public final jsx a() {
        boolean z;
        if (b() != 1 && b() != 2) {
            z = false;
        } else {
            z = true;
        }
        hgz.an(z, "Invalid channelCount");
        if (this.a != 31) {
            StringBuilder sb = new StringBuilder();
            if ((1 & this.a) == 0) {
                sb.append(" samplingRate");
            }
            if ((2 & this.a) == 0) {
                sb.append(" channelCount");
            }
            if ((this.a & 4) == 0) {
                sb.append(" encoding");
            }
            if ((this.a & 8) == 0) {
                sb.append(" isFromMic");
            }
            if ((this.a & 16) == 0) {
                sb.append(" enableFastTranscription");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        return new jsx(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public final int b() {
        if ((this.a & 2) != 0) {
            return this.e;
        }
        throw new IllegalStateException("Property \"channelCount\" has not been set");
    }

    public final void c(int i) {
        this.e = i;
        this.a = (byte) (this.a | 2);
    }

    public final void d(int i) {
        this.f = i;
        this.a = (byte) (this.a | 4);
    }

    public final void e(Optional optional) {
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null fileDescriptor");
    }

    public final void f(boolean z) {
        this.g = z;
        this.a = (byte) (this.a | 8);
    }

    public final void g(int i) {
        this.d = i;
        this.a = (byte) (this.a | 1);
    }

    public final void h(Optional optional) {
        if (optional != null) {
            this.b = optional;
            return;
        }
        throw new NullPointerException("Null uri");
    }

    public jsw(byte[] bArr) {
        this.b = Optional.empty();
        this.c = Optional.empty();
    }
}
