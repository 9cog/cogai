package x5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
/* loaded from: classes.dex */
public class n {

    /* renamed from: b  reason: collision with root package name */
    public static final c5.c<?> f16388b = c5.c.a(n.class).b(c5.o.g(i.class)).b(c5.o.g(Context.class)).d(new c5.g() { // from class: x5.f0
        @Override // c5.g
        public final Object a(c5.d dVar) {
            return new n((Context) dVar.a(Context.class));
        }
    }).c();

    /* renamed from: a  reason: collision with root package name */
    protected final Context f16389a;

    public n(Context context) {
        this.f16389a = context;
    }

    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }

    protected final SharedPreferences b() {
        return this.f16389a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
