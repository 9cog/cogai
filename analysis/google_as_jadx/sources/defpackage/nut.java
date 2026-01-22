package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
/* compiled from: PG */
/* renamed from: nut  reason: default package */
/* loaded from: classes.dex */
final class nut extends nii {
    public final nia f;
    public ngi g = ngi.IDLE;
    private nif h;

    public nut(nia niaVar) {
        this.f = niaVar;
    }

    @Override // defpackage.nii
    public final nkf a(nie nieVar) {
        nup nupVar;
        Boolean bool;
        List list = nieVar.a;
        if (!list.isEmpty()) {
            Object obj = nieVar.c;
            if ((obj instanceof nup) && (bool = (nupVar = (nup) obj).a) != null && bool.booleanValue()) {
                ArrayList arrayList = new ArrayList(list);
                Long l = nupVar.b;
                Collections.shuffle(arrayList, new Random());
                list = arrayList;
            }
            nif nifVar = this.h;
            if (nifVar == null) {
                nia niaVar = this.f;
                nhv nhvVar = new nhv();
                nhvVar.c(list);
                nif b = niaVar.b(nhvVar.a());
                b.c(new nuo(this, b));
                this.h = b;
                f(ngi.CONNECTING, new nuq(nic.c(b)));
                b.a();
            } else {
                nifVar.d(list);
            }
            return nkf.b;
        }
        List list2 = nieVar.a;
        nkf nkfVar = nkf.k;
        String valueOf = String.valueOf(list2);
        String obj2 = nieVar.b.toString();
        nkf f = nkfVar.f("NameResolver returned no usable address. addrs=" + valueOf + ", attrs=" + obj2);
        b(f);
        return f;
    }

    @Override // defpackage.nii
    public final void b(nkf nkfVar) {
        nif nifVar = this.h;
        if (nifVar != null) {
            nifVar.b();
            this.h = null;
        }
        f(ngi.TRANSIENT_FAILURE, new nuq(nic.b(nkfVar)));
    }

    @Override // defpackage.nii
    public final void d() {
        nif nifVar = this.h;
        if (nifVar != null) {
            nifVar.a();
        }
    }

    @Override // defpackage.nii
    public final void e() {
        nif nifVar = this.h;
        if (nifVar != null) {
            nifVar.b();
        }
    }

    public final void f(ngi ngiVar, nig nigVar) {
        this.g = ngiVar;
        this.f.f(ngiVar, nigVar);
    }
}
