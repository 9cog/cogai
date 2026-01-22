package n8;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public static final l f12133a = new l();

    private l() {
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        List<S> F;
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            F = p7.v.F(ServiceLoader.load(cls, classLoader));
            return F;
        }
    }

    private final List<String> e(URL url) {
        boolean p10;
        String U;
        String Z;
        String U2;
        String url2 = url.toString();
        p10 = h8.n.p(url2, "jar", false, 2, null);
        if (!p10) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> f10 = f12133a.f(bufferedReader);
                w7.b.a(bufferedReader, null);
                return f10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    w7.b.a(bufferedReader, th);
                    throw th2;
                }
            }
        }
        U = h8.o.U(url2, "jar:file:", null, 2, null);
        Z = h8.o.Z(U, '!', null, 2, null);
        U2 = h8.o.U(url2, "!/", null, 2, null);
        JarFile jarFile = new JarFile(Z, false);
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(U2)), "UTF-8"));
            List<String> f11 = f12133a.f(bufferedReader2);
            w7.b.a(bufferedReader2, null);
            jarFile.close();
            return f11;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                try {
                    jarFile.close();
                    throw th4;
                } catch (Throwable th5) {
                    o7.b.a(th3, th5);
                    throw th3;
                }
            }
        }
    }

    private final List<String> f(BufferedReader bufferedReader) {
        List<String> F;
        String a02;
        CharSequence b02;
        boolean z9;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                F = p7.v.F(linkedHashSet);
                return F;
            }
            a02 = h8.o.a0(readLine, "#", null, 2, null);
            b02 = h8.o.b0(a02);
            String obj = b02.toString();
            int i10 = 0;
            while (true) {
                if (i10 >= obj.length()) {
                    z9 = true;
                    break;
                }
                char charAt = obj.charAt(i10);
                if (!(charAt == '.' || Character.isJavaIdentifierPart(charAt))) {
                    z9 = false;
                    break;
                }
                i10++;
            }
            if (!z9) {
                throw new IllegalArgumentException(("Illegal service provider class name: " + obj).toString());
            }
            if (obj.length() > 0) {
                linkedHashSet.add(obj);
            }
        }
    }

    public final List<v> c() {
        v vVar;
        if (m.a()) {
            try {
                ArrayList arrayList = new ArrayList(2);
                v vVar2 = null;
                try {
                    vVar = (v) v.class.cast(Class.forName("j8.a", true, v.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (ClassNotFoundException unused) {
                    vVar = null;
                }
                if (vVar != null) {
                    arrayList.add(vVar);
                }
                try {
                    vVar2 = (v) v.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, v.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (ClassNotFoundException unused2) {
                }
                if (vVar2 != null) {
                    arrayList.add(vVar2);
                    return arrayList;
                }
                return arrayList;
            } catch (Throwable unused3) {
                return b(v.class, v.class.getClassLoader());
            }
        }
        return b(v.class, v.class.getClassLoader());
    }

    public final <S> List<S> d(Class<S> cls, ClassLoader classLoader) {
        Set<String> J;
        int i10;
        ArrayList<URL> list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        kotlin.jvm.internal.k.d(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            p7.s.k(arrayList, f12133a.e(url));
        }
        J = p7.v.J(arrayList);
        if (!J.isEmpty()) {
            i10 = p7.o.i(J, 10);
            ArrayList arrayList2 = new ArrayList(i10);
            for (String str : J) {
                arrayList2.add(f12133a.a(str, classLoader, cls));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }
}
