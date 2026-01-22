package g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class f extends g.a<Intent, f.a> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8948a = new a(null);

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
    public Intent a(Context context, Intent input) {
        k.e(context, "context");
        k.e(input, "input");
        return input;
    }

    @Override // g.a
    /* renamed from: e */
    public f.a c(int i10, Intent intent) {
        return new f.a(i10, intent);
    }
}
