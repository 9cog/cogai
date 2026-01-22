.class final Lnom;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnwa;


# static fields
.field private static final c:Ljava/util/logging/Logger;


# instance fields
.field public a:Lnqr;

.field public b:Lpar;

.field private final d:Ljava/util/concurrent/ScheduledExecutorService;

.field private final e:Lnkl;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lnom;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lnom;->c:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Ljava/util/concurrent/ScheduledExecutorService;Lnkl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lnom;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 5
    .line 6
    iput-object p2, p0, Lnom;->e:Lnkl;

    .line 7
    .line 8
    return-void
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
    .line 19
    .line 20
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
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lnom;->e:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lnol;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lnol;-><init>(Lnom;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lnom;->e:Lnkl;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lnkl;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method public final b(Ljava/lang/Runnable;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lnom;->e:Lnkl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnkl;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lnom;->a:Lnqr;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lnqr;

    .line 11
    .line 12
    invoke-direct {v0}, Lnqr;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lnom;->a:Lnqr;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lnom;->b:Lpar;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lpar;->i()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object v0, p0, Lnom;->a:Lnqr;

    .line 29
    .line 30
    invoke-virtual {v0}, Lnqr;->a()J

    .line 31
    .line 32
    .line 33
    move-result-wide v7

    .line 34
    iget-object v1, p0, Lnom;->e:Lnkl;

    .line 35
    .line 36
    iget-object v6, p0, Lnom;->d:Ljava/util/concurrent/ScheduledExecutorService;

    .line 37
    .line 38
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 39
    .line 40
    move-object v2, p1

    .line 41
    move-wide v3, v7

    .line 42
    invoke-virtual/range {v1 .. v6}, Lnkl;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lpar;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lnom;->b:Lpar;

    .line 47
    .line 48
    sget-object v0, Lnom;->c:Ljava/util/logging/Logger;

    .line 49
    .line 50
    sget-object v1, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 51
    .line 52
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    const-string v3, "schedule"

    .line 57
    .line 58
    const-string v4, "Scheduling DNS resolution backoff for {0}ns"

    .line 59
    .line 60
    const-string v2, "io.grpc.internal.BackoffPolicyRetryScheduler"

    .line 61
    .line 62
    invoke-virtual/range {v0 .. v5}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
.end method
