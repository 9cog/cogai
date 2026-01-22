package defpackage;

import java.util.HashSet;
/* compiled from: PG */
/* renamed from: ihz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ihz implements ihn {
    public final /* synthetic */ HashSet a;
    private final /* synthetic */ int b;

    public /* synthetic */ ihz(HashSet hashSet, int i) {
        this.b = i;
        this.a = hashSet;
    }

    @Override // defpackage.ihn
    public final void a(Object obj) {
        if (this.b != 0) {
            this.a.add(((inc) obj).b());
            return;
        }
        this.a.add((inc) obj);
    }
}
