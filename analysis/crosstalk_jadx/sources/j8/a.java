package j8;

import android.os.Looper;
import i8.a2;
import java.util.List;
import n8.v;
/* loaded from: classes.dex */
public final class a implements v {
    @Override // n8.v
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // n8.v
    public a2 b(List<? extends v> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new c(e.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // n8.v
    public int c() {
        return 1073741823;
    }
}
