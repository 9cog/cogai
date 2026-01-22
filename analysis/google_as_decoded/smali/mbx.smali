.class public final Lmbx;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field private static final e:Llob;


# instance fields
.field public final a:Labe;

.field public final b:Ljava/util/concurrent/ScheduledExecutorService;

.field public final c:Lnhf;

.field public final d:Lnkt;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/frameworks/client/data/android/server/Endpoint"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lmbx;->e:Llob;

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

.method public constructor <init>(Landroid/app/Service;Ljava/util/concurrent/ScheduledExecutorService;Lnhf;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Labe;

    .line 5
    .line 6
    const-string v1, "A service hosting an Endpoint must be a LifecycleService"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Labe;

    .line 13
    .line 14
    iput-object v0, p0, Lmbx;->a:Labe;

    .line 15
    .line 16
    iput-object p2, p0, Lmbx;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 17
    .line 18
    iput-object p3, p0, Lmbx;->c:Lnhf;

    .line 19
    .line 20
    new-instance p2, Lnkt;

    .line 21
    .line 22
    invoke-direct {p2}, Lnkt;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, Lmbx;->d:Lnkt;

    .line 26
    .line 27
    sget-object p0, Lmbx;->e:Llob;

    .line 28
    .line 29
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llnz;

    .line 34
    .line 35
    const-string p2, "<init>"

    .line 36
    .line 37
    const/16 p3, 0x3b

    .line 38
    .line 39
    const-string v0, "com/google/frameworks/client/data/android/server/Endpoint"

    .line 40
    .line 41
    const-string v1, "Endpoint.java"

    .line 42
    .line 43
    invoke-interface {p0, v0, p2, p3, v1}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llnz;

    .line 48
    .line 49
    const-string p2, "Created gRPC endpoint for service %s"

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p0, p2, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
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
