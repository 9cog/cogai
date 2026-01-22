package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: fcp  reason: default package */
/* loaded from: classes.dex */
final class fcp extends ogp implements oft {
    final /* synthetic */ String a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcp(int i) {
        super(1);
        this.b = i;
        this.a = "DELETE FROM echo_events where length(blob) > 5000";
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        aih l;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                bdx bdxVar = (bdx) obj;
                ogo.e(bdxVar, "_connection");
                l = bdxVar.l(this.a);
                try {
                    int w = wn.w(l, "event_id");
                    int w2 = wn.w(l, "entity_type");
                    int w3 = wn.w(l, "entity_version");
                    int w4 = wn.w(l, "trigger_time");
                    int w5 = wn.w(l, "blob");
                    ArrayList arrayList = new ArrayList();
                    while (l.m()) {
                        arrayList.add(new fcs((int) l.c(w), (int) l.c(w2), (int) l.c(w3), l.c(w4), l.n(w5)));
                    }
                    return arrayList;
                } finally {
                }
            }
            bdx bdxVar2 = (bdx) obj;
            ogo.e(bdxVar2, "_connection");
            l = bdxVar2.l(this.a);
            try {
                l.m();
                l.j();
                return ocn.a;
            } finally {
            }
        }
        bdx bdxVar3 = (bdx) obj;
        ogo.e(bdxVar3, "_connection");
        l = bdxVar3.l(this.a);
        try {
            l.m();
            l.j();
            return ocn.a;
        } finally {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcp(int i, byte[] bArr) {
        super(1);
        this.b = i;
        this.a = "DELETE FROM echo_events";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcp(int i, char[] cArr) {
        super(1);
        this.b = i;
        this.a = "SELECT * FROM echo_events ORDER BY trigger_time asc; ";
    }
}
