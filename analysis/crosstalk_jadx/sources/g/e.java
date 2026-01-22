package g;

import android.content.Context;
import android.content.Intent;
import g.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import o7.j;
import o7.o;
import p7.d0;
import p7.e0;
import p7.v;
/* loaded from: classes.dex */
public final class e extends g.a<String[], Map<String, Boolean>> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8947a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Intent a(String[] input) {
            k.e(input, "input");
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            k.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }
    }

    @Override // g.a
    /* renamed from: d */
    public Intent a(Context context, String[] input) {
        k.e(context, "context");
        k.e(input, "input");
        return f8947a.a(input);
    }

    @Override // g.a
    /* renamed from: e */
    public a.C0128a<Map<String, Boolean>> b(Context context, String[] input) {
        int a10;
        int a11;
        Map d10;
        k.e(context, "context");
        k.e(input, "input");
        boolean z9 = true;
        if (input.length == 0) {
            d10 = e0.d();
            return new a.C0128a<>(d10);
        }
        int length = input.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            if (!(androidx.core.content.a.a(context, input[i10]) == 0)) {
                z9 = false;
                break;
            }
            i10++;
        }
        if (z9) {
            a10 = d0.a(input.length);
            a11 = e8.f.a(a10, 16);
            LinkedHashMap linkedHashMap = new LinkedHashMap(a11);
            for (String str : input) {
                j a12 = o.a(str, Boolean.TRUE);
                linkedHashMap.put(a12.c(), a12.d());
            }
            return new a.C0128a<>(linkedHashMap);
        }
        return null;
    }

    @Override // g.a
    /* renamed from: f */
    public Map<String, Boolean> c(int i10, Intent intent) {
        Map<String, Boolean> d10;
        List j10;
        List K;
        Map<String, Boolean> j11;
        Map<String, Boolean> d11;
        Map<String, Boolean> d12;
        if (i10 != -1) {
            d12 = e0.d();
            return d12;
        } else if (intent == null) {
            d11 = e0.d();
            return d11;
        } else {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                d10 = e0.d();
                return d10;
            }
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i11 : intArrayExtra) {
                arrayList.add(Boolean.valueOf(i11 == 0));
            }
            j10 = p7.j.j(stringArrayExtra);
            K = v.K(j10, arrayList);
            j11 = e0.j(K);
            return j11;
        }
    }
}
