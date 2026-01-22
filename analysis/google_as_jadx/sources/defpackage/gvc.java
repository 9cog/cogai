package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gvc  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gvc implements Supplier {
    private final /* synthetic */ int a;

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new ArrayList();
                }
                return new ArrayList();
            }
            return new HashMap();
        }
        return new ArrayList();
    }
}
