package defpackage;

import j$.time.Duration;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cec  reason: default package */
/* loaded from: classes.dex */
public final class cec {
    private chz a;
    private float b;
    private Optional c;
    private Optional d;
    private Optional e;
    private Optional f;
    private Optional g;
    private Optional h;
    private Optional i;
    private Optional j;
    private Optional k;
    private byte l;

    public cec() {
        throw null;
    }

    public final ced a() {
        chz chzVar;
        if (this.l == 1 && (chzVar = this.a) != null) {
            return new ced(chzVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" label");
        }
        if (this.l == 0) {
            sb.append(" score");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(Duration duration) {
        this.d = Optional.of(duration);
    }

    public final void c(Integer num) {
        this.k = Optional.of(num);
    }

    public final void d(Integer num) {
        this.g = Optional.of(num);
    }

    public final void e(Boolean bool) {
        this.j = Optional.of(bool);
    }

    public final void f(Boolean bool) {
        this.h = Optional.of(bool);
    }

    public final void g(chz chzVar) {
        if (chzVar != null) {
            this.a = chzVar;
            return;
        }
        throw new NullPointerException("Null label");
    }

    public final void h(Float f) {
        this.e = Optional.of(f);
    }

    public final void i(float f) {
        this.b = f;
        this.l = (byte) 1;
    }

    public final void j(Integer num) {
        this.f = Optional.of(num);
    }

    public final void k(Duration duration) {
        this.c = Optional.of(duration);
    }

    public final void l(Boolean bool) {
        this.i = Optional.of(bool);
    }

    public cec(byte[] bArr) {
        this.c = Optional.empty();
        this.d = Optional.empty();
        this.e = Optional.empty();
        this.f = Optional.empty();
        this.g = Optional.empty();
        this.h = Optional.empty();
        this.i = Optional.empty();
        this.j = Optional.empty();
        this.k = Optional.empty();
    }
}
