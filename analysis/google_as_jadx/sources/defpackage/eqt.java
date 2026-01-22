package defpackage;

import android.text.TextUtils;
/* compiled from: PG */
/* renamed from: eqt  reason: default package */
/* loaded from: classes.dex */
public final class eqt implements brk {
    public static final dyt a = new dyu(dyv.class, "batch_text_input");
    public static final dyt b = new dyu(dyv.class, "batch_text_output");
    private static final lph c = fmi.a;
    private final int d;
    private final int e;
    private final int f;
    private final long g;
    private final dyt h;
    private final dyt i;
    private long k = 0;
    private long j = 0;

    public eqt(int i, int i2, int i3, long j, dyt dytVar, dyt dytVar2) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = j;
        this.h = dytVar;
        this.i = dytVar2;
        ((lpe) c.m().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/BatchTextAnnotator", "<init>", 141, "BatchTextAnnotator.java")).L("--- Creating BatchTextAnnotator with maxBatchedRequests: %d, flushRequestThreshold: %d, flushCharThreshold: %d, minTimeBetweenFlushMs: %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Long.valueOf(j));
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        String D;
        String str2;
        eqo eqoVar = (eqo) bqqVar.c(bqqVar.a(), this.i);
        if (eqoVar == null) {
            eqoVar = new eqo(this.d, this.e, this.f, this.g);
            bqqVar.e(this.i, eqoVar);
        }
        brd g = bqqVar.a().g();
        bqx bqxVar = (bqx) bqjVar;
        bqz bqzVar = bqxVar.i;
        if (bqzVar != null && (str2 = bqzVar.a) != null) {
            this.j++;
            this.k += str2.length();
            hdo hdoVar = (hdo) g;
            hdoVar.v++;
            hdoVar.w += str2.length();
        }
        hdg c2 = bqqVar.a().e().c(bqxVar.e);
        bqz bqzVar2 = bqxVar.i;
        if (bqzVar2 != null && (str = bqzVar2.a) != null) {
            if (c2 == null) {
                D = null;
            } else {
                D = c2.b.D();
            }
            long j = bqxVar.b;
            if (!TextUtils.isEmpty(str)) {
                if (eqoVar.b > 0 && eqoVar.f.a.size() >= eqoVar.b) {
                    eqoVar.g++;
                    eqoVar.f.b -= ((String) ((iir) eqoVar.f.a.removeFirst()).b).length();
                }
                eqn eqnVar = eqoVar.f;
                eqnVar.b += str.length();
                eqnVar.a.addLast(new iir(str, j, hgz.ax(D)));
                if (eqoVar.d > 0) {
                    iir iirVar = (iir) eqoVar.f.a.peekFirst();
                    while (iirVar != null) {
                        eqn eqnVar2 = eqoVar.f;
                        if (eqnVar2.b - ((String) iirVar.b).length() <= eqoVar.d) {
                            break;
                        }
                        eqn eqnVar3 = eqoVar.f;
                        eqnVar3.b -= ((String) ((iir) eqnVar2.a.removeFirst()).b).length();
                        iirVar = (iir) eqnVar3.a.peekFirst();
                    }
                }
            }
        }
        ((lpe) c.l().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/BatchTextAnnotator", "annotate", 82, "BatchTextAnnotator.java")).E("--- BatchTextAnnotator processed %s, total size %d events", bqxVar.i, eqoVar.a());
        bqqVar.d(this.h, dyv.a);
    }

    @Override // defpackage.bre
    public final void b() {
    }
}
