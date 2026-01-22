package defpackage;
/* compiled from: PG */
/* renamed from: oqg  reason: default package */
/* loaded from: classes.dex */
final class oqg extends ogp implements ofx {
    final /* synthetic */ oqd a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqg(oqd oqdVar) {
        super(2);
        this.a = oqdVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        int i;
        int intValue = ((Number) obj).intValue();
        oel oelVar = (oel) obj2;
        oem key = oelVar.getKey();
        oel oelVar2 = this.a.b.get(key);
        if (key != olm.c) {
            if (oelVar != oelVar2) {
                i = Integer.MIN_VALUE;
            } else {
                i = intValue + 1;
            }
            return Integer.valueOf(i);
        }
        olm olmVar = (olm) oelVar2;
        ogo.c(oelVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        olm olmVar2 = (olm) oelVar;
        while (true) {
            if (olmVar2 == null) {
                olmVar2 = null;
                break;
            } else if (olmVar2 == olmVar || !(olmVar2 instanceof oro)) {
                break;
            } else {
                ojr E = ((oro) olmVar2).E();
                if (E != null) {
                    olmVar2 = E.c();
                } else {
                    olmVar2 = null;
                }
            }
        }
        if (olmVar2 == olmVar) {
            if (olmVar != null) {
                intValue++;
            }
            return Integer.valueOf(intValue);
        }
        throw new IllegalStateException("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + olmVar2 + ", expected child of " + olmVar + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'");
    }
}
