package defpackage;

import java.io.File;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: iya  reason: default package */
/* loaded from: classes.dex */
public final class iya {
    public final String a;
    public final File b;
    public final String c;
    public final ixx d;
    public final iyk e;
    final boolean g;
    final boolean h;
    private final iyh l;
    private ixz n;
    public final lit f = new ldv();
    int i = 0;
    private boolean m = false;
    public ixy j = null;
    public int k = -1;

    public iya(iyh iyhVar, String str, File file, String str2, ixx ixxVar, iyk iykVar) {
        this.n = ixz.WIFI_ONLY;
        this.a = str;
        this.b = file;
        this.c = str2;
        this.d = ixxVar;
        this.l = iyhVar;
        this.e = iykVar;
        boolean a = ixv.a(str);
        this.g = a;
        boolean g = g(str);
        this.h = g;
        if (!g && !a) {
            return;
        }
        this.n = ixz.NONE;
    }

    public static boolean g(String str) {
        return str.startsWith("file:");
    }

    public final synchronized ixz a() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void d() {
        this.m = true;
    }

    public final boolean e() {
        return this.l.l(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iya)) {
            return false;
        }
        iya iyaVar = (iya) obj;
        if (!a.m(this.a, iyaVar.a) || !a.m(this.b, iyaVar.b) || !a.m(this.c, iyaVar.c) || !a.m(this.n, iyaVar.n) || this.m != iyaVar.m) {
            return false;
        }
        return true;
    }

    public final synchronized boolean f() {
        return this.m;
    }

    public final void h(ixz ixzVar) {
        if (!this.h && !this.g) {
            this.n = ixzVar;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.n, Boolean.valueOf(this.m)});
    }

    public final String toString() {
        kzh az = hgz.az(iya.class);
        az.b("", this.a);
        az.b("targetDirectory", this.b);
        az.b("fileName", this.c);
        az.b("requiredConnectivity", this.n);
        az.g("canceled", this.m);
        return az.toString();
    }
}
