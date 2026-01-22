.class public final Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public a:J

.field private final b:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lmid;->a()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(IJJ)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 11
    .line 12
    invoke-static {p1, p2, p3, p4, p5}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->nativeNewWithOffset(IJJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p1

    .line 16
    iput-wide p1, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 17
    .line 18
    const-wide/16 p3, 0x0

    .line 19
    .line 20
    cmp-long p0, p1, p3

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string p1, "Couldn\'t initialize LangId from given file descriptor."

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method private native nativeClose(J)V
.end method

.method private native nativeGetLangIdNoiseThreshold(J)F
.end method

.method private native nativeGetMinTextSizeInBytes(J)I
.end method

.method private native nativeGetVersion(J)I
.end method

.method private static native nativeNewWithOffset(IJJ)J
.end method


# virtual methods
.method public final a()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->nativeGetVersion(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final close()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->nativeClose(J)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    iput-wide v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method protected final finalize()V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 10
    .line 11
    .line 12
    throw v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method getLangIdNoiseThreshold()F
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->nativeGetLangIdNoiseThreshold(J)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method getMinTextSizeInBytes()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->a:J

    .line 2
    .line 3
    invoke-direct {p0, v0, v1}, Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel;->nativeGetMinTextSizeInBytes(J)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public native nativeDetectLanguages(JLjava/lang/String;)[Lcom/google/knowledge/cerebra/sense/textclassifier/lib3/LangIdModel$LanguageResult;
.end method

.method public native nativeGetLangIdThreshold(J)F
.end method
