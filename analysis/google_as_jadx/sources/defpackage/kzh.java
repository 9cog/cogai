package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: kzh  reason: default package */
/* loaded from: classes.dex */
public final class kzh {
    private final String a;
    private final kzg b;
    private kzg c;
    private boolean d;

    public kzh(String str) {
        kzg kzgVar = new kzg();
        this.b = kzgVar;
        this.c = kzgVar;
        this.d = false;
        hgz.at(str);
        this.a = str;
    }

    private final kzg h() {
        kzg kzgVar = new kzg();
        this.c.c = kzgVar;
        this.c = kzgVar;
        return kzgVar;
    }

    public final void a(Object obj) {
        h().b = obj;
    }

    public final void b(String str, Object obj) {
        kzg h = h();
        h.b = obj;
        h.a = str;
    }

    public final void c(String str, Object obj) {
        kzf kzfVar = new kzf();
        this.c.c = kzfVar;
        this.c = kzfVar;
        kzfVar.b = obj;
        kzfVar.a = str;
    }

    public final void d() {
        this.d = true;
    }

    public final void e(String str, int i) {
        c(str, String.valueOf(i));
    }

    public final void f(String str, long j) {
        c(str, String.valueOf(j));
    }

    public final void g(String str, boolean z) {
        c(str, String.valueOf(z));
    }

    public final String toString() {
        boolean z = this.d;
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        String str = "";
        for (kzg kzgVar = this.b.c; kzgVar != null; kzgVar = kzgVar.c) {
            boolean z2 = kzgVar instanceof kzf;
            Object obj = kzgVar.b;
            if (z2 || obj != null || !z) {
                sb.append(str);
                String str2 = kzgVar.a;
                if (str2 != null) {
                    sb.append(str2);
                    sb.append('=');
                }
                if (obj != null && obj.getClass().isArray()) {
                    String deepToString = Arrays.deepToString(new Object[]{obj});
                    sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                } else {
                    sb.append(obj);
                }
                str = ", ";
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
