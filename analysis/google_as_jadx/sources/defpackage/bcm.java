package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bcm  reason: default package */
/* loaded from: classes.dex */
public final class bcm implements bct {
    public final List a;

    public bcm(List list) {
        this.a = list;
    }

    @Override // defpackage.bct
    public final bbh a() {
        if (((bfy) this.a.get(0)).e()) {
            return new bbr(this.a);
        }
        return new bbq(this.a);
    }

    @Override // defpackage.bct
    public final List b() {
        return this.a;
    }

    @Override // defpackage.bct
    public final boolean c() {
        if (this.a.size() != 1 || !((bfy) this.a.get(0)).e()) {
            return false;
        }
        return true;
    }
}
