package p3;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    private final String f12526a;

    /* renamed from: b  reason: collision with root package name */
    private final b1 f12527b;

    /* renamed from: c  reason: collision with root package name */
    private b1 f12528c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ d1(String str, c1 c1Var) {
        b1 b1Var = new b1(null);
        this.f12527b = b1Var;
        this.f12528c = b1Var;
        str.getClass();
        this.f12526a = str;
    }

    public final d1 a(String str, Object obj) {
        b1 b1Var = new b1(null);
        this.f12528c.f12524c = b1Var;
        this.f12528c = b1Var;
        b1Var.f12523b = obj;
        b1Var.f12522a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f12526a);
        sb.append('{');
        b1 b1Var = this.f12527b.f12524c;
        String str = "";
        while (b1Var != null) {
            Object obj = b1Var.f12523b;
            sb.append(str);
            String str2 = b1Var.f12522a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String deepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
            }
            b1Var = b1Var.f12524c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
