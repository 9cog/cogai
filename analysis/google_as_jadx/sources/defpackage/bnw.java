package defpackage;

import j$.util.Collection;
import j$.util.Optional;
import j$.util.stream.Stream;
/* compiled from: PG */
/* renamed from: bnw  reason: default package */
/* loaded from: classes.dex */
public final class bnw extends bol {
    public final Optional a;
    public final lgy b;
    public volatile transient lgq c;
    private volatile transient boolean e;
    private volatile transient boolean f;
    private volatile transient lgq g;

    public bnw(Optional optional, lgy lgyVar) {
        if (optional != null) {
            this.a = optional;
            if (lgyVar != null) {
                this.b = lgyVar;
                return;
            }
            throw new NullPointerException("Null evaluations");
        }
        throw new NullPointerException("Null obscuredLogString");
    }

    @Override // defpackage.bol
    public final lgy a() {
        return this.b;
    }

    @Override // defpackage.bol
    public final Optional b() {
        return this.a;
    }

    @Override // defpackage.bol
    public final lgq c() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    Stream map = Collection.EL.stream(this.b.entrySet()).filter(new bok(1)).sorted(new boj(0)).map(new boi());
                    int i = lgq.d;
                    this.g = (lgq) map.collect(led.a);
                    if (this.g == null) {
                        throw new NullPointerException("recommendedCandidatesSortedByRank() cannot return null");
                    }
                }
            }
        }
        return this.g;
    }

    @Override // defpackage.bol
    public final boolean d() {
        if (!this.f) {
            synchronized (this) {
                if (!this.f) {
                    this.e = Collection.EL.stream(this.b.values()).anyMatch(new bok(0));
                    this.f = true;
                }
            }
        }
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bol) {
            bol bolVar = (bol) obj;
            if (this.a.equals(bolVar.b()) && hie.L(this.b, bolVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.a.toString();
        String J = hie.J(this.b);
        return "CandidateEvaluations{obscuredLogString=" + obj + ", evaluations=" + J + "}";
    }
}
