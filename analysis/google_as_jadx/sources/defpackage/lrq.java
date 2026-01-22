package defpackage;

import j$.util.DesugarCollections;
import java.util.EnumMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lrq  reason: default package */
/* loaded from: classes.dex */
public final class lrq extends lrp {
    public static final Map c;
    private final lpk d;

    static {
        lpk[] values;
        EnumMap enumMap = new EnumMap(lpk.class);
        for (lpk lpkVar : lpk.values()) {
            lrq[] lrqVarArr = new lrq[10];
            for (int i = 0; i < 10; i++) {
                lrqVarArr[i] = new lrq(i, lpkVar, lpl.a);
            }
            enumMap.put((EnumMap) lpkVar, (lpk) lrqVarArr);
        }
        c = DesugarCollections.unmodifiableMap(enumMap);
    }

    public lrq(int i, lpk lpkVar, lpl lplVar) {
        super(lplVar, i);
        lre.m(lpkVar, "format char");
        this.d = lpkVar;
        if (!lplVar.c()) {
            int i2 = lpkVar.l;
            i2 = lplVar.d() ? i2 & 65503 : i2;
            StringBuilder sb = new StringBuilder("%");
            lplVar.f(sb);
            sb.append((char) i2);
            return;
        }
        String str = lpkVar.o;
    }

    @Override // defpackage.lrp
    public final void a(lrt lrtVar, Object obj) {
        lrtVar.d(obj, this.d, this.b);
    }
}
