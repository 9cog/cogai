package defpackage;

import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
/* compiled from: PG */
/* renamed from: acx  reason: default package */
/* loaded from: classes.dex */
public final class acx extends add implements Runnable {
    public boolean a;
    final /* synthetic */ acy b;

    public acx(acy acyVar) {
        this.b = acyVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.add
    public final Object a() {
        boolean z;
        try {
            acy acyVar = this.b;
            TreeSet treeSet = new TreeSet();
            String[] split = jro.m(acyVar.e.getApplicationContext(), "third_party_license_metadata", 0L, -1).split("\n");
            ArrayList arrayList = new ArrayList(split.length);
            for (String str : split) {
                int indexOf = str.indexOf(32);
                String[] split2 = str.substring(0, indexOf).split(":");
                if (split2.length == 2 && indexOf > 0) {
                    z = true;
                } else {
                    z = false;
                }
                hgz.aq(z, "Invalid license meta-data line:\n%s", str);
                arrayList.add(new jkl(str.substring(indexOf + 1), Long.parseLong(split2[0]), Integer.parseInt(split2[1])));
            }
            Collections.sort(arrayList);
            treeSet.addAll(arrayList);
            return DesugarCollections.unmodifiableList(new ArrayList(treeSet));
        } catch (uw e) {
            if (this.f()) {
                return null;
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.add
    public final void b(Object obj) {
        acy acyVar = this.b;
        if (acyVar.a == this) {
            if (acyVar.g) {
                return;
            }
            SystemClock.uptimeMillis();
            acyVar.a = null;
            acyVar.b((List) obj);
            return;
        }
        acyVar.c(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.add
    public final void c() {
        this.b.c(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a = false;
        this.b.a();
    }
}
