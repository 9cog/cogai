package b3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
@Deprecated
/* loaded from: classes.dex */
public class o {

    /* renamed from: b  reason: collision with root package name */
    private static final j f5660b = new j("LibraryVersion", "");

    /* renamed from: c  reason: collision with root package name */
    private static final o f5661c = new o();

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap f5662a = new ConcurrentHashMap();

    protected o() {
    }

    public static o a() {
        return f5661c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(String str) {
        Object obj;
        InputStream inputStream;
        r.f(str, "Please provide a valid libraryName");
        if (this.f5662a.containsKey(str)) {
            return (String) this.f5662a.get(str);
        }
        Properties properties = new Properties();
        Object obj2 = null;
        obj2 = 0;
        obj2 = 0;
        InputStream inputStream2 = null;
        try {
            try {
                inputStream = o.class.getResourceAsStream(String.format("/%s.properties", str));
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e10) {
            e = e10;
            obj = null;
        }
        try {
            if (inputStream != null) {
                properties.load(inputStream);
                String property = properties.getProperty("version", null);
                f5660b.e("LibraryVersion", str + " version is " + property);
                obj2 = property;
            } else {
                f5660b.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
            }
        } catch (IOException e11) {
            e = e11;
            obj = obj2;
            inputStream2 = inputStream;
            f5660b.d("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
            Object obj3 = obj;
            inputStream = inputStream2;
            obj2 = obj3;
            if (inputStream != null) {
            }
            if (obj2 == 0) {
            }
            this.f5662a.put(str, obj2);
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            obj2 = inputStream;
            if (obj2 != null) {
                h3.f.a(obj2);
            }
            throw th;
        }
        if (inputStream != null) {
            h3.f.a(inputStream);
        }
        if (obj2 == 0) {
            f5660b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            obj2 = "UNKNOWN";
        }
        this.f5662a.put(str, obj2);
        return obj2;
    }
}
