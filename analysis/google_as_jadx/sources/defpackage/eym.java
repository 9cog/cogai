package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.List;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: eym  reason: default package */
/* loaded from: classes.dex */
public final class eym implements fal {
    final /* synthetic */ jzm a;

    public eym(jzm jzmVar) {
        this.a = jzmVar;
    }

    @Override // defpackage.fal
    public final void a(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fal
    public final void b(String str, int i) {
        ogo.e(str, "packageName");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.fal
    public final void c(final String str, final int i) {
        ogo.e(str, "packageName");
        ogo.e(str, "packageName");
        jzm jzmVar = this.a;
        for (fez fezVar : jzmVar.g.values()) {
            fezVar.f(str);
        }
        Object obj = jzmVar.e;
        Collection.EL.forEach(((fjv) obj).a, new Consumer() { // from class: fjq
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                ((ffs) obj2).g(str, i);
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    @Override // defpackage.fal
    public final /* synthetic */ void d(String str, List list, int i) {
        fha.i(str, list);
    }

    @Override // defpackage.fal
    public final void e() {
    }

    @Override // defpackage.fal
    public final void f() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void h() {
    }
}
