package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
/* compiled from: PG */
/* renamed from: hqf  reason: default package */
/* loaded from: classes.dex */
public final class hqf {
    private static final lob a = lob.m("com/google/android/libraries/assistant/soda/SodaDetectionHandlerUtils");
    private static final lgq b = lgq.n("/system/usr/srec", "/product/usr/srec");

    public static String a(String str, String str2) {
        lgq lgqVar = b;
        if (b(str)) {
            lnr listIterator = lgqVar.listIterator();
            while (listIterator.hasNext()) {
                String path = new File((String) listIterator.next(), str2).getPath();
                if (!b(path)) {
                    ((lnz) ((lnz) a.f()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandlerUtils", "getSodaResourceDir", 52, "SodaDetectionHandlerUtils.java")).G("LP directory (%s) is empty. Using LP from sysimg (%s).", str, path);
                    return path;
                }
            }
            throw new FileNotFoundException("No language pack found!");
        }
        return str;
    }

    private static boolean b(String str) {
        try {
            String[] list = new File(str).list();
            if (list != null) {
                if (list.length != 0) {
                    return false;
                }
            }
            return true;
        } catch (SecurityException e) {
            ((lnz) ((lnz) ((lnz) a.h()).i(e)).j("com/google/android/libraries/assistant/soda/SodaDetectionHandlerUtils", "isDirectoryEmpty", 66, "SodaDetectionHandlerUtils.java")).v("Read access to the directory is denied: %s", str);
            return true;
        }
    }
}
