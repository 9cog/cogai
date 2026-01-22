.class public final Lbnj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbmg;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lhdy;

.field private final c:Lbmc;

.field private final d:Ljava/util/concurrent/atomic/AtomicReference;

.field private final e:Lbmd;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflo;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lbnj;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Lhdy;Lbmd;Lbmc;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    sget v1, Llgq;->d:I

    .line 7
    .line 8
    sget-object v1, Llmc;->a:Llgq;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lbnj;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    iput-object p1, p0, Lbnj;->b:Lhdy;

    .line 16
    .line 17
    invoke-static {p1}, Lbnj;->b(Lhdy;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lbnj;->e:Lbmd;

    .line 21
    .line 22
    iput-object p3, p0, Lbnj;->c:Lbmc;

    .line 23
    .line 24
    new-instance p2, Lbnh;

    .line 25
    .line 26
    invoke-direct {p2, p0}, Lbnh;-><init>(Lbnj;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, p2}, Lhdy;->g(Lhel;)V

    .line 30
    .line 31
    .line 32
    return-void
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

.method public static b(Lhdy;)V
    .locals 1

    .line 1
    new-instance v0, Lbni;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lbni;-><init>(Lhdy;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lhgz;->W(Llab;)Llab;

    .line 7
    .line 8
    .line 9
    return-void
    .line 10
    .line 11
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

.method private final declared-synchronized c()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lbnj;->c:Lbmc;

    .line 3
    .line 4
    invoke-interface {v0}, Lbmc;->a()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lbnj;->d:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw v0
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
    .locals 1

    .line 1
    iget-object v0, p0, Lbnj;->e:Lbmd;

    .line 2
    .line 3
    invoke-interface {v0}, Lbmd;->a()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lbnj;->c()V

    .line 7
    .line 8
    .line 9
    return-void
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
