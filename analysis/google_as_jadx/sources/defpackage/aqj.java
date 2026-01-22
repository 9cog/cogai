package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: aqj  reason: default package */
/* loaded from: classes.dex */
public abstract class aqj {
    public UUID a;
    public awp b;
    public final Set c;
    private final Class d;

    public aqj(Class cls) {
        this.d = cls;
        UUID randomUUID = UUID.randomUUID();
        ogo.d(randomUUID, "randomUUID()");
        this.a = randomUUID;
        String uuid = this.a.toString();
        ogo.d(uuid, "id.toString()");
        String name = cls.getName();
        ogo.d(name, "workerClass.name");
        ogo.e(uuid, "id");
        ogo.e(name, "workerClassName_");
        this.b = new awp(uuid, (aqg) null, name, (String) null, (apa) null, (apa) null, 0L, 0L, 0L, (aow) null, 0, (aor) null, 0L, 0L, 0L, 0L, false, (aqd) null, 0, 0L, 0, 0, (String) null, 16777210);
        String name2 = cls.getName();
        ogo.d(name2, "workerClass.name");
        LinkedHashSet linkedHashSet = new LinkedHashSet(obr.B(1));
        obr.bh(new String[]{name2}, linkedHashSet);
        this.c = linkedHashSet;
    }

    public abstract nzn a();

    public final void b(String str) {
        this.c.add(str);
    }

    public final void c(aow aowVar) {
        this.b.j = aowVar;
    }

    public final nzn d() {
        boolean z;
        String str;
        nzn a = a();
        aow aowVar = this.b.j;
        if (!aowVar.b() && !aowVar.f && !aowVar.d && !aowVar.e) {
            z = false;
        } else {
            z = true;
        }
        awp awpVar = this.b;
        if (awpVar.q) {
            if (!z) {
                if (awpVar.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            } else {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
        }
        if (awpVar.x == null) {
            List O = ogy.O(awpVar.c, new String[]{"."});
            if (O.size() == 1) {
                str = (String) O.get(0);
            } else {
                str = (String) obr.aj(O);
            }
            if (str.length() > 127) {
                str = ogy.w(str, 127);
            }
            awpVar.x = str;
        }
        UUID randomUUID = UUID.randomUUID();
        ogo.d(randomUUID, "randomUUID()");
        ogo.e(randomUUID, "id");
        this.a = randomUUID;
        String uuid = randomUUID.toString();
        ogo.d(uuid, "id.toString()");
        awp awpVar2 = this.b;
        ogo.e(uuid, "newId");
        ogo.e(awpVar2, "other");
        this.b = new awp(uuid, awpVar2.b, awpVar2.c, awpVar2.d, new apa(awpVar2.e), new apa(awpVar2.f), awpVar2.g, awpVar2.h, awpVar2.i, new aow(awpVar2.j), awpVar2.k, awpVar2.l, awpVar2.m, awpVar2.n, awpVar2.o, awpVar2.p, awpVar2.q, awpVar2.r, awpVar2.s, awpVar2.u, awpVar2.v, awpVar2.w, awpVar2.x, 524288);
        return a;
    }
}
