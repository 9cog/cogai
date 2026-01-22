package defpackage;

import j$.util.Map;
import j$.util.function.Function$CC;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Set;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: caz  reason: default package */
/* loaded from: classes.dex */
public final class caz {
    public static final lph a = flb.a;
    public final lgq b;

    public caz(lgq lgqVar) {
        this.b = lgqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map, java.lang.Object] */
    public final cax a(cav cavVar, final String str, Set set) {
        dgg dggVar = new dgg((char[]) null);
        if (cavVar != null) {
            dggVar.e = cavVar;
            dggVar.b = str;
            dggVar.h().i(set);
            lhz c = cavVar.d.c();
            if (c.isEmpty()) {
                dggVar.h().c(caw.NO_CANDIDATES);
                return dggVar.g();
            }
            HashMap hashMap = new HashMap();
            lnq it = c.iterator();
            while (it.hasNext()) {
                boa boaVar = (boa) it.next();
                cal calVar = (cal) Map.EL.computeIfAbsent(hashMap, boaVar.b, new Function() { // from class: cay
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bnz bnzVar = (bnz) obj;
                        EnumMap enumMap = new EnumMap(cak.class);
                        lgq lgqVar = caz.this.b;
                        int i = ((lmc) lgqVar).c;
                        boolean z = false;
                        for (int i2 = 0; i2 < i; i2++) {
                            cal a2 = ((cam) lgqVar.get(i2)).a(bnzVar, str);
                            enumMap.putAll(a2.a);
                            z |= a2.b;
                        }
                        img imgVar = new img();
                        imgVar.h(lgy.h(enumMap));
                        imgVar.g(z);
                        return imgVar.f();
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                if (dggVar.d == null) {
                    if (dggVar.c == null) {
                        dggVar.d = new lgu();
                    } else {
                        dggVar.d = new lgu();
                        ((lgu) dggVar.d).f(dggVar.c);
                        dggVar.c = null;
                    }
                }
                ((lgu) dggVar.d).h(boaVar, calVar);
            }
            return dggVar.g();
        }
        throw new NullPointerException("Null request");
    }
}
