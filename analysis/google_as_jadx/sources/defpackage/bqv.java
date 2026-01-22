package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: bqv  reason: default package */
/* loaded from: classes.dex */
public final class bqv {
    public bqp a;
    public String b;
    public String c;
    public String d;
    public bqi e;
    public brb f;
    public bqz g;
    public Insets h;
    public Rect i;
    private bqw j;
    private long k;
    private bqi l;
    private byte m;

    public final bqx a() {
        bqw bqwVar;
        if (this.m == 1 && (bqwVar = this.j) != null) {
            return new bqx(bqwVar, this.k, this.a, this.b, this.c, this.d, this.l, this.e, this.f, this.g, this.h, this.i);
        }
        StringBuilder sb = new StringBuilder();
        if (this.j == null) {
            sb.append(" type");
        }
        if (this.m == 0) {
            sb.append(" timestampMillis");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(long j) {
        this.k = j;
        this.m = (byte) 1;
    }

    public final void c(bqw bqwVar) {
        if (bqwVar != null) {
            this.j = bqwVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public final void d(bqi bqiVar) {
        String b;
        this.l = bqiVar;
        if (bqiVar == null) {
            b = null;
        } else {
            b = bqiVar.b();
        }
        this.c = b;
    }
}
