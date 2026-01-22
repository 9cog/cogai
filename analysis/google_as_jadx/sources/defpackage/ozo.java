package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: ozo  reason: default package */
/* loaded from: classes.dex */
public final class ozo extends IOException implements Iterable {
    private static final long serialVersionUID = 1;
    private final List a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ozo(String str, List list) {
        super(str, r0);
        Throwable th;
        str = str == null ? String.format("%,d exception(s): %s", Integer.valueOf(b(list)), list) : str;
        if (a(list)) {
            th = null;
        } else {
            th = (Throwable) list.get(0);
        }
        this.a = list == null ? Collections.emptyList() : list;
    }

    public static boolean a(List list) {
        if (b(list) == 0) {
            return true;
        }
        return false;
    }

    private static int b(List list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ArrayList(this.a).iterator();
    }
}
