package j$.nio.file.attribute;

import java.util.Set;
/* loaded from: classes2.dex */
public interface PosixFileAttributes extends BasicFileAttributes {
    y group();

    F owner();

    Set<PosixFilePermission> permissions();
}
