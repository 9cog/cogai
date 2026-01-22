.class public abstract Lbts;
.super Landroid/service/attention/AttentionService;
.source "PG"

# interfaces
.implements Lndy;


# instance fields
.field private volatile a:Lndr;

.field private final b:Ljava/lang/Object;

.field private c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/service/attention/AttentionService;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lbts;->b:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lbts;->c:Z

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()Lndr;
    .locals 2

    .line 1
    iget-object v0, p0, Lbts;->a:Lndr;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lbts;->b:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lbts;->a:Lndr;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lndr;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lndr;-><init>(Landroid/app/Service;)V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lbts;->a:Lndr;

    .line 18
    .line 19
    :cond_0
    monitor-exit v0

    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p0

    .line 24
    :cond_1
    :goto_0
    iget-object p0, p0, Lbts;->a:Lndr;

    .line 25
    .line 26
    return-object p0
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

.method public final bridge synthetic aV()Lndx;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbts;->a()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final bh()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lbts;->a()Lndr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lndr;->bh()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public onCreate()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lbts;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lbts;->c:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lbts;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 14
    .line 15
    check-cast v0, Lbkb;

    .line 16
    .line 17
    iget-object v0, v0, Lbkb;->e:Lbkc;

    .line 18
    .line 19
    iget-object v0, v0, Lbkc;->cA:Lneh;

    .line 20
    .line 21
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 26
    .line 27
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->b:Ljava/util/concurrent/Executor;

    .line 28
    .line 29
    invoke-static {}, Ldxc;->b()Lmar;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->c:Lmar;

    .line 34
    .line 35
    sget-object v0, Ldwy;->a:Llph;

    .line 36
    .line 37
    sget-object v0, Ldwp;->a:Lmar;

    .line 38
    .line 39
    invoke-static {v0}, Logl;->V(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, v1, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->e:Lmar;

    .line 43
    .line 44
    :cond_0
    invoke-super {p0}, Landroid/service/attention/AttentionService;->onCreate()V

    .line 45
    .line 46
    .line 47
    return-void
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
