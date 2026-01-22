package defpackage;

import android.app.Service;
import android.content.Context;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: eor  reason: default package */
/* loaded from: classes.dex */
public final class eor {
    public static final /* synthetic */ int a = 0;

    static {
        lph lphVar = fkx.a;
    }

    public static List a(final Service service, Collection collection) {
        return (List) Collection.EL.stream(collection).sorted(new Comparator() { // from class: eoo
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i = eor.a;
                return Integer.compare(((eot) obj).a(), ((eot) obj2).a());
            }
        }).map(new Function() { // from class: eop
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i = eor.a;
                Context applicationContext = service.getApplicationContext();
                lph lphVar = dwy.a;
                return ((eot) obj).b(applicationContext, dvp.a);
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList());
    }
}
