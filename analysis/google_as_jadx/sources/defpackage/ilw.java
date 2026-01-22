package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: ilw  reason: default package */
/* loaded from: classes.dex */
public final class ilw {
    public Object a;
    private Object b;

    public final ilx a() {
        Object obj = this.a;
        if (obj != null) {
            this.b = ((lgu) obj).b();
        } else if (this.b == null) {
            this.b = lmh.a;
        }
        return new ilx((lgy) this.b);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    public final lgu b() {
        if (this.a == null) {
            if (this.b == null) {
                this.a = new lgu();
            } else {
                lgu lguVar = new lgu();
                this.a = lguVar;
                lguVar.f(this.b);
                this.b = null;
            }
        }
        return (lgu) this.a;
    }

    public final void c(Map map) {
        b().f(map);
    }

    public final iiq d() {
        Object obj;
        Object obj2 = this.a;
        if (obj2 != null && (obj = this.b) != null) {
            return new iiq((hfc) obj2, (lgq) obj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" extraHandler");
        }
        if (this.b == null) {
            sb.append(" indexSpecs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void e(lgq lgqVar) {
        if (lgqVar != null) {
            this.b = lgqVar;
            return;
        }
        throw new NullPointerException("Null indexSpecs");
    }

    public final gwz f() {
        Object obj;
        Object obj2 = this.b;
        if (obj2 != null && (obj = this.a) != null) {
            return new gwz((String) obj2, (String) obj);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" contactName");
        }
        if (this.a == null) {
            sb.append(" title");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void g(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null contactName");
    }

    public final void h(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null title");
    }
}
