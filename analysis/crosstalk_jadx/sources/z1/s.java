package z1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class s {

    /* renamed from: b  reason: collision with root package name */
    public View f16757b;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f16756a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<l> f16758c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public s(View view) {
        this.f16757b = view;
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            return this.f16757b == sVar.f16757b && this.f16756a.equals(sVar.f16756a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f16757b.hashCode() * 31) + this.f16756a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f16757b + "\n") + "    values:";
        for (String str2 : this.f16756a.keySet()) {
            str = str + "    " + str2 + ": " + this.f16756a.get(str2) + "\n";
        }
        return str;
    }
}
