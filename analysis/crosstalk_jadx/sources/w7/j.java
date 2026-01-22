package w7;

import h8.o;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends i {
    public static final File a(File file, File target, boolean z9, int i10) {
        kotlin.jvm.internal.k.e(file, "<this>");
        kotlin.jvm.internal.k.e(target, "target");
        if (file.exists()) {
            if (target.exists()) {
                if (!z9) {
                    throw new d(file, target, "The destination file already exists.");
                }
                if (!target.delete()) {
                    throw new d(file, target, "Tried to overwrite the destination, but failed to delete it.");
                }
            }
            if (!file.isDirectory()) {
                File parentFile = target.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                    a.a(fileInputStream, fileOutputStream, i10);
                    b.a(fileOutputStream, null);
                    b.a(fileInputStream, null);
                } finally {
                }
            } else if (!target.mkdirs()) {
                throw new e(file, target, "Failed to create target directory.");
            }
            return target;
        }
        throw new k(file, null, "The source file doesn't exist.", 2, null);
    }

    public static /* synthetic */ File b(File file, File file2, boolean z9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 8192;
        }
        return a(file, file2, z9, i10);
    }

    public static String c(File file) {
        String V;
        kotlin.jvm.internal.k.e(file, "<this>");
        String name = file.getName();
        kotlin.jvm.internal.k.d(name, "name");
        V = o.V(name, '.', "");
        return V;
    }
}
