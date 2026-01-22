package defpackage;

import j$.io.FileRetargetClass;
import j$.nio.file.Files;
import j$.nio.file.LinkOption;
import j$.nio.file.Path;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.NoSuchFileException;
/* compiled from: PG */
/* renamed from: ozn  reason: default package */
/* loaded from: classes.dex */
public final class ozn {
    public static final BigInteger a;
    public static final BigInteger b;
    public static final BigInteger c;
    public static final BigInteger d;
    public static final BigInteger e;
    public static final BigInteger f;

    static {
        BigInteger valueOf = BigInteger.valueOf(1024L);
        a = valueOf;
        BigInteger multiply = valueOf.multiply(valueOf);
        b = multiply;
        BigInteger multiply2 = valueOf.multiply(multiply);
        c = multiply2;
        BigInteger multiply3 = valueOf.multiply(multiply2);
        d = multiply3;
        BigInteger multiply4 = valueOf.multiply(multiply3);
        e = multiply4;
        valueOf.multiply(multiply4);
        BigInteger multiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f = multiply5;
        valueOf.multiply(multiply5);
    }

    public static void a(File file) {
        ozu c2;
        Objects.requireNonNull(file, "file");
        try {
            Path path = FileRetargetClass.toPath(file);
            LinkOption[] linkOptionArr = pab.a;
            paf[] pafVarArr = {paf.a};
            if (Files.isDirectory(path, linkOptionArr)) {
                ozx ozxVar = new ozx(new ozu(), linkOptionArr, pafVarArr, new String[0]);
                Files.walkFileTree(path, ozxVar);
                c2 = ((ozw) ozxVar).a;
            } else {
                c2 = pab.c(path, linkOptionArr, pafVarArr);
            }
            if (c2.c.a < 1 && c2.b.a < 1) {
                throw new FileNotFoundException("File does not exist: ".concat(String.valueOf(String.valueOf(file))));
            }
        } catch (NoSuchFileException e2) {
            FileNotFoundException fileNotFoundException = new FileNotFoundException("Cannot delete file: ".concat(String.valueOf(String.valueOf(file))));
            fileNotFoundException.initCause(e2);
            throw fileNotFoundException;
        } catch (IOException e3) {
            throw new IOException("Cannot delete file: ".concat(String.valueOf(String.valueOf(file))), e3);
        }
    }
}
