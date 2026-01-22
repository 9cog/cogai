package defpackage;

import android.content.ComponentName;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.stream.Collectors;
/* compiled from: PG */
/* renamed from: bxu  reason: default package */
/* loaded from: classes.dex */
public final class bxu {
    public final Instant a;
    public final ComponentName b;
    public final Optional c;
    public final lgq d;
    private final String e;
    private final String f;

    public bxu() {
        throw null;
    }

    public final bxu a(bqi bqiVar) {
        dgg dggVar = new dgg(null, null, null);
        dggVar.k(this.b);
        dggVar.a = Optional.of(bqiVar);
        dggVar.j(this.a);
        dggVar.m(this.d);
        dggVar.n(this.f);
        dggVar.l(this.e);
        return dggVar.i();
    }

    public final Boolean b(bxu bxuVar) {
        ComponentName componentName = this.b;
        boolean z = false;
        if (componentName != null && componentName.equals(bxuVar.b)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bxu) {
            bxu bxuVar = (bxu) obj;
            if (this.a.equals(bxuVar.a) && this.b.equals(bxuVar.b) && this.c.equals(bxuVar.c) && hie.T(this.d, bxuVar.d) && this.e.equals(bxuVar.e) && this.f.equals(bxuVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        return this.f.hashCode() ^ (((hashCode * 1000003) ^ this.e.hashCode()) * 1000003);
    }

    public final String toString() {
        return String.format("[%s] Package: %s\n%s", dys.a(this.a.toEpochMilli()), this.b, Collection.EL.stream(this.d).map(new bxr(1)).collect(Collectors.joining("\n")));
    }

    public bxu(Instant instant, ComponentName componentName, Optional optional, lgq lgqVar, String str, String str2) {
        this.a = instant;
        this.b = componentName;
        this.c = optional;
        this.d = lgqVar;
        this.e = str;
        this.f = str2;
    }
}
