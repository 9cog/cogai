package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: igi  reason: default package */
/* loaded from: classes.dex */
public final class igi {
    public final boolean a;
    private final Object b;
    private final Object c;

    public igi(boolean z, Object obj, Object obj2) {
        this.a = z;
        this.b = obj;
        this.c = obj2;
    }

    public static boolean d(igi igiVar, igi igiVar2, Comparator comparator) {
        Object obj;
        if (igiVar != null && igiVar.a && (obj = igiVar.b) != null && igiVar2 != null && igiVar2.a && igiVar2.b != null) {
            ArrayList arrayList = new ArrayList((Collection) obj);
            ArrayList arrayList2 = new ArrayList((Collection) igiVar2.b);
            Collections.sort(arrayList, comparator);
            Collections.sort(arrayList2, comparator);
            return arrayList.equals(arrayList2);
        }
        return a.m(igiVar, igiVar2);
    }

    public final Object a() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("Either was not left");
    }

    public final Object b() {
        if (c()) {
            return this.c;
        }
        throw new IllegalStateException("Either was not right");
    }

    public final boolean c() {
        if (!this.a) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof igi)) {
            return false;
        }
        igi igiVar = (igi) obj;
        if (this.a) {
            if (!igiVar.a || !a.m(a(), igiVar.a())) {
                return false;
            }
            return true;
        } else if (!igiVar.c() || !a.m(b(), igiVar.b())) {
            return false;
        } else {
            return true;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, this.c});
    }
}
