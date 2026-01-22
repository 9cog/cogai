package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bqb  reason: default package */
/* loaded from: classes.dex */
public final class bqb {
    public lgq a;
    public Object b;
    private int c;
    private int d;
    private String e;
    private lgq f;
    private Bundle g;
    private byte h;

    public final bqc a() {
        String str;
        lgq lgqVar;
        lgq lgqVar2;
        Bundle bundle;
        if (this.h == 3 && (str = this.e) != null && (lgqVar = this.f) != null && (lgqVar2 = this.a) != null && (bundle = this.g) != null) {
            return new bqc(this.c, this.d, str, lgqVar, lgqVar2, this.b, bundle);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.h & 1) == 0) {
            sb.append(" startIndex");
        }
        if ((this.h & 2) == 0) {
            sb.append(" endIndex");
        }
        if (this.e == null) {
            sb.append(" id");
        }
        if (this.f == null) {
            sb.append(" entityConfidence");
        }
        if (this.a == null) {
            sb.append(" hiddenEntityConfidence");
        }
        if (this.g == null) {
            sb.append(" extras");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(int i) {
        this.d = i;
        this.h = (byte) (this.h | 2);
    }

    public final void c(lgq lgqVar) {
        if (lgqVar != null) {
            this.f = lgqVar;
            return;
        }
        throw new NullPointerException("Null entityConfidence");
    }

    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.g = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void e(String str) {
        if (str != null) {
            this.e = str;
            return;
        }
        throw new NullPointerException("Null id");
    }

    public final void f(int i) {
        this.c = i;
        this.h = (byte) (this.h | 1);
    }
}
