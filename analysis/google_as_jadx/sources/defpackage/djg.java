package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: djg  reason: default package */
/* loaded from: classes.dex */
public final class djg {
    public CharSequence a;
    public Optional b;
    private Optional c;
    private int d;
    private Optional e;
    private byte f;

    public djg() {
        throw null;
    }

    public final djh a() {
        CharSequence charSequence;
        if (this.f == 1 && (charSequence = this.a) != null) {
            return new djh(charSequence, this.c, this.d, this.e, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" text");
        }
        if (this.f == 0) {
            sb.append(" textGravity");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(Optional optional) {
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null language");
    }

    public final void c(Optional optional) {
        if (optional != null) {
            this.e = optional;
            return;
        }
        throw new NullPointerException("Null playbackProgress");
    }

    public final void d(int i) {
        this.d = i;
        this.f = (byte) 1;
    }

    public djg(byte[] bArr) {
        this.c = Optional.empty();
        this.e = Optional.empty();
        this.b = Optional.empty();
    }

    public djg(djh djhVar) {
        this.c = Optional.empty();
        this.e = Optional.empty();
        this.b = Optional.empty();
        this.a = djhVar.a;
        this.c = djhVar.b;
        this.d = djhVar.c;
        this.e = djhVar.d;
        this.b = djhVar.e;
        this.f = (byte) 1;
    }
}
