package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ims  reason: default package */
/* loaded from: classes.dex */
final class ims implements imr {
    private final List a;

    public ims(List list) {
        this.a = list;
    }

    @Override // defpackage.imr
    public final String a(int i) {
        Object obj = this.a.get(i);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }
}
