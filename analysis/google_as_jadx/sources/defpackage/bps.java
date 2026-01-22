package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: bps  reason: default package */
/* loaded from: classes.dex */
public final class bps {
    public Object a;
    public Object b;
    public Object c;
    private Object d;

    public bps() {
    }

    public final bpt a() {
        Object obj;
        Object obj2;
        Object obj3 = this.d;
        if (obj3 != null && (obj = this.b) != null && (obj2 = this.c) != null) {
            return new bpt((String) obj3, (lgq) obj, this.a, (Bundle) obj2);
        }
        StringBuilder sb = new StringBuilder();
        if (this.d == null) {
            sb.append(" id");
        }
        if (this.b == null) {
            sb.append(" entityConfidence");
        }
        if (this.c == null) {
            sb.append(" extras");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.b = lgqVar;
            return;
        }
        throw new NullPointerException("Null entityConfidence");
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            this.c = bundle;
            return;
        }
        throw new NullPointerException("Null extras");
    }

    public final void d(String str) {
        if (str != null) {
            this.d = str;
            return;
        }
        throw new NullPointerException("Null id");
    }

    public final aof e() {
        Object obj = this.d;
        Object obj2 = this.a;
        return new aof((aoe) obj, (aoc) obj2, (amy) this.b, (ams) this.c);
    }

    public final void f(aoe aoeVar) {
        ogo.e(aoeVar, "type");
        this.d = aoeVar;
    }

    public bps(byte[] bArr) {
        this.d = aoe.b;
        this.a = aoc.a;
        amw amwVar = amw.a;
        amx amxVar = amx.a;
        this.b = ann.e(amwVar, amxVar, amxVar, amxVar);
        this.c = ams.a;
    }
}
