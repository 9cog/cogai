package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: crq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class crq implements Supplier {
    private final /* synthetic */ int a;

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.a != 0) {
            return new HashSet();
        }
        return new ArrayList();
    }
}
