package defpackage;

import android.content.ComponentName;
import android.text.TextUtils;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: eqs  reason: default package */
/* loaded from: classes.dex */
public final class eqs implements brk {
    private static final lph a = flb.a;
    private final Pattern b;
    private ComponentName c;

    public eqs(Pattern pattern) {
        this.b = pattern;
    }

    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        ComponentName componentName = bqqVar.a().d().b;
        bqx bqxVar = (bqx) bqjVar;
        long j = bqxVar.b;
        if (j == -1) {
            j = bqqVar.a().a();
        }
        if (j != -1) {
            int ordinal = bqxVar.a.ordinal();
            if (ordinal == 3 || (ordinal == 9 && TextUtils.isEmpty(bqxVar.d))) {
                if (this.b.matcher(componentName.getPackageName()).matches()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/AppSwitchAnnotator", "annotate", 38, "AppSwitchAnnotator.java")).K("[AppSwitchAnnotator] Ignoring activity switch to %s/%s [%s]", componentName.getPackageName(), componentName.getClassName(), dys.a(j));
                } else if (!componentName.equals(this.c)) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/AppSwitchAnnotator", "annotate", 49, "AppSwitchAnnotator.java")).K("[AppSwitchActivity] Observed activity switch to %s/%s [%s]", componentName.getPackageName(), componentName.getClassName(), dys.a(j));
                    mns createBuilder = jbo.a.createBuilder();
                    String packageName = componentName.getPackageName();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mnz mnzVar = createBuilder.b;
                    jbo jboVar = (jbo) mnzVar;
                    packageName.getClass();
                    jboVar.b |= 1;
                    jboVar.c = packageName;
                    if (!mnzVar.isMutable()) {
                        createBuilder.o();
                    }
                    jbo jboVar2 = (jbo) createBuilder.b;
                    jboVar2.b |= 2;
                    jboVar2.d = j;
                    bqqVar.d(eqk.a, new eqk((jbo) createBuilder.m()));
                    this.c = componentName;
                }
            }
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
