package defpackage;

import android.os.Bundle;
import android.os.IBinder;
/* compiled from: PG */
/* renamed from: bqo  reason: default package */
/* loaded from: classes.dex */
public final class bqo {
    public String a;
    public Bundle b;
    public IBinder c;
    private bqh d;
    private long e;
    private byte f;

    public bqo() {
    }

    public final bqp a() {
        bqh bqhVar;
        if (this.f == 1 && (bqhVar = this.d) != null) {
            return new bqp(this.a, bqhVar, this.b, this.e, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.d == null) {
            sb.append(" activityId");
        }
        if (this.f == 0) {
            sb.append(" lastUpdateTimestampMillis");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(long j) {
        this.e = j;
        this.f = (byte) 1;
    }

    public final void c(bqh bqhVar) {
        if (bqhVar != null) {
            this.d = bqhVar;
            return;
        }
        throw new NullPointerException("Null activityId");
    }

    public bqo(bqp bqpVar) {
        this.a = bqpVar.a;
        this.d = bqpVar.b;
        this.b = bqpVar.c;
        this.e = bqpVar.d;
        this.c = bqpVar.e;
        this.f = (byte) 1;
    }
}
