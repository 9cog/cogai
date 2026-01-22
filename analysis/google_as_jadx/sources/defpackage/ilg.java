package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: ilg  reason: default package */
/* loaded from: classes.dex */
public final class ilg {
    public static final ilg a = new ilg();

    public static final List d(File file, FilenameFilter filenameFilter) {
        File[] listFiles;
        File[] fileArr;
        if (!file.isDirectory()) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/base/FileUtil", "listFiles", 145, "FileUtil.java")).v("isDirectory returned false while listing files for %s", file);
            fileArr = null;
        } else {
            if (filenameFilter != null) {
                listFiles = file.listFiles(filenameFilter);
            } else {
                listFiles = file.listFiles();
            }
            if (listFiles == null) {
                ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/base/FileUtil", "listFiles", 151, "FileUtil.java")).v("Failed to list files for directory %s", file);
            }
            fileArr = listFiles;
        }
        if (fileArr != null && fileArr.length != 0) {
            return Arrays.asList(fileArr);
        }
        return Collections.emptyList();
    }

    public static final List e(File file) {
        return d(file, null);
    }

    public final long a(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        long j = 0;
        for (File file2 : e(file)) {
            j += a(file2);
        }
        return j;
    }

    public final boolean b(String str, File file, its itsVar) {
        return c(str, file, imm.a, itsVar);
    }

    final boolean c(String str, File file, imm immVar, its itsVar) {
        loq loqVar;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        SystemClock.elapsedRealtime();
        if (file.isDirectory()) {
            for (File file2 : e(file)) {
                z &= c(str, file2, immVar, itsVar);
            }
        }
        String k = ina.k(str, ina.g(file));
        try {
            if (itsVar == its.DELETE_FETCHED) {
                loqVar = ilj.a.l();
            } else {
                loqVar = (lpe) ilj.a.f();
            }
            ((lpe) loqVar.j("com/google/android/libraries/micore/superpacks/base/FileUtil", "deleteFile", 103, "FileUtil.java")).G("Deleting file %s, reason: %s", k, itsVar);
        } catch (SecurityException e) {
            ((lpe) ((lpe) ((lpe) ilj.a.h()).i(e)).j("com/google/android/libraries/micore/superpacks/base/FileUtil", "deleteFile", 112, "FileUtil.java")).v("Security exception thrown when attempting deletion of %s", k);
        }
        if (!file.delete()) {
            ((lpe) ((lpe) ilj.a.h()).j("com/google/android/libraries/micore/superpacks/base/FileUtil", "deleteFile", 105, "FileUtil.java")).v("Failed to delete %s", k);
            z = false;
        }
        ilh.a();
        SystemClock.elapsedRealtime();
        return z;
    }
}
