package j$.nio.file;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FileVisitResult {
    public static final FileVisitResult CONTINUE;
    public static final FileVisitResult SKIP_SIBLINGS;
    public static final FileVisitResult SKIP_SUBTREE;
    public static final FileVisitResult TERMINATE;
    private static final /* synthetic */ FileVisitResult[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Enum, j$.nio.file.FileVisitResult] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, j$.nio.file.FileVisitResult] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, j$.nio.file.FileVisitResult] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, j$.nio.file.FileVisitResult] */
    static {
        ?? r4 = new Enum("CONTINUE", 0);
        CONTINUE = r4;
        ?? r5 = new Enum("TERMINATE", 1);
        TERMINATE = r5;
        ?? r6 = new Enum("SKIP_SUBTREE", 2);
        SKIP_SUBTREE = r6;
        ?? r7 = new Enum("SKIP_SIBLINGS", 3);
        SKIP_SIBLINGS = r7;
        a = new FileVisitResult[]{r4, r5, r6, r7};
    }

    public static FileVisitResult valueOf(String str) {
        return (FileVisitResult) Enum.valueOf(FileVisitResult.class, str);
    }

    public static FileVisitResult[] values() {
        return (FileVisitResult[]) a.clone();
    }
}
