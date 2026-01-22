package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: q  reason: default package */
/* loaded from: classes.dex */
public final class q extends p {
    public final Object b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        if (r7 == defpackage.ac.e) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        if (r7 == defpackage.ac.e) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q(ce ceVar, boolean z, boolean z2) {
        super(ceVar);
        Object obj;
        aa aaVar;
        Object obj2;
        ogo.e(ceVar, "operation");
        cd cdVar = ceVar.a;
        cd cdVar2 = cd.VISIBLE;
        boolean z3 = true;
        Object obj3 = null;
        if (cdVar == cdVar2) {
            if (z) {
                aa aaVar2 = ceVar.c.S;
                if (aaVar2 != null) {
                    obj = aaVar2.j;
                }
                obj = null;
            }
            ac acVar = ceVar.c;
            z3 = false;
            obj = null;
        } else {
            if (z) {
                aa aaVar3 = ceVar.c.S;
                if (aaVar3 != null) {
                    obj = aaVar3.i;
                }
                obj = null;
            }
            ac acVar2 = ceVar.c;
            z3 = false;
            obj = null;
        }
        this.b = obj;
        if (cdVar == cdVar2) {
            aa aaVar4 = ceVar.c.S;
        }
        if (z2) {
            ac acVar3 = ceVar.c;
            if (z3 && (aaVar = acVar3.S) != null && (obj2 = aaVar.k) != ac.e) {
                obj3 = obj2;
            }
        }
        this.c = obj3;
    }

    private final void c(Object obj) {
        if (obj == null) {
            return;
        }
        int i = bq.a;
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.a.c + " is not a valid framework Transition or AndroidX Transition");
    }

    public final void a() {
        c(this.b);
        c(this.c);
    }
}
