package androidx.work.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile awq m;
    private volatile avq n;
    private volatile axk o;
    private volatile avz p;
    private volatile awf q;
    private volatile awi r;
    private volatile avu s;

    @Override // androidx.work.impl.WorkDatabase
    public final avu A() {
        avu avuVar;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            if (this.s == null) {
                this.s = new avw(this);
            }
            avuVar = this.s;
        }
        return avuVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final avz B() {
        avz avzVar;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            if (this.p == null) {
                this.p = new awd(this);
            }
            avzVar = this.p;
        }
        return avzVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final awf C() {
        awf awfVar;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            if (this.q == null) {
                this.q = new awh(this);
            }
            awfVar = this.q;
        }
        return awfVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final awi D() {
        awi awiVar;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            if (this.r == null) {
                this.r = new awm(this);
            }
            awiVar = this.r;
        }
        return awiVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final awq E() {
        awq awqVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            if (this.m == null) {
                this.m = new axj(this);
            }
            awqVar = this.m;
        }
        return awqVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final axk F() {
        axk axkVar;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            if (this.o == null) {
                this.o = new axn(this);
            }
            axkVar = this.o;
        }
        return axkVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final agc a() {
        return new agc(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.agp
    public final ajr d(afn afnVar) {
        agw agwVar = new agw(afnVar, new ash(this));
        ajo i = wq.i(afnVar.a);
        i.a = afnVar.b;
        i.b = agwVar;
        return afnVar.c.a(i.a());
    }

    @Override // defpackage.agp
    protected final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put(awq.class, Collections.emptyList());
        hashMap.put(avq.class, Collections.emptyList());
        hashMap.put(axk.class, Collections.emptyList());
        hashMap.put(avz.class, Collections.emptyList());
        hashMap.put(awf.class, Collections.emptyList());
        hashMap.put(awi.class, Collections.emptyList());
        hashMap.put(avu.class, Collections.emptyList());
        hashMap.put(avx.class, Collections.emptyList());
        return hashMap;
    }

    @Override // defpackage.agp
    public final Set k() {
        return new HashSet();
    }

    @Override // defpackage.agp
    public final List w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new arz());
        arrayList.add(new asa());
        arrayList.add(new asb());
        arrayList.add(new asc());
        arrayList.add(new asd());
        arrayList.add(new ase());
        arrayList.add(new asf());
        arrayList.add(new asg());
        return arrayList;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final avq z() {
        avq avqVar;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            if (this.n == null) {
                this.n = new avs(this);
            }
            avqVar = this.n;
        }
        return avqVar;
    }
}
