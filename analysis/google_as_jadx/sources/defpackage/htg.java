package defpackage;

import android.graphics.Bitmap;
import java.util.List;
/* compiled from: PG */
/* renamed from: htg  reason: default package */
/* loaded from: classes.dex */
public final class htg {
    public Object a;
    public Object b;
    public Object c;
    private long d;
    private byte e;

    public final hth a() {
        if (this.e == 1) {
            Object obj = this.a;
            Object obj2 = this.b;
            return new hth((Bitmap) obj, (gsc) obj2, (htk) this.c, this.d);
        }
        throw new IllegalStateException("Missing required properties: timestampMillis");
    }

    public final void b(long j) {
        this.d = j;
        this.e = (byte) 1;
    }

    public final bqy c() {
        Object obj;
        Object obj2;
        if (this.e == 1 && (obj = this.c) != null && (obj2 = this.b) != null) {
            return new bqy((lgq) obj, (String) obj2, (bqu) this.a, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" updates");
        }
        if (this.b == null) {
            sb.append(" sessionId");
        }
        if (this.e == 0) {
            sb.append(" timestampMillis");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void d(long j) {
        this.d = j;
        this.e = (byte) 1;
    }

    public final void e(List list) {
        this.c = lgq.j(list);
    }
}
