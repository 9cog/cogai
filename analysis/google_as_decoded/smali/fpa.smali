.class public final Lfpa;
.super Lmnz;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lfpa;

.field private static volatile f:Lmpr;


# instance fields
.field public b:I

.field public c:Lmoo;

.field public d:Ljava/lang/String;

.field public e:Lmof;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfpa;

    .line 2
    .line 3
    invoke-direct {v0}, Lfpa;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfpa;->a:Lfpa;

    .line 7
    .line 8
    const-class v1, Lfpa;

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
    invoke-direct {p0}, Lmnz;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lfpa;->emptyProtobufList()Lmoo;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lfpa;->c:Lmoo;

    .line 9
    .line 10
    const-string v0, ""

    .line 11
    .line 12
    iput-object v0, p0, Lfpa;->d:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {}, Lfpa;->emptyIntList()Lmof;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lfpa;->e:Lmof;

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


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lfpa;->e:Lmof;

    .line 2
    .line 3
    invoke-interface {v0}, Lmof;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lfpa;->e:Lmof;

    .line 14
    .line 15
    :cond_0
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lfpa;->c:Lmoo;

    .line 2
    .line 3
    invoke-interface {v0}, Lmoo;->c()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lfpa;->c:Lmoo;

    .line 14
    .line 15
    :cond_0
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method protected final dynamicMethod(Lmny;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    sget-object p0, Lfpa;->f:Lmpr;

    .line 23
    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    const-class p1, Lfpa;

    .line 27
    .line 28
    monitor-enter p1

    .line 29
    :try_start_0
    sget-object p0, Lfpa;->f:Lmpr;

    .line 30
    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    new-instance p0, Lmnt;

    .line 34
    .line 35
    sget-object p2, Lfpa;->a:Lfpa;

    .line 36
    .line 37
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 38
    .line 39
    .line 40
    sput-object p0, Lfpa;->f:Lmpr;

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
    sget-object p0, Lfpa;->a:Lfpa;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    new-instance p0, Lmns;

    .line 54
    .line 55
    sget-object p1, Lfpa;->a:Lfpa;

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lmns;-><init>(Lmnz;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_5
    new-instance p0, Lfpa;

    .line 62
    .line 63
    invoke-direct {p0}, Lfpa;-><init>()V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_6
    const-string p0, "b"

    .line 68
    .line 69
    const-string p1, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u1008\u0000\u0003\u0016"

    .line 70
    .line 71
    const-string p2, "c"

    .line 72
    .line 73
    const-class p3, Lfow;

    .line 74
    .line 75
    const-string v0, "d"

    .line 76
    .line 77
    const-string v1, "e"

    .line 78
    .line 79
    filled-new-array {p0, p2, p3, v0, v1}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    sget-object p2, Lfpa;->a:Lfpa;

    .line 84
    .line 85
    invoke-static {p2, p1, p0}, Lfpa;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_7
    const/4 p0, 0x1

    .line 91
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0
    .line 96
    .line 97
.end method
