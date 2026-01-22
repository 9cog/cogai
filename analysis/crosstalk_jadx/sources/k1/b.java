package k1;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.emoji2.text.n;
/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f11064a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f11065b;

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f11066c;

    @SuppressLint({"PrivateApi"})
    private b() {
        try {
            f11066c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f11065b == null) {
            synchronized (f11064a) {
                if (f11065b == null) {
                    f11065b = new b();
                }
            }
        }
        return f11065b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f11066c;
        return cls != null ? n.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
