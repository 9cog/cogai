.class public final Lmve;
.super Lmnz;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lmog;

.field public static final b:Lmve;

.field private static volatile g:Lmpr;


# instance fields
.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Lmof;

.field public f:Ljava/lang/String;

.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lmvd;

    .line 2
    .line 3
    invoke-direct {v0}, Lmvd;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lmve;->a:Lmog;

    .line 7
    .line 8
    new-instance v0, Lmve;

    .line 9
    .line 10
    invoke-direct {v0}, Lmve;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lmve;->b:Lmve;

    .line 14
    .line 15
    const-class v1, Lmve;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lmnz;->registerDefaultInstance(Ljava/lang/Class;Lmnz;)V

    .line 18
    .line 19
    .line 20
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

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lmnz;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lmve;->c:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lmve;->d:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {}, Lmve;->emptyIntList()Lmof;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, Lmve;->e:Lmof;

    .line 15
    .line 16
    iput-object v0, p0, Lmve;->f:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    if-eq p0, p1, :cond_6

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    if-eq p0, p1, :cond_5

    .line 12
    .line 13
    const/4 p1, 0x4

    .line 14
    if-eq p0, p1, :cond_4

    .line 15
    .line 16
    const/4 p1, 0x5

    .line 17
    if-eq p0, p1, :cond_3

    .line 18
    .line 19
    const/4 p1, 0x6

    .line 20
    if-ne p0, p1, :cond_2

    .line 21
    .line 22
    sget-object p0, Lmve;->g:Lmpr;

    .line 23
    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    const-class p1, Lmve;

    .line 27
    .line 28
    monitor-enter p1

    .line 29
    :try_start_0
    sget-object p0, Lmve;->g:Lmpr;

    .line 30
    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    new-instance p0, Lmnt;

    .line 34
    .line 35
    sget-object p2, Lmve;->b:Lmve;

    .line 36
    .line 37
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 38
    .line 39
    .line 40
    sput-object p0, Lmve;->g:Lmpr;

    .line 41
    .line 42
    :cond_0
    monitor-exit p1

    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p0

    .line 47
    :cond_1
    :goto_0
    return-object p0

    .line 48
    :cond_2
    const/4 p0, 0x0

    .line 49
    throw p0

    .line 50
    :cond_3
    sget-object p0, Lmve;->b:Lmve;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    new-instance p0, Lmns;

    .line 54
    .line 55
    sget-object p1, Lmve;->b:Lmve;

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lmns;-><init>(Lmnz;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_5
    new-instance p0, Lmve;

    .line 62
    .line 63
    invoke-direct {p0}, Lmve;-><init>()V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_6
    const-string v0, "h"

    .line 68
    .line 69
    const-string p0, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u1008\u0000\u0002\u1008\u0002\u0003\u081e\u0004\u1008\u0003"

    .line 70
    .line 71
    const-string v1, "c"

    .line 72
    .line 73
    const-string v2, "d"

    .line 74
    .line 75
    const-string v3, "e"

    .line 76
    .line 77
    sget-object v4, Lmvb;->a:Lmod;

    .line 78
    .line 79
    const-string v5, "f"

    .line 80
    .line 81
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object p2, Lmve;->b:Lmve;

    .line 86
    .line 87
    invoke-static {p2, p0, p1}, Lmve;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_7
    const/4 p0, 0x1

    .line 93
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method
