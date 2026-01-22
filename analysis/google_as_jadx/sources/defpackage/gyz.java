package defpackage;

import android.os.Trace;
import java.util.Set;
/* compiled from: PG */
/* renamed from: gyz  reason: default package */
/* loaded from: classes.dex */
public final class gyz implements brk {
    private static final lph a = flh.a;
    private final lhz b;
    private final gzc c;

    public gyz(Set set, gzc gzcVar) {
        this.b = lhz.G(set);
        this.c = gzcVar;
    }

    @Override // defpackage.bre
    public final /* bridge */ /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        lgq lgqVar;
        String packageName = bqqVar.a().d().b.getPackageName();
        String className = bqqVar.a().d().b.getClassName();
        if (((mfp) this.c.c(packageName, className).orElse(null)) == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageTurnBroadcaster", "annotate", 42, "MessageTurnBroadcaster.java")).G("[MessageTurnBroadcaster] No rules match package %s, activity %s.", packageName, className);
            return;
        }
        Trace.beginSection("MTB");
        gvt gvtVar = (gvt) bqqVar.b(gvt.a);
        if (gvtVar != null) {
            lgq lgqVar2 = gvtVar.g;
            if (lgqVar2 != null && !lgqVar2.isEmpty()) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageTurnBroadcaster", "annotate", 54, "MessageTurnBroadcaster.java")).s("[MessageTurnBroadcaster] onConversationTurn event sent");
                lnq it = this.b.iterator();
                while (it.hasNext()) {
                    ((gvv) it.next()).g(gvtVar.f, lgqVar2, gvtVar.h, gvtVar.i);
                }
            }
        } else {
            gvt gvtVar2 = (gvt) bqqVar.b(gvt.d);
            if (gvtVar2 != null && (lgqVar = gvtVar2.g) != null && !lgqVar.isEmpty()) {
                lnq it2 = this.b.iterator();
                while (it2.hasNext()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/broadcasters/MessageTurnBroadcaster", "annotate", 71, "MessageTurnBroadcaster.java")).s("[MessageTurnBroadcaster] Calling listeners for zero state");
                    ((gvv) it2.next()).g(gvtVar2.f, lgqVar, gvtVar2.h, gvtVar2.i);
                }
            }
        }
        Trace.endSection();
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
