package defpackage;

import j$.util.Objects;
import java.util.Set;
/* compiled from: PG */
/* renamed from: cja  reason: default package */
/* loaded from: classes.dex */
public final class cja extends cit {
    private final crk a;
    private final cly b;

    public cja(crk crkVar, cly clyVar) {
        this.a = crkVar;
        this.b = clyVar;
    }

    public static cix b(Boolean bool) {
        if (bool == null) {
            return cix.a("Unexpected null response");
        }
        if (bool.booleanValue()) {
            return cix.b();
        }
        return cix.a("Models aren't available");
    }

    @Override // defpackage.cit
    public final man a() {
        maf q = maf.q(this.b.a());
        final crk crkVar = this.a;
        Objects.requireNonNull(crkVar);
        return lys.g(lys.h(q, new lzc() { // from class: ciy
            @Override // defpackage.lzc
            public final man a(Object obj) {
                return crk.this.a((Set) obj);
            }
        }, lzj.a), new kza() { // from class: ciz
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return cja.b((Boolean) obj);
            }
        }, lzj.a);
    }
}
