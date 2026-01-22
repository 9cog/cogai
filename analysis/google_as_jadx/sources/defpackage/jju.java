package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: jju  reason: default package */
/* loaded from: classes.dex */
public final class jju {
    public int a;
    public Object b;

    public jju() {
    }

    public static /* synthetic */ void c(AtomicBoolean atomicBoolean, qo qoVar, ofi ofiVar) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            qoVar.c(ofiVar.a());
        } catch (Throwable th) {
            qoVar.d(th);
        }
    }

    public final jjv a() {
        int i;
        Object obj = this.b;
        if (obj != null && (i = this.a) != 0) {
            return new jjv((lgq) obj, i);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" records");
        }
        if (this.a == 0) {
            sb.append(" status");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.b = lgqVar;
            return;
        }
        throw new NullPointerException("Null records");
    }

    public jju(byte[] bArr) {
        this.a = 3;
    }

    public jju(byte[] bArr, byte[] bArr2) {
        this.a = Integer.MAX_VALUE;
    }
}
