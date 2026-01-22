package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gyx  reason: default package */
/* loaded from: classes.dex */
public final class gyx implements gyp {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flh.a;
    private final boolean c;

    public gyx(boolean z) {
        this.c = z;
    }

    @Override // defpackage.gyp
    public final List a(iru iruVar) {
        gvq a2;
        List list;
        String d;
        String d2;
        List a3 = iruVar.a(mft.CONVERSATION_STATUS);
        if (a3 != null && !a3.isEmpty() && a3.get(0) != null && (d2 = ((hdg) a3.get(0)).d()) != null && d2.startsWith("tap here for group info")) {
            return new ArrayList();
        }
        List a4 = iruVar.a(mft.TITLE);
        if (!a4.isEmpty() && a4.get(0) != null && (d = ((hdg) a4.get(0)).d()) != null) {
            a2 = gvq.a(d);
        } else {
            a2 = gvq.a("TITLE");
        }
        final gvq gvqVar = a2;
        if (!gvqVar.equals(gvq.a)) {
            List a5 = iruVar.a(mft.CONTACT_NAME);
            if (a5.isEmpty()) {
                list = new ArrayList();
            } else {
                list = (List) Collection.EL.stream(a5).map(new Function() { // from class: gyu
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        int i = gyx.a;
                        String d3 = ((hdg) obj).d();
                        if (d3 != null) {
                            return gvq.a(d3);
                        }
                        return gvq.a("CONTACT");
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toCollection(new Supplier() { // from class: gyv
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                }));
            }
            if (list.isEmpty() && this.c) {
                ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/ZeroStateStrategy", "onView", 52, "ZeroStateStrategy.java")).s("No contacts");
                ArrayList arrayList = new ArrayList();
                gvq gvqVar2 = gvq.a;
                arrayList.add(gvs.i(gvqVar, gvqVar2, gvqVar2, gvqVar, gvqVar2, false, 2, false, Integer.MIN_VALUE, Integer.MAX_VALUE));
                return arrayList;
            }
            return (List) Collection.EL.stream(list).map(new Function() { // from class: gyw
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    gvq gvqVar3 = (gvq) obj;
                    int i = gyx.a;
                    gvq gvqVar4 = gvq.this;
                    gvq gvqVar5 = gvq.a;
                    gvq gvqVar6 = gvq.a;
                    return gvs.i(gvqVar4, gvqVar5, gvqVar6, gvqVar3, gvqVar6, false, 2, false, Integer.MIN_VALUE, Integer.MAX_VALUE);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toCollection(new Supplier() { // from class: gyv
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new ArrayList();
                }
            }));
        }
        ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/aggregation/ZeroStateStrategy", "onView", 44, "ZeroStateStrategy.java")).s("Empty Title");
        return new ArrayList();
    }
}
