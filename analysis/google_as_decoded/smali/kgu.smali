.class public final Lkgu;
.super Lmnv;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lkgu;

.field private static volatile b:Lmpr;


# instance fields
.field private c:I

.field private d:Ljava/lang/String;

.field private e:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkgu;

    .line 2
    .line 3
    invoke-direct {v0}, Lkgu;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lkgu;->a:Lkgu;

    .line 7
    .line 8
    const-class v1, Lkgu;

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
    .locals 1

    .line 1
    invoke-direct {p0}, Lmnv;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    iput-byte v0, p0, Lkgu;->e:B

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lkgu;->d:Ljava/lang/String;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public static synthetic a(Lkgu;)V
    .locals 1

    .line 1
    iget v0, p0, Lkgu;->c:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, Lkgu;->c:I

    .line 6
    .line 7
    const-string v0, "ScreenOcr"

    .line 8
    .line 9
    iput-object v0, p0, Lkgu;->d:Ljava/lang/String;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lmny;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p3, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    throw p3

    .line 10
    :pswitch_0
    sget-object p0, Lkgu;->b:Lmpr;

    .line 11
    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    const-class p1, Lkgu;

    .line 15
    .line 16
    monitor-enter p1

    .line 17
    :try_start_0
    sget-object p0, Lkgu;->b:Lmpr;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lmnt;

    .line 22
    .line 23
    sget-object p2, Lkgu;->a:Lkgu;

    .line 24
    .line 25
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 26
    .line 27
    .line 28
    sput-object p0, Lkgu;->b:Lmpr;

    .line 29
    .line 30
    :cond_0
    monitor-exit p1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p0

    .line 35
    :cond_1
    :goto_0
    return-object p0

    .line 36
    :pswitch_1
    sget-object p0, Lkgu;->a:Lkgu;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_2
    new-instance p0, Lmnu;

    .line 40
    .line 41
    sget-object p1, Lkgu;->a:Lkgu;

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lmnu;-><init>(Lmnv;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_3
    new-instance p0, Lkgu;

    .line 48
    .line 49
    invoke-direct {p0}, Lkgu;-><init>()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_4
    const-string p0, "c"

    .line 54
    .line 55
    const-string p1, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002\u1008\u0001"

    .line 56
    .line 57
    const-string p2, "d"

    .line 58
    .line 59
    filled-new-array {p0, p2}, [Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    sget-object p2, Lkgu;->a:Lkgu;

    .line 64
    .line 65
    invoke-static {p2, p1, p0}, Lkgu;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_5
    if-nez p2, :cond_2

    .line 71
    .line 72
    const/4 p1, 0x0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    const/4 p1, 0x1

    .line 75
    :goto_1
    iput-byte p1, p0, Lkgu;->e:B

    .line 76
    .line 77
    return-object p3

    .line 78
    :pswitch_6
    iget-byte p0, p0, Lkgu;->e:B

    .line 79
    .line 80
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
