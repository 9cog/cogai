package defpackage;

import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hdg  reason: default package */
/* loaded from: classes.dex */
public final class hdg implements bqj {
    public final bqi a;
    public final brb b;
    public bqz d;
    private final bqi g;
    public final dyy c = new dyy();
    public Set e = new HashSet();
    public Set f = new HashSet();

    public hdg(bqi bqiVar, bqi bqiVar2, brb brbVar, bqz bqzVar) {
        this.a = bqiVar;
        this.g = bqiVar2;
        this.d = bqzVar;
        this.b = brbVar;
    }

    public final long a() {
        bqz bqzVar = this.d;
        if (bqzVar != null) {
            return bqzVar.b;
        }
        return this.b.r();
    }

    public final String b() {
        return this.a.b();
    }

    public final String c() {
        bqi bqiVar = this.g;
        if (bqiVar == null) {
            return null;
        }
        return bqiVar.b();
    }

    public final String d() {
        bqz bqzVar = this.d;
        if (bqzVar != null) {
            return bqzVar.a;
        }
        return null;
    }

    public final void e(bqi bqiVar) {
        this.f.add(bqiVar);
        this.e.add(bqiVar.b());
    }

    public final void f(bqi bqiVar) {
        this.f.remove(bqiVar);
        this.e.remove(bqiVar.b());
    }

    public final String toString() {
        return this.a.b();
    }
}
