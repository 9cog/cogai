package defpackage;

import j$.util.Objects;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lnb  reason: default package */
/* loaded from: classes.dex */
public final class lnb extends lmm {
    public static final lih b;
    private final lgy c;
    private final lgy d;
    private final int[] e;
    private final int[] f;

    static {
        int i = lgq.d;
        lgq lgqVar = lmc.a;
        lmi lmiVar = lmi.a;
        b = new lnb(lgqVar, lmiVar, lmiVar);
    }

    public lnb(lgq lgqVar, lhz lhzVar, lhz lhzVar2) {
        lgy G = hie.G(lhzVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        lnq it = lhzVar.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        lnq it2 = lhzVar2.iterator();
        while (it2.hasNext()) {
            linkedHashMap2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[lgqVar.size()];
        int[] iArr2 = new int[lgqVar.size()];
        for (int i = 0; i < lgqVar.size(); i++) {
            lnk lnkVar = (lnk) lgqVar.get(i);
            Object b2 = lnkVar.b();
            Object a = lnkVar.a();
            Object c = lnkVar.c();
            iArr[i] = ((Integer) Objects.requireNonNull((Integer) G.get(b2))).intValue();
            Map map = (Map) Objects.requireNonNull((Map) linkedHashMap.get(b2));
            iArr2[i] = map.size();
            v(b2, a, map.put(a, c), c);
            ((Map) Objects.requireNonNull((Map) linkedHashMap2.get(a))).put(b2, c);
        }
        this.e = iArr;
        this.f = iArr2;
        lgu lguVar = new lgu(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            lguVar.h(entry.getKey(), lgy.h((Map) entry.getValue()));
        }
        this.c = lguVar.b();
        lgu lguVar2 = new lgu(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            lguVar2.h(entry2.getKey(), lgy.h((Map) entry2.getValue()));
        }
        this.d = lguVar2.b();
    }

    @Override // defpackage.lnl
    public final int i() {
        return this.e.length;
    }

    @Override // defpackage.lih
    public final lgy j() {
        return lgy.h(this.d);
    }

    @Override // defpackage.lih, defpackage.lnl
    /* renamed from: k */
    public final lgy n() {
        return lgy.h(this.c);
    }

    @Override // defpackage.lmm
    public final lnk l(int i) {
        lgy lgyVar = this.c;
        Map.Entry entry = (Map.Entry) lgyVar.entrySet().w().get(this.e[i]);
        Map.Entry entry2 = (Map.Entry) ((lgy) entry.getValue()).entrySet().w().get(this.f[i]);
        return t(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // defpackage.lmm
    public final Object m(int i) {
        lgy lgyVar = this.c;
        int i2 = this.e[i];
        return ((lgy) lgyVar.values().w().get(i2)).values().w().get(this.f[i]);
    }

    @Override // defpackage.lmm, defpackage.lih
    Object writeReplace() {
        lgy G = hie.G(r());
        int[] iArr = new int[d().size()];
        lnq it = d().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) Objects.requireNonNull((Integer) G.get(((lnk) it.next()).a()))).intValue();
            i++;
        }
        return lig.a(this, this.e, iArr);
    }
}
