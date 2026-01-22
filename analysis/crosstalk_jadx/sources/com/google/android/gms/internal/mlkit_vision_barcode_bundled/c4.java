package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
final class c4 extends h4 {

    /* renamed from: c  reason: collision with root package name */
    private static final Class f6519c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ c4(b4 b4Var) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h4
    public final void a(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) p6.k(obj, j10);
        if (list instanceof a4) {
            unmodifiableList = ((a4) list).b();
        } else if (f6519c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            if ((list instanceof b5) && (list instanceof p3)) {
                p3 p3Var = (p3) list;
                if (p3Var.a()) {
                    p3Var.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        p6.x(obj, j10, unmodifiableList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.h4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, Object obj2, long j10) {
        z3 z3Var;
        int size;
        List list = (List) p6.k(obj2, j10);
        int size2 = list.size();
        List list2 = (List) p6.k(obj, j10);
        if (!list2.isEmpty()) {
            if (f6519c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size2);
                arrayList.addAll(list2);
                z3Var = arrayList;
            } else if (!(list2 instanceof k6)) {
                if ((list2 instanceof b5) && (list2 instanceof p3)) {
                    p3 p3Var = (p3) list2;
                    if (!p3Var.a()) {
                        list2 = p3Var.e(list2.size() + size2);
                    }
                }
                size = list2.size();
                int size3 = list.size();
                if (size > 0 && size3 > 0) {
                    list2.addAll(list);
                }
                if (size > 0) {
                    list = list2;
                }
                p6.x(obj, j10, list);
            } else {
                z3 z3Var2 = new z3(list2.size() + size2);
                z3Var2.addAll(z3Var2.size(), (k6) list2);
                z3Var = z3Var2;
            }
            p6.x(obj, j10, z3Var);
            list2 = z3Var;
            size = list2.size();
            int size32 = list.size();
            if (size > 0) {
                list2.addAll(list);
            }
            if (size > 0) {
            }
            p6.x(obj, j10, list);
        }
        list2 = list2 instanceof a4 ? new z3(size2) : ((list2 instanceof b5) && (list2 instanceof p3)) ? ((p3) list2).e(size2) : new ArrayList(size2);
        p6.x(obj, j10, list2);
        size = list2.size();
        int size322 = list.size();
        if (size > 0) {
        }
        if (size > 0) {
        }
        p6.x(obj, j10, list);
    }
}
