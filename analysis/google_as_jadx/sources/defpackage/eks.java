package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: eks  reason: default package */
/* loaded from: classes.dex */
final class eks implements maa {
    public final mbc a = new mbc();
    private final List b;

    public eks(List list) {
        this.b = list == null ? new ArrayList() : list;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.b.add(false);
        this.a.d(this.b);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            this.b.add(false);
        } else {
            this.b.add(bool);
        }
        this.a.d(this.b);
    }
}
