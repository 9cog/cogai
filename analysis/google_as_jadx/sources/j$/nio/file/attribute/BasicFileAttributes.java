package j$.nio.file.attribute;
/* loaded from: classes2.dex */
public interface BasicFileAttributes {
    x creationTime();

    Object fileKey();

    boolean isDirectory();

    boolean isOther();

    boolean isRegularFile();

    boolean isSymbolicLink();

    x lastAccessTime();

    x lastModifiedTime();

    long size();
}
