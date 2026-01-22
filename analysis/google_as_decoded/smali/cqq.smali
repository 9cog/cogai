.class public final Lcqq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lcqm;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lcrk;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcqq;->a:Llph;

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

.method public constructor <init>(Lcrk;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcqq;->b:Lcrk;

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
.method public final declared-synchronized a()Lcqn;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcqq;->a:Llph;

    .line 3
    .line 4
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Llpe;

    .line 9
    .line 10
    const-string v1, "TextPunctuationRunnerImpl.java"

    .line 11
    .line 12
    const-string v2, "com/google/android/apps/miphone/aiai/captions/punctuation/impl/TextPunctuationRunnerImpl"

    .line 13
    .line 14
    const-string v3, "startSession"

    .line 15
    .line 16
    const/16 v4, 0x17

    .line 17
    .line 18
    invoke-interface {v0, v2, v3, v4, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Llpe;

    .line 23
    .line 24
    const-string v1, "startSession(): initializing"

    .line 25
    .line 26
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcqw;

    .line 30
    .line 31
    sget-object v1, Ldwy;->a:Llph;

    .line 32
    .line 33
    sget-object v1, Ldwh;->a:Lmar;

    .line 34
    .line 35
    new-instance v2, Lcqp;

    .line 36
    .line 37
    invoke-direct {v2}, Lcqp;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lcqq;->b:Lcrk;

    .line 41
    .line 42
    invoke-direct {v0, v3, v1, v2}, Lcqw;-><init>(Lcrk;Lmar;Lcqp;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-object v0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw v0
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
