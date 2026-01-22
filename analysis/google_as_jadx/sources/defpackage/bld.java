package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: bld  reason: default package */
/* loaded from: classes.dex */
final class bld extends ogp implements oft {
    final /* synthetic */ String a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld(int i) {
        super(1);
        this.b = i;
        this.a = "DELETE FROM action_invocations";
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
                    int w = wn.w(l, "app_key");
                    int w2 = wn.w(l, "frequency_score");
                    int w3 = wn.w(l, "last_invoke_time_in_millis");
                    ArrayList arrayList = new ArrayList();
                    while (l.m()) {
                        arrayList.add(new bla(l.e(w), l.a(w2), l.c(w3)));
                    }
                    return arrayList;
                } finally {
                }
            }
            bdx bdxVar2 = (bdx) obj;
            ogo.e(bdxVar2, "_connection");
            l = bdxVar2.l(this.a);
            try {
                int i2 = 0;
                if (l.m()) {
                    i2 = (int) l.c(0);
                }
                l.j();
                return Integer.valueOf(i2);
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
    public bld(int i, byte[] bArr) {
        super(1);
        this.b = i;
        this.a = "SELECT COUNT(*) FROM action_invocations";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bld(int i, char[] cArr) {
        super(1);
        this.b = i;
        this.a = "SELECT * from action_invocations";
    }
}
