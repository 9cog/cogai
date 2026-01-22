package defpackage;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: buy  reason: default package */
/* loaded from: classes.dex */
public final class buy {
    private static final Comparator e = new Comparator() { // from class: buv
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            bnz bnzVar = (bnz) obj;
            bnz bnzVar2 = (bnz) obj2;
            if (bnzVar.d.isPresent() && bnzVar.d.equals(bnzVar2.d)) {
                return 0;
            }
            return bnzVar.a.compareTo(bnzVar2.a);
        }
    };
    public final String a;
    public final long b;
    public final Map c = new TreeMap(e);
    public long d;

    public buy(String str, long j) {
        this.a = str;
        this.b = j;
        this.d = j;
    }
}
