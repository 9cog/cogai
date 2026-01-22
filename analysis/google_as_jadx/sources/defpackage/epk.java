package defpackage;

import j$.util.Objects;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: epk  reason: default package */
/* loaded from: classes.dex */
public final class epk {
    static final epk a = new epk(itq.class, msa.class);
    static final epk b = new epk(its.class, mse.class);
    static final epk c = new epk(itt.class, msj.class);
    static final epk d = new epk(itr.class, msc.class);
    private final lgy e;

    private epk(Class cls, Class cls2) {
        Enum r2;
        HashMap hashMap = new HashMap();
        Iterator it = EnumSet.allOf(cls).iterator();
        while (it.hasNext()) {
            Enum r1 = (Enum) it.next();
            String name = r1.name();
            try {
                r2 = Enum.valueOf(cls2, name);
            } catch (IllegalArgumentException unused) {
                ((lpe) ((lpe) fme.a.f()).j("com/google/android/apps/miphone/aiai/common/superpacks/logging/ProtoEnumMapper", "mapByName", 60, "ProtoEnumMapper.java")).v("Enum name \"%s\" does not exist", name);
                r2 = (Enum) EnumSet.allOf(cls2).toArray()[0];
            }
            hashMap.put(r1, (Enum) Objects.requireNonNull(r2));
        }
        this.e = lgy.h(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Enum a(Enum r1) {
        return (Enum) Objects.requireNonNull((Enum) this.e.get(r1));
    }
}
