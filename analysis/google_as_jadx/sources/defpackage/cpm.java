package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cpm  reason: default package */
/* loaded from: classes.dex */
public final class cpm {
    public long a;
    public byte b;
    public Object c;
    public Object d;

    public cpm() {
        throw null;
    }

    public final cpo a() {
        Object obj;
        if (this.b == 1 && (obj = this.c) != null) {
            return new cpo((cpn) obj, (Optional) this.d, this.a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" choiceType");
        }
        if (this.b == 0) {
            sb.append(" timestamp");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(cpn cpnVar) {
        if (cpnVar != null) {
            this.c = cpnVar;
            return;
        }
        throw new NullPointerException("Null choiceType");
    }

    public final void c(Optional optional) {
        if (optional != null) {
            this.d = optional;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final void d(long j) {
        this.a = j;
        this.b = (byte) 1;
    }

    public final void e(String str) {
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null className");
    }

    public final void f(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final void g(long j) {
        this.a = j;
        this.b = (byte) (this.b | 1);
    }

    public cpm(char[] cArr) {
    }

    public cpm(byte[] bArr) {
        this.d = Optional.empty();
    }
}
