.class public final Lmys;
.super Lmnv;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lmys;

.field private static volatile e:Lmpr;


# instance fields
.field public b:I

.field public c:Lmoo;

.field public d:Z

.field private f:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lmys;

    .line 2
    .line 3
    invoke-direct {v0}, Lmys;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmys;->a:Lmys;

    .line 7
    .line 8
    const-class v1, Lmys;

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
    iput-byte v0, p0, Lmys;->f:B

    .line 6
    .line 7
    invoke-static {}, Lmys;->emptyProtobufList()Lmoo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lmys;->c:Lmoo;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lmys;->d:Z

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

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
    sget-object p0, Lmys;->e:Lmpr;

    .line 11
    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    const-class p1, Lmys;

    .line 15
    .line 16
    monitor-enter p1

    .line 17
    :try_start_0
    sget-object p0, Lmys;->e:Lmpr;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lmnt;

    .line 22
    .line 23
    sget-object p2, Lmys;->a:Lmys;

    .line 24
    .line 25
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 26
    .line 27
    .line 28
    sput-object p0, Lmys;->e:Lmpr;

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
    sget-object p0, Lmys;->a:Lmys;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_2
    new-instance p0, Lmnu;

    .line 40
    .line 41
    sget-object p1, Lmys;->a:Lmys;

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lmnu;-><init>(Lmnv;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_3
    new-instance p0, Lmys;

    .line 48
    .line 49
    invoke-direct {p0}, Lmys;-><init>()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_4
    const-string p0, "b"

    .line 54
    .line 55
    const-string p1, "\u0001\u0002\u0000\u0001\u0002\t\u0002\u0000\u0001\u0000\u0002\u001b\t\u1007\u000c"

    .line 56
    .line 57
    const-string p2, "c"

    .line 58
    .line 59
    const-class p3, Lmyr;

    .line 60
    .line 61
    const-string v0, "d"

    .line 62
    .line 63
    filled-new-array {p0, p2, p3, v0}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    sget-object p2, Lmys;->a:Lmys;

    .line 68
    .line 69
    invoke-static {p2, p1, p0}, Lmys;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_5
    if-nez p2, :cond_2

    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const/4 p1, 0x1

    .line 79
    :goto_1
    iput-byte p1, p0, Lmys;->f:B

    .line 80
    .line 81
    return-object p3

    .line 82
    :pswitch_6
    iget-byte p0, p0, Lmys;->f:B

    .line 83
    .line 84
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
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
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method
