package w2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import b3.r;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final Lock f15835c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    private static a f15836d;

    /* renamed from: a  reason: collision with root package name */
    private final Lock f15837a = new ReentrantLock();

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f15838b;

    a(Context context) {
        this.f15838b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static a a(Context context) {
        r.k(context);
        Lock lock = f15835c;
        lock.lock();
        try {
            if (f15836d == null) {
                f15836d = new a(context.getApplicationContext());
            }
            a aVar = f15836d;
            lock.unlock();
            return aVar;
        } catch (Throwable th) {
            f15835c.unlock();
            throw th;
        }
    }

    private static final String d(String str, String str2) {
        return str + ":" + str2;
    }

    public GoogleSignInAccount b() {
        String c10;
        String c11 = c("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(c11) || (c10 = c(d("googleSignInAccount", c11))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.w(c10);
        } catch (JSONException unused) {
            return null;
        }
    }

    protected final String c(String str) {
        this.f15837a.lock();
        try {
            return this.f15838b.getString(str, null);
        } finally {
            this.f15837a.unlock();
        }
    }
}
