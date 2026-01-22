package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ibf  reason: default package */
/* loaded from: classes.dex */
public final class ibf implements hzw {
    public final Executor a;
    public final kas b;

    public ibf(kas kasVar, Executor executor) {
        this.b = kasVar;
        this.a = executor;
    }

    @Override // defpackage.hzw
    public final man a(hvj hvjVar) {
        int i = iey.a;
        hvj k = hjl.k(hvjVar, (hfc.j() / 1000) + hvjVar.k);
        ArrayList arrayList = new ArrayList();
        arrayList.add(k);
        return m(arrayList);
    }

    @Override // defpackage.hzw
    public final man b() {
        return ihe.d(k()).f(new lzc() { // from class: ibe
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r2 = (Void) obj;
                ibc ibcVar = new ibc(1);
                ibf ibfVar = ibf.this;
                return ibfVar.b.b(ibcVar, ibfVar.a);
            }
        }, this.a);
    }

    @Override // defpackage.hzw
    public final man c() {
        ArrayList arrayList = new ArrayList();
        return ihe.d(this.b.b(new ibb(arrayList, 7), this.a)).e(new ibb(arrayList, 8), this.a);
    }

    @Override // defpackage.hzw
    public final man d() {
        ArrayList arrayList = new ArrayList();
        return ihe.d(this.b.b(new ibb(arrayList, 3), this.a)).e(new ibb(arrayList, 4), this.a);
    }

    @Override // defpackage.hzw
    public final man e() {
        return knj.C(this.b.a(), new ibc(3), this.a);
    }

    @Override // defpackage.hzw
    public final man f() {
        return mai.a;
    }

    @Override // defpackage.hzw
    public final man g(hvs hvsVar) {
        return knj.C(this.b.a(), new ibb(hjl.g(hvsVar), 5), this.a);
    }

    @Override // defpackage.hzw
    public final man h(hvs hvsVar) {
        return knj.C(this.b.a(), new ibb(hjl.g(hvsVar), 0), this.a);
    }

    @Override // defpackage.hzw
    public final man i(hvs hvsVar) {
        return ihe.d(this.b.b(new ibb(hjl.g(hvsVar), 6), this.a)).e(new ibc(9), this.a).a(IOException.class, new ibc(10), this.a);
    }

    @Override // defpackage.hzw
    public final man j(List list) {
        return ihe.d(this.b.b(new ibb(list, 2), this.a)).e(new ibc(0), this.a).a(IOException.class, new ibc(2), this.a);
    }

    @Override // defpackage.hzw
    public final man k() {
        return this.b.b(new ibc(4), this.a);
    }

    @Override // defpackage.hzw
    public final man l(hvs hvsVar, final hvj hvjVar) {
        final String g = hjl.g(hvsVar);
        return ihe.d(this.b.b(new kza() { // from class: ibd
            @Override // defpackage.kza
            public final Object a(Object obj) {
                mns builder = ((hvq) obj).toBuilder();
                builder.T(g, hvjVar);
                return (hvq) builder.m();
            }
        }, this.a)).e(new ibc(6), this.a).a(IOException.class, new ibc(7), this.a);
    }

    @Override // defpackage.hzw
    public final man m(List list) {
        return ihe.d(this.b.b(new ibb(list, 1), this.a)).e(new ibc(5), this.a).a(IOException.class, new ibc(8), this.a);
    }
}
