.class public final Legw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Legv;


# static fields
.field private static final a:Llph;

.field private static final b:Ldph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldph;

    .line 2
    .line 3
    invoke-direct {v0}, Ldph;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Legw;->b:Ldph;

    .line 7
    .line 8
    sget-object v0, Lfle;->a:Llph;

    .line 9
    .line 10
    sput-object v0, Legw;->a:Llph;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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

.method public final bridge synthetic b(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget-object p0, Legw;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    sget-object v2, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llpe;

    .line 17
    .line 18
    const/16 v1, 0xf

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/common/logging/NoOpCounters"

    .line 21
    .line 22
    const-string v3, "getCounter"

    .line 23
    .line 24
    const-string v4, "NoOpCounters.java"

    .line 25
    .line 26
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v1, "Trying to use Clearcut counters (disabled via policy)."

    .line 33
    .line 34
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/16 v0, 0x11

    .line 42
    .line 43
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string v0, "Accessing no-op counter [%s]"

    .line 50
    .line 51
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void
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
.end method

.method public final c()Ldph;
    .locals 5

    .line 1
    sget-object p0, Legw;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    sget-object v2, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    invoke-interface {v0, v1, v2}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Llpe;

    .line 17
    .line 18
    const/16 v1, 0x17

    .line 19
    .line 20
    const-string v2, "com/google/android/apps/miphone/aiai/common/logging/NoOpCounters"

    .line 21
    .line 22
    const-string v3, "getIntHistogram"

    .line 23
    .line 24
    const-string v4, "NoOpCounters.java"

    .line 25
    .line 26
    invoke-interface {v0, v2, v3, v1, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Llpe;

    .line 31
    .line 32
    const-string v1, "Trying to use Clearcut counters (disabled via policy)."

    .line 33
    .line 34
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/16 v0, 0x19

    .line 42
    .line 43
    invoke-interface {p0, v2, v3, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Llpe;

    .line 48
    .line 49
    const-string v0, "Accessing no-op counter [%s]"

    .line 50
    .line 51
    const-string v1, "AiaiTextClassifier.SelectionEventByEventType"

    .line 52
    .line 53
    invoke-interface {p0, v0, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Legw;->b:Ldph;

    .line 57
    .line 58
    return-object p0
    .line 59
.end method
