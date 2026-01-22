package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
final class w2 extends a3 {

    /* renamed from: c  reason: collision with root package name */
    private static final Class f6957c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ w2(v2 v2Var) {
        super(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.a3
    public final void a(Object obj, long j10) {
        Object unmodifiableList;
        List list = (List) y4.k(obj, j10);
        if (list instanceof u2) {
            unmodifiableList = ((u2) list).b();
        } else if (f6957c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            if ((list instanceof t3) && (list instanceof n2)) {
                n2 n2Var = (n2) list;
                if (n2Var.a()) {
                    n2Var.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        y4.x(obj, j10, unmodifiableList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    @Override // com.google.android.gms.internal.play_billing.a3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, Object obj2, long j10) {
        t2 t2Var;
        int size;
        List list = (List) y4.k(obj2, j10);
        int size2 = list.size();
        List list2 = (List) y4.k(obj, j10);
        if (!list2.isEmpty()) {
            if (f6957c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size2);
                arrayList.addAll(list2);
                t2Var = arrayList;
            } else if (!(list2 instanceof t4)) {
                if ((list2 instanceof t3) && (list2 instanceof n2)) {
                    n2 n2Var = (n2) list2;
                    if (!n2Var.a()) {
                        list2 = n2Var.e(list2.size() + size2);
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
                y4.x(obj, j10, list);
            } else {
                t2 t2Var2 = new t2(list2.size() + size2);
                t2Var2.addAll(t2Var2.size(), (t4) list2);
                t2Var = t2Var2;
            }
            y4.x(obj, j10, t2Var);
            list2 = t2Var;
            size = list2.size();
            int size32 = list.size();
            if (size > 0) {
                list2.addAll(list);
            }
            if (size > 0) {
            }
            y4.x(obj, j10, list);
        }
        list2 = list2 instanceof u2 ? new t2(size2) : ((list2 instanceof t3) && (list2 instanceof n2)) ? ((n2) list2).e(size2) : new ArrayList(size2);
        y4.x(obj, j10, list2);
        size = list2.size();
        int size322 = list.size();
        if (size > 0) {
        }
        if (size > 0) {
        }
        y4.x(obj, j10, list);
    }
}
