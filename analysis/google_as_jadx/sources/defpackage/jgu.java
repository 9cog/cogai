package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: jgu  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jgu implements lab {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ jgu(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object, lab] */
    @Override // defpackage.lab
    public final Object a() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Object obj = ((jgx) this.a).a;
                        lab labVar = jgz.a;
                        try {
                            return kzi.h(((Context) obj).getPackageManager().getApplicationInfo("com.google.android.gms", 0));
                        } catch (PackageManager.NameNotFoundException unused) {
                            return kyi.a;
                        }
                    }
                    lab labVar2 = jgz.a;
                    return (hnd) ((kzm) this.a.a()).a;
                }
                lab labVar3 = jgz.a;
                return new nzn((List) this.a, Collections.emptyList(), Collections.emptyList());
            }
            lab labVar4 = jgz.a;
            jgx jgxVar = new jgx();
            jgxVar.a = this.a;
            hgz.at(jgxVar.a);
            if (jgxVar.b == null) {
                jgxVar.b = jgz.a;
            }
            if (jgxVar.c == null) {
                jgxVar.c = hgz.W(new jgu(jgxVar.a, 0));
            }
            if (jgxVar.d == null) {
                jgxVar.d = new jgw(0);
            }
            if (jgxVar.e == null) {
                Object obj2 = jgxVar.a;
                ArrayList arrayList = new ArrayList();
                Collections.addAll(arrayList, new jxj(new icq((Context) obj2)), new jxo(new jxv()));
                jgxVar.e = hgz.W(new jgu(arrayList, 2));
            }
            if (jgxVar.f == null) {
                jgxVar.f = new jgu(jgxVar, 4);
            }
            return new jgz((Context) jgxVar.a, jgxVar.b, jgxVar.c, jgxVar.d, jgxVar.e, jgxVar.f);
        }
        lab labVar5 = jgz.a;
        return new ico(new hod((Context) this.a));
    }
}
