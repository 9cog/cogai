package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: img  reason: default package */
/* loaded from: classes.dex */
public final class img {
    public Object a;
    private boolean b;
    private byte c;

    public final imh a() {
        Object obj;
        if (this.c == 1 && (obj = this.a) != null) {
            return new iku((imf) obj, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" constraints");
        }
        if (this.c == 0) {
            sb.append(" runInForeground");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.b = z;
        this.c = (byte) 1;
    }

    public final hxp c() {
        if (this.a == null) {
            this.a = lmi.a;
        }
        if (this.c == 1) {
            return new hxp(this.b, (lhz) this.a);
        }
        throw new IllegalStateException("Missing required properties: requireUnmeteredNetwork");
    }

    public final void d(boolean z) {
        this.b = z;
        this.c = (byte) 1;
    }

    public final void e(Set set) {
        this.a = lhz.G(set);
    }

    public final cal f() {
        Object obj;
        if (this.c == 1 && (obj = this.a) != null) {
            return new cal((lgy) obj, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" scores");
        }
        if (this.c == 0) {
            sb.append(" matchesLabel");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void g(boolean z) {
        this.b = z;
        this.c = (byte) 1;
    }

    public final void h(lgy lgyVar) {
        if (lgyVar != null) {
            this.a = lgyVar;
            return;
        }
        throw new NullPointerException("Null scores");
    }
}
