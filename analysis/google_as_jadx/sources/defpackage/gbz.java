package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.UserHandle;
/* compiled from: PG */
/* renamed from: gbz  reason: default package */
/* loaded from: classes.dex */
public final class gbz {
    public Bitmap a;
    public eka b;
    public Cfor c;
    public String d;
    public Long e;
    public Uri f;
    public Integer g;
    public String h;
    public Boolean i;
    public UserHandle j;
    public frc k;
    private String l;
    private String m;
    private int n;
    private fte o;
    private byte p;

    public gbz() {
    }

    public final gca a() {
        String str;
        String str2;
        fte fteVar;
        if (this.p == 1 && (str = this.l) != null && (str2 = this.m) != null && (fteVar = this.o) != null) {
            return new gca(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, str, str2, this.n, fteVar, this.i, this.j, this.k);
        }
        StringBuilder sb = new StringBuilder();
        if (this.l == null) {
            sb.append(" packageName");
        }
        if (this.m == null) {
            sb.append(" activityName");
        }
        if (this.p == 0) {
            sb.append(" taskId");
        }
        if (this.o == null) {
            sb.append(" overviewConfig");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(String str) {
        if (str != null) {
            this.m = str;
            return;
        }
        throw new NullPointerException("Null activityName");
    }

    public final void c(fte fteVar) {
        if (fteVar != null) {
            this.o = fteVar;
            return;
        }
        throw new NullPointerException("Null overviewConfig");
    }

    public final void d(String str) {
        if (str != null) {
            this.l = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final void e(int i) {
        this.n = i;
        this.p = (byte) 1;
    }

    public gbz(gca gcaVar) {
        this.a = gcaVar.a;
        this.b = gcaVar.b;
        this.c = gcaVar.c;
        this.d = gcaVar.d;
        this.e = gcaVar.e;
        this.f = gcaVar.f;
        this.g = gcaVar.g;
        this.h = gcaVar.h;
        this.l = gcaVar.i;
        this.m = gcaVar.j;
        this.n = gcaVar.k;
        this.o = gcaVar.l;
        this.i = gcaVar.m;
        this.j = gcaVar.n;
        this.k = gcaVar.o;
        this.p = (byte) 1;
    }
}
