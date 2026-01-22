package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: bcq  reason: default package */
/* loaded from: classes.dex */
public final class bcq implements bct {
    private final bcj a;
    private final bcj b;

    public bcq(bcj bcjVar, bcj bcjVar2) {
        this.a = bcjVar;
        this.b = bcjVar2;
    }

    @Override // defpackage.bct
    public final bbh a() {
        return new bbu(this.a.a(), this.b.a());
    }

    @Override // defpackage.bct
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // defpackage.bct
    public final boolean c() {
        if (this.a.c() && this.b.c()) {
            return true;
        }
        return false;
    }
}
