.class public final Lhvq;
.super Lmnz;
.source "PG"

# interfaces
.implements Lmpl;


# static fields
.field public static final a:Lhvq;

.field private static volatile e:Lmpr;


# instance fields
.field public b:Lmpf;

.field public c:Lmpf;

.field public d:Lmoo;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lhvq;

    .line 2
    .line 3
    invoke-direct {v0}, Lhvq;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhvq;->a:Lhvq;

    .line 7
    .line 8
    const-class v1, Lhvq;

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
    sget-object v0, Lmpf;->a:Lmpf;

    .line 5
    .line 6
    iput-object v0, p0, Lhvq;->b:Lmpf;

    .line 7
    .line 8
    sget-object v0, Lmpf;->a:Lmpf;

    .line 9
    .line 10
    iput-object v0, p0, Lhvq;->c:Lmpf;

    .line 11
    .line 12
    invoke-static {}, Lhvq;->emptyProtobufList()Lmoo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lhvq;->d:Lmoo;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lmpf;
    .locals 2

    .line 1
    iget-object v0, p0, Lhvq;->b:Lmpf;

    .line 2
    .line 3
    iget-boolean v1, v0, Lmpf;->b:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lmpf;->a()Lmpf;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lhvq;->b:Lmpf;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lhvq;->b:Lmpf;

    .line 14
    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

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
    sget-object p0, Lhvq;->e:Lmpr;

    .line 23
    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    const-class p1, Lhvq;

    .line 27
    .line 28
    monitor-enter p1

    .line 29
    :try_start_0
    sget-object p0, Lhvq;->e:Lmpr;

    .line 30
    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    new-instance p0, Lmnt;

    .line 34
    .line 35
    sget-object p2, Lhvq;->a:Lhvq;

    .line 36
    .line 37
    invoke-direct {p0, p2}, Lmnt;-><init>(Lmnz;)V

    .line 38
    .line 39
    .line 40
    sput-object p0, Lhvq;->e:Lmpr;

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
    sget-object p0, Lhvq;->a:Lhvq;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_4
    new-instance p0, Lmns;

    .line 54
    .line 55
    sget-object p1, Lhvq;->a:Lhvq;

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lmns;-><init>(Lmnz;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_5
    new-instance p0, Lhvq;

    .line 62
    .line 63
    invoke-direct {p0}, Lhvq;-><init>()V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_6
    const-string v0, "b"

    .line 68
    .line 69
    const-string p0, "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0002\u0001\u0000\u00012\u00022\u0003\u001b"

    .line 70
    .line 71
    sget-object v1, Lhvo;->a:Lnzl;

    .line 72
    .line 73
    const-string v2, "c"

    .line 74
    .line 75
    sget-object v3, Lhvp;->a:Lnzl;

    .line 76
    .line 77
    const-string v4, "d"

    .line 78
    .line 79
    const-class v5, Lhvj;

    .line 80
    .line 81
    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    sget-object p2, Lhvq;->a:Lhvq;

    .line 86
    .line 87
    invoke-static {p2, p0, p1}, Lhvq;->newMessageInfo(Lmpk;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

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
