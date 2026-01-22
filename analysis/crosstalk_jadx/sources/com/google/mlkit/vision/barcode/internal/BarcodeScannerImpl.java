package com.google.mlkit.vision.barcode.internal;

import android.graphics.Point;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import q3.cd;
import q3.ed;
import q3.fd;
import q3.gi;
import q3.hi;
import q3.rd;
import q3.rh;
import q3.td;
import q3.vh;
import w3.o;
import x5.m;
import z5.b;
/* loaded from: classes.dex */
public class BarcodeScannerImpl extends MobileVisionBase<List<b6.a>> implements z5.a {

    /* renamed from: q  reason: collision with root package name */
    private static final z5.b f8169q = new b.a().a();

    /* renamed from: l  reason: collision with root package name */
    private final boolean f8170l;

    /* renamed from: m  reason: collision with root package name */
    private final z5.b f8171m;

    /* renamed from: n  reason: collision with root package name */
    final gi f8172n;

    /* renamed from: o  reason: collision with root package name */
    private int f8173o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f8174p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarcodeScannerImpl(z5.b bVar, i iVar, Executor executor, rh rhVar, x5.i iVar2) {
        super(iVar, executor);
        bVar.b();
        this.f8171m = bVar;
        boolean f10 = b.f();
        this.f8170l = f10;
        rd rdVar = new rd();
        rdVar.i(b.c(bVar));
        td j10 = rdVar.j();
        fd fdVar = new fd();
        fdVar.e(f10 ? cd.TYPE_THICK : cd.TYPE_THIN);
        fdVar.g(j10);
        rhVar.d(vh.f(fdVar, 1), ed.ON_DEVICE_BARCODE_CREATE);
        this.f8172n = null;
    }

    private final w3.l p(w3.l lVar, final int i10, final int i11) {
        return lVar.n(new w3.k() { // from class: com.google.mlkit.vision.barcode.internal.d
            @Override // w3.k
            public final w3.l a(Object obj) {
                return BarcodeScannerImpl.this.l(i10, i11, (List) obj);
            }
        });
    }

    @Override // z2.g
    public final y2.c[] a() {
        return this.f8170l ? m.f16364a : new y2.c[]{m.f16365b};
    }

    @Override // com.google.mlkit.vision.common.internal.MobileVisionBase, java.io.Closeable, java.lang.AutoCloseable, z5.a
    public final synchronized void close() {
        gi giVar = this.f8172n;
        if (giVar != null) {
            giVar.c(this.f8174p);
            this.f8172n.b();
        }
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ w3.l l(int i10, int i11, List list) {
        if (this.f8172n == null) {
            return o.d(list);
        }
        boolean z9 = true;
        this.f8173o++;
        List arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b6.a aVar = (b6.a) it.next();
            if (aVar.h() == -1) {
                arrayList2.add(aVar);
            } else {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                Point[] d10 = ((b6.a) arrayList2.get(i12)).d();
                if (d10 != null) {
                    gi giVar = this.f8172n;
                    int i13 = this.f8173o;
                    int i14 = i10;
                    int i15 = i11;
                    int i16 = 0;
                    int i17 = 0;
                    for (Point point : Arrays.asList(d10)) {
                        i14 = Math.min(i14, point.x);
                        i15 = Math.min(i15, point.y);
                        i16 = Math.max(i16, point.x);
                        i17 = Math.max(i17, point.y);
                    }
                    float f10 = i10;
                    float f11 = i11;
                    giVar.a(i13, hi.f((i14 + 0.0f) / f10, (i15 + 0.0f) / f11, (i16 + 0.0f) / f10, (i17 + 0.0f) / f11, 0.0f));
                }
                i12++;
                z9 = true;
            }
        } else {
            this.f8174p = true;
        }
        if (z9 == this.f8171m.d()) {
            arrayList = list;
        }
        return o.d(arrayList);
    }

    @Override // z5.a
    public final w3.l<List<b6.a>> o(e6.a aVar) {
        return p(super.c(aVar), aVar.k(), aVar.g());
    }
}
