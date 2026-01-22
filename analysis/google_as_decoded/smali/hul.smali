.class public final Lhul;
.super Lmnv;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lhul;

.field private static volatile j:Lmpr;


# instance fields
.field public b:I

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Lncm;

.field public g:Ljava/lang/String;

.field public h:Lmmm;

.field private k:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lhul;

    .line 2
    .line 3
    invoke-direct {v0}, Lhul;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhul;->a:Lhul;

    .line 7
    .line 8
    const-class v1, Lhul;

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
    iput-byte v0, p0, Lhul;->k:B

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lhul;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lhul;->d:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lhul;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, Lhul;->emptyProtobufList()Lmoo;

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    sget-object p0, Lhul;->j:Lmpr;

    .line 11
    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    const-class p1, Lhul;

    .line 15
    .line 16
    monitor-enter p1

    .line 17
    :try_start_0
    sget-object p0, Lhul;->j:Lmpr;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    new-instance p0, Lmnt;

    .line 22
    .line 23
    sget-object p2, Lhul;->a:Lhul;

    .line 24
    .line 25
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 26
    .line 27
    .line 28
    sput-object p0, Lhul;->j:Lmpr;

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
    sget-object p0, Lhul;->a:Lhul;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_2
    new-instance p0, Lmnu;

    .line 40
    .line 41
    sget-object p1, Lhul;->a:Lhul;

    .line 42
    .line 43
    invoke-direct {p0, p1}, Lmnu;-><init>(Lmnv;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_3
    new-instance p0, Lhul;

    .line 48
    .line 49
    invoke-direct {p0}, Lhul;-><init>()V

    .line 50
    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_4
    const-string v0, "b"

    .line 54
    .line 55
    const-string p0, "\u0001\u0006\u0000\u0001\u0002\u0015\u0006\u0000\u0000\u0000\u0002\u1008\u0001\u0004\u1004\u0002\u0007\u1008\u0000\u000b\u1009\u0005\u000e\u1008\u0006\u0015\u1009\r"

    .line 56
    .line 57
    const-string v1, "d"

    .line 58
    .line 59
    const-string v2, "e"

    .line 60
    .line 61
    const-string v3, "c"

    .line 62
    .line 63
    const-string v4, "f"

    .line 64
    .line 65
    const-string v5, "g"

    .line 66
    .line 67
    const-string v6, "h"

    .line 68
    .line 69
    filled-new-array/range {v0 .. v6}, [Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object p2, Lhul;->a:Lhul;

    .line 74
    .line 75
    invoke-static {p2, p0, p1}, Lhul;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :pswitch_5
    if-nez p2, :cond_2

    .line 81
    .line 82
    const/4 p1, 0x0

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    const/4 p1, 0x1

    .line 85
    :goto_1
    iput-byte p1, p0, Lhul;->k:B

    .line 86
    .line 87
    return-object p3

    .line 88
    :pswitch_6
    iget-byte p0, p0, Lhul;->k:B

    .line 89
    .line 90
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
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
    .line 96
    .line 97
.end method
