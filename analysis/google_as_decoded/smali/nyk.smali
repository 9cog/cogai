.class final Lnyk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lnod;


# direct methods
.method public constructor <init>(Lnod;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnyk;->a:Lnod;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget-object p0, p0, Lnyk;->a:Lnod;

    .line 2
    .line 3
    iget-object v0, p0, Lnod;->b:Lnoe;

    .line 4
    .line 5
    iget-object v0, v0, Lnoe;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 6
    .line 7
    iget-wide v1, p0, Lnod;->a:J

    .line 8
    .line 9
    add-long v3, v1, v1

    .line 10
    .line 11
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    invoke-virtual {v0, v1, v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->compareAndSet(JJ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lnod;->b:Lnoe;

    .line 22
    .line 23
    iget-object p0, p0, Lnoe;->b:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v5, Lnoe;->a:Ljava/util/logging/Logger;

    .line 26
    .line 27
    sget-object v6, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 28
    .line 29
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v10

    .line 37
    const-string v8, "backoff"

    .line 38
    .line 39
    const-string v9, "Increased {0} to {1}"

    .line 40
    .line 41
    const-string v7, "io.grpc.internal.AtomicBackoff$State"

    .line 42
    .line 43
    invoke-virtual/range {v5 .. v10}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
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
