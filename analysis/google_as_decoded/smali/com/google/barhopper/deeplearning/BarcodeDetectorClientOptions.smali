.class public final Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;
.super Lmnz;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

.field private static volatile b:Lmpr;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 7
    .line 8
    const-class v1, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lmnz;->registerDefaultInstance(Ljava/lang/Class;Lmnz;)V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lmnz;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lmmy;->b:Lmmy;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lmny;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_7

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    const/4 p2, 0x0

    .line 9
    if-eq p0, p1, :cond_6

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    if-eq p0, p1, :cond_5

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq p0, p1, :cond_4

    .line 16
    .line 17
    const/4 p1, 0x5

    .line 18
    if-eq p0, p1, :cond_3

    .line 19
    .line 20
    const/4 p1, 0x6

    .line 21
    if-ne p0, p1, :cond_2

    .line 22
    .line 23
    sget-object p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->b:Lmpr;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    const-class p1, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 28
    .line 29
    monitor-enter p1

    .line 30
    :try_start_0
    sget-object p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->b:Lmpr;

    .line 31
    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    new-instance p0, Lmnt;

    .line 35
    .line 36
    sget-object p2, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 37
    .line 38
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 39
    .line 40
    .line 41
    sput-object p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->b:Lmpr;

    .line 42
    .line 43
    :cond_0
    monitor-exit p1

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p0

    .line 48
    :cond_1
    :goto_0
    return-object p0

    .line 49
    :cond_2
    throw p2

    .line 50
    :cond_3
    sget-object p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    new-instance p0, Lmns;

    .line 54
    .line 55
    sget-object p1, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lmns;-><init>(Lmnz;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_5
    new-instance p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 62
    .line 63
    invoke-direct {p0}, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;-><init>()V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_6
    sget-object p0, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->a:Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;

    .line 68
    .line 69
    const-string p1, "\u0004\u0000"

    .line 70
    .line 71
    invoke-static {p0, p1, p2}, Lcom/google/barhopper/deeplearning/BarcodeDetectorClientOptions;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_7
    const/4 p0, 0x1

    .line 77
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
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
