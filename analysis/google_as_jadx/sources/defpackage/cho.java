package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cho  reason: default package */
/* loaded from: classes.dex */
public final class cho extends chm {
    public Optional a;
    private chq b;
    private String c;
    private int d;
    private boolean e;
    private Optional f;
    private Optional g;
    private byte h;

    public cho() {
        throw null;
    }

    @Override // defpackage.chc
    public final /* bridge */ /* synthetic */ void a(chq chqVar) {
        if (chqVar != null) {
            this.b = chqVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public final chp b() {
        chq chqVar;
        String str;
        if (this.h == 3 && (chqVar = this.b) != null && (str = this.c) != null) {
            return new chp(chqVar, str, this.d, this.e, this.f, this.a, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" text");
        }
        if ((this.h & 1) == 0) {
            sb.append(" id");
        }
        if ((this.h & 2) == 0) {
            sb.append(" isPartial");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void c(Optional optional) {
        if (optional != null) {
            this.f = optional;
            return;
        }
        throw new NullPointerException("Null captionStyleSegments");
    }

    public final void d(boolean z) {
        this.e = z;
        this.h = (byte) (this.h | 2);
    }

    public final void e(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null text");
    }

    public final void f(int i) {
        this.d = i;
        this.h = (byte) (this.h | 1);
    }

    public final void g(Optional optional) {
        if (optional != null) {
            this.g = optional;
            return;
        }
        throw new NullPointerException("Null language");
    }

    public cho(byte[] bArr) {
        this.f = Optional.empty();
        this.a = Optional.empty();
        this.g = Optional.empty();
    }
}
