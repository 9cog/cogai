package k9;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static c f11429a;

    private c() {
    }

    public static c a() {
        if (f11429a == null) {
            f11429a = new c();
        }
        return f11429a;
    }

    public boolean b(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public boolean c(Boolean bool, Boolean bool2) {
        return bool == null ? b(bool2) : b(bool);
    }
}
