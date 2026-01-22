package defpackage;

import j$.time.Instant;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fww  reason: default package */
/* loaded from: classes.dex */
public final class fww implements fxd {
    public final fvk a;
    public final fvu b;
    public final List c;
    public final boolean d;
    public final fvl e;
    public final fvc f;
    public final Set g;
    public final fvv h;
    public final Instant i;
    public final boolean j;

    static {
        new fww(new fvu(""), (List) odc.a, false, new fvl(""), fvc.a, (Set) null, fvv.a, (Instant) null, 321);
    }

    public fww(fvk fvkVar, fvu fvuVar, List list, boolean z, fvl fvlVar, fvc fvcVar, Set set, fvv fvvVar, Instant instant) {
        ogo.e(fvkVar, "id");
        ogo.e(fvuVar, "packageName");
        ogo.e(list, "messages");
        ogo.e(fvlVar, "conversationThreadId");
        ogo.e(fvcVar, "dataSource");
        ogo.e(set, "conversationScopedIds");
        ogo.e(fvvVar, "userActivity");
        ogo.e(instant, "captureTimestamp");
        this.a = fvkVar;
        this.b = fvuVar;
        this.c = list;
        this.d = z;
        this.e = fvlVar;
        this.f = fvcVar;
        this.g = set;
        this.h = fvvVar;
        this.i = instant;
        boolean z2 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((fxj) it.next()).e) {
                    z2 = true;
                    break;
                }
            }
        }
        this.j = z2;
    }

    public static /* synthetic */ fww b(fww fwwVar, List list, boolean z, fvl fvlVar, Instant instant, int i) {
        fvk fvkVar;
        fvu fvuVar;
        List list2;
        boolean z2;
        fvl fvlVar2;
        fvc fvcVar;
        Set set;
        Instant instant2;
        fvv fvvVar = null;
        if ((i & 1) != 0) {
            fvkVar = fwwVar.a;
        } else {
            fvkVar = null;
        }
        if ((i & 2) != 0) {
            fvuVar = fwwVar.b;
        } else {
            fvuVar = null;
        }
        if ((i & 4) != 0) {
            list2 = fwwVar.c;
        } else {
            list2 = list;
        }
        if ((i & 8) != 0) {
            z2 = fwwVar.d;
        } else {
            z2 = z;
        }
        if ((i & 16) != 0) {
            fvlVar2 = fwwVar.e;
        } else {
            fvlVar2 = fvlVar;
        }
        if ((i & 32) != 0) {
            fvcVar = fwwVar.f;
        } else {
            fvcVar = null;
        }
        if ((i & 64) != 0) {
            set = fwwVar.g;
        } else {
            set = null;
        }
        if ((i & 128) != 0) {
            fvvVar = fwwVar.h;
        }
        fvv fvvVar2 = fvvVar;
        if ((i & 256) != 0) {
            instant2 = fwwVar.i;
        } else {
            instant2 = instant;
        }
        ogo.e(fvkVar, "id");
        ogo.e(fvuVar, "packageName");
        ogo.e(list2, "messages");
        ogo.e(fvlVar2, "conversationThreadId");
        ogo.e(fvcVar, "dataSource");
        ogo.e(set, "conversationScopedIds");
        ogo.e(fvvVar2, "userActivity");
        ogo.e(instant2, "captureTimestamp");
        return new fww(fvkVar, fvuVar, list2, z2, fvlVar2, fvcVar, set, fvvVar2, instant2);
    }

    @Override // defpackage.fxd
    public final /* synthetic */ fvq a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fww)) {
            return false;
        }
        fww fwwVar = (fww) obj;
        if (ogo.i(this.a, fwwVar.a) && ogo.i(this.b, fwwVar.b) && ogo.i(this.c, fwwVar.c) && this.d == fwwVar.d && ogo.i(this.e, fwwVar.e) && this.f == fwwVar.f && ogo.i(this.g, fwwVar.g) && this.h == fwwVar.h && ogo.i(this.i, fwwVar.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + a.g(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public final String toString() {
        return obr.aE(obr.P(this.a.toString(), this.b.toString(), this.e.toString(), obr.aE(this.c, "\n|", null, null, 0, null, fwv.a, 30), String.valueOf(this.d), this.f.toString(), this.g.toString(), this.h.toString(), this.i.toString()), "\n|", null, null, 0, null, null, 62);
    }

    public /* synthetic */ fww(fvu fvuVar, List list, boolean z, fvl fvlVar, fvc fvcVar, Set set, fvv fvvVar, Instant instant, int i) {
        this((i & 1) != 0 ? new fvk(fye.b("conversation_fragment_")) : null, fvuVar, list, ((i & 8) == 0) & z, (i & 16) != 0 ? new fvl("") : fvlVar, (i & 32) != 0 ? fvc.a : fvcVar, (i & 64) != 0 ? ode.a : set, (i & 128) != 0 ? fvv.a : fvvVar, (i & 256) != 0 ? Instant.now() : instant);
    }
}
