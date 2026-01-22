package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gzv  reason: default package */
/* loaded from: classes.dex */
public final class gzv implements brk {
    public static final dyt a = new dyu(dyv.class, "conversation_view_appeared");
    private static final lph b = flh.a;
    private static final dyt[] c = {gzb.a, gzk.a};
    private static final dyt[] d = {gyo.a, gyo.b, gyo.e, gyo.c, gyo.d};
    private lgy e;
    private final gzc f;

    public gzv(gzc gzcVar) {
        this.f = gzcVar;
    }

    private final synchronized lgy c() {
        if (this.e == null) {
            this.e = (lgy) Collection.EL.stream(this.f.d()).map(new Function() { // from class: gzu
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    if (r1 != 0) {
                        return hac.a((mfp) obj);
                    }
                    return ((hac) obj).b;
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(lre.h(new Function() { // from class: gzu
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    if (r1 != 0) {
                        return hac.a((mfp) obj);
                    }
                    return ((hac) obj).b;
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }));
        }
        return this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
        if (r10 != false) goto L43;
     */
    @Override // defpackage.bre
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String ax;
        boolean z;
        mfe mfeVar;
        String packageName = bqqVar.a().d().b.getPackageName();
        String className = bqqVar.a().d().b.getClassName();
        mfp mfpVar = (mfp) this.f.c(packageName, className).orElse(null);
        if (mfpVar == null) {
            ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageActivitySupervisor", "annotate", 76, "MessageActivitySupervisor.java")).G("[MessageActivitySupervisor] No rules match package %s, activity %s.", packageName, className);
            return;
        }
        bqx bqxVar = (bqx) bqjVar;
        bqp bqpVar = bqxVar.c;
        if (bqpVar == null) {
            ax = "";
        } else {
            ax = hgz.ax(bqpVar.a);
        }
        if (!ax.isEmpty()) {
            ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageActivitySupervisor", "annotate", 86, "MessageActivitySupervisor.java")).v("[MessageActivitySupervisor] Update task locusId %s", ax);
            bqqVar.e(gzg.a, new dyx(ax));
        }
        boolean z2 = true;
        if (bqxVar.a.equals(bqw.CONTEXT_UPDATED) && (mfpVar.b & 32) != 0 && ax.equals(mfpVar.i)) {
            z = true;
        } else {
            z = false;
        }
        if (bqxVar.a.equals(bqw.SESSION_PAUSED)) {
            z2 = z;
        }
        ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageActivitySupervisor", "clearAnnotations", 129, "MessageActivitySupervisor.java")).K("[MessageActivitySupervisor] [componentName=%s][event.type=%s][isLocusIdExitEvent=%s]", bqqVar.a().d().b, bqxVar.a, Boolean.valueOf(z2));
        for (hdg hdgVar : bqqVar.a().e().a()) {
            dyt[] dytVarArr = c;
            int length = dytVarArr.length;
            for (int i = 0; i < 2; i++) {
                bqqVar.g(hdgVar, dytVarArr[i], null);
            }
        }
        if (z2) {
            dyt[] dytVarArr2 = d;
            int length2 = dytVarArr2.length;
            for (int i2 = 0; i2 < 5; i2++) {
                bqqVar.e(dytVarArr2[i2], null);
            }
        }
        hac hacVar = (hac) c().get(packageName);
        if (hacVar != null) {
            mfeVar = (mfe) hacVar.c.getOrDefault(className, mfe.UNKNOWN_ACTIVITY);
        } else {
            mfeVar = mfe.UNKNOWN_ACTIVITY;
        }
        if (mfeVar.equals(mfe.CONVERSATION_VIEW)) {
            if (bqxVar.a.equals(bqw.VIEW_TREE_APPEARED) && ((mfpVar.b & 32) == 0 || !gzg.a(bqqVar).equals(mfpVar.i))) {
                ((lpe) b.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageActivitySupervisor", "annotate", 111, "MessageActivitySupervisor.java")).v("[MessageActivitySupervisor] CONVERSATION_VIEW_APPEARED with [%s]", gzg.a(bqqVar));
                bqqVar.d(a, dyv.a);
            }
            bqw bqwVar = bqxVar.a;
            if (!bqx.b(bqwVar) && !bqwVar.equals(bqw.CONTEXT_UPDATED)) {
                return;
            }
            bqqVar.d(gza.a, new gza(mfeVar));
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
