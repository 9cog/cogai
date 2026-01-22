package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: av  reason: default package */
/* loaded from: classes.dex */
public final class av implements of {
    final /* synthetic */ bd a;
    private final /* synthetic */ int b;

    public av(bd bdVar, int i) {
        this.b = i;
        this.a = bdVar;
    }

    @Override // defpackage.of
    public final /* synthetic */ void a(Object obj) {
        int i;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                oe oeVar = (oe) obj;
                ay ayVar = (ay) this.a.p.pollFirst();
                if (ayVar == null) {
                    toString();
                    Log.w("FragmentManager", "No IntentSenders were started for ".concat(toString()));
                    return;
                }
                bcc bccVar = this.a.v;
                String str = ayVar.a;
                ac c = bccVar.c(str);
                if (c == null) {
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment ".concat(String.valueOf(str)));
                    return;
                } else {
                    c.Q(ayVar.b, oeVar.a, oeVar.b);
                    return;
                }
            }
            Map map = (Map) obj;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (true != ((Boolean) arrayList.get(i3)).booleanValue()) {
                    i = -1;
                } else {
                    i = 0;
                }
                iArr[i3] = i;
            }
            ay ayVar2 = (ay) this.a.p.pollFirst();
            if (ayVar2 == null) {
                toString();
                Log.w("FragmentManager", "No permissions were requested for ".concat(toString()));
                return;
            }
            bcc bccVar2 = this.a.v;
            String str2 = ayVar2.a;
            ac c2 = bccVar2.c(str2);
            if (c2 == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment ".concat(String.valueOf(str2)));
                return;
            } else {
                c2.at();
                return;
            }
        }
        oe oeVar2 = (oe) obj;
        ay ayVar3 = (ay) this.a.p.pollLast();
        if (ayVar3 == null) {
            toString();
            Log.w("FragmentManager", "No Activities were started for result for ".concat(toString()));
            return;
        }
        bcc bccVar3 = this.a.v;
        String str3 = ayVar3.a;
        ac c3 = bccVar3.c(str3);
        if (c3 == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment ".concat(String.valueOf(str3)));
        } else {
            c3.Q(ayVar3.b, oeVar2.a, oeVar2.b);
        }
    }
}
