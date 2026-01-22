package defpackage;

import j$.util.function.IntPredicate$CC;
import j$.util.stream.IntStream;
import java.util.function.IntPredicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gyn  reason: default package */
/* loaded from: classes.dex */
public final class gyn {
    static final gyn a;
    public final lgq b;
    public final String c;

    static {
        int i = lgq.d;
        a = new gyn(lmc.a, "");
    }

    public gyn() {
        throw null;
    }

    public final boolean a(final gyn gynVar) {
        if ((!this.b.isEmpty() && ((gvs) this.b.get(0)).f) || !this.c.equals(gynVar.c)) {
            return false;
        }
        if (this.b.size() != gynVar.b.size()) {
            return false;
        }
        if (!this.b.isEmpty() && !IntStream.CC.range(0, this.b.size()).allMatch(new IntPredicate() { // from class: gym
            public final /* synthetic */ IntPredicate and(IntPredicate intPredicate) {
                return IntPredicate$CC.$default$and(this, intPredicate);
            }

            public final /* synthetic */ IntPredicate negate() {
                return IntPredicate$CC.$default$negate(this);
            }

            public final /* synthetic */ IntPredicate or(IntPredicate intPredicate) {
                return IntPredicate$CC.$default$or(this, intPredicate);
            }

            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return ((gvs) gyn.this.b.get(i)).g((gvs) gynVar.b.get(i), false);
            }
        })) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gyn) {
            gyn gynVar = (gyn) obj;
            if (hie.T(this.b, gynVar.b) && this.c.equals(gynVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String obj = this.b.toString();
        return "MessageState{lastMessages=" + obj + ", lastSessionId=" + this.c + "}";
    }

    public gyn(lgq lgqVar, String str) {
        if (lgqVar == null) {
            throw new NullPointerException("Null lastMessages");
        }
        this.b = lgqVar;
        if (str != null) {
            this.c = str;
            return;
        }
        throw new NullPointerException("Null lastSessionId");
    }
}
