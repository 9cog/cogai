package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: obn  reason: default package */
/* loaded from: classes.dex */
public final class obn extends obj {
    private final AtomicInteger l;
    private nig m;

    public obn(nia niaVar) {
        super(niaVar);
        this.l = new AtomicInteger(new Random().nextInt());
        this.m = new nhz(nic.a);
    }

    private final nig h(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((obh) it.next()).d);
        }
        return new obm(arrayList, this.l);
    }

    private final void i(ngi ngiVar, nig nigVar) {
        if (ngiVar == this.k && nigVar.equals(this.m)) {
            return;
        }
        this.h.f(ngiVar, nigVar);
        this.k = ngiVar;
        this.m = nigVar;
    }

    @Override // defpackage.obj
    protected final obh f(Object obj) {
        return new obl(this, obj, this.j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // defpackage.obj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        ArrayList arrayList = new ArrayList();
        for (obh obhVar : this.g) {
            if (obhVar.c == ngi.READY) {
                arrayList.add(obhVar);
            }
        }
        if (arrayList.isEmpty()) {
            for (obh obhVar2 : this.g) {
                ngi ngiVar = obhVar2.c;
                ngi ngiVar2 = ngi.CONNECTING;
                if (ngiVar == ngiVar2 || ngiVar == ngi.IDLE) {
                    i(ngiVar2, new nhz(nic.a));
                    return;
                }
                while (r0.hasNext()) {
                }
            }
            i(ngi.TRANSIENT_FAILURE, h(this.g));
            return;
        }
        i(ngi.READY, h(arrayList));
    }
}
