package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class q1 implements x.o {

    /* renamed from: b  reason: collision with root package name */
    private final int f2392b;

    public q1(int i10) {
        this.f2392b = i10;
    }

    @Override // x.o
    public /* synthetic */ h1 a() {
        return x.n.a(this);
    }

    @Override // x.o
    public List<x.p> b(List<x.p> list) {
        ArrayList arrayList = new ArrayList();
        for (x.p pVar : list) {
            w0.h.b(pVar instanceof f0, "The camera info doesn't contain internal implementation.");
            if (pVar.f() == this.f2392b) {
                arrayList.add(pVar);
            }
        }
        return arrayList;
    }

    public int c() {
        return this.f2392b;
    }
}
