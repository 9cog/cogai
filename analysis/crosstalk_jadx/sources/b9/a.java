package b9;
/* loaded from: classes.dex */
public class a extends Exception {

    /* renamed from: e  reason: collision with root package name */
    final String f5768e;

    /* renamed from: f  reason: collision with root package name */
    final String f5769f;

    public a(String str, String str2, String str3) {
        super(str2);
        this.f5768e = str;
        this.f5769f = str3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2, String str3, Exception exc) {
        super(str2);
        this.f5768e = str;
        this.f5769f = str3;
        setStackTrace(exc.getStackTrace());
    }

    public final String a() {
        return this.f5768e;
    }

    public String b() {
        return this.f5769f;
    }
}
