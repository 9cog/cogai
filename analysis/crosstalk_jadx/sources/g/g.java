package g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class g extends g.a<f.g, f.a> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8949a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // g.a
    /* renamed from: d */
    public Intent a(Context context, f.g input) {
        k.e(context, "context");
        k.e(input, "input");
        Intent putExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input);
        k.d(putExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        return putExtra;
    }

    @Override // g.a
    /* renamed from: e */
    public f.a c(int i10, Intent intent) {
        return new f.a(i10, intent);
    }
}
