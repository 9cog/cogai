.class public Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;
.super Lbts;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Ljava/util/concurrent/Executor;

.field public c:Lmar;

.field public d:Lbtr;

.field public e:Lmar;

.field public f:Lbtr;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkz;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lbts;-><init>()V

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
.method public final onCancelAttentionCheck(Landroid/service/attention/AttentionService$AttentionCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 2
    .line 3
    new-instance v1, Lbtf;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lbtf;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lbtr;->g(Lbtp;)V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final onCheckAttention(Landroid/service/attention/AttentionService$AttentionCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 2
    .line 3
    new-instance v1, Lbtf;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lbtf;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lbtr;->b(Lbtp;)V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final onCreate()V
    .locals 13

    .line 1
    invoke-super {p0}, Lbts;->onCreate()V

    .line 2
    .line 3
    .line 4
    new-instance v6, Lbtr;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->c:Lmar;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->b:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    new-instance v5, Lbte;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-direct {v5, v0}, Lbte;-><init>(I)V

    .line 14
    .line 15
    .line 16
    const-string v2, "com.google.android.apps.miphone.aiai.attention.service.AttentionCheckService"

    .line 17
    .line 18
    move-object v0, v6

    .line 19
    move-object v1, p0

    .line 20
    invoke-direct/range {v0 .. v5}, Lbtr;-><init>(Landroid/content/Context;Ljava/lang/String;Lmar;Ljava/util/concurrent/Executor;Lbtq;)V

    .line 21
    .line 22
    .line 23
    iput-object v6, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 24
    .line 25
    new-instance v0, Lbtr;

    .line 26
    .line 27
    iget-object v10, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->e:Lmar;

    .line 28
    .line 29
    iget-object v11, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->b:Ljava/util/concurrent/Executor;

    .line 30
    .line 31
    new-instance v12, Lbte;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-direct {v12, v1}, Lbte;-><init>(I)V

    .line 35
    .line 36
    .line 37
    const-string v9, "com.google.android.apps.miphone.aiai.stellar.service.AmbientDetectionService"

    .line 38
    .line 39
    move-object v7, v0

    .line 40
    move-object v8, p0

    .line 41
    invoke-direct/range {v7 .. v12}, Lbtr;-><init>(Landroid/content/Context;Ljava/lang/String;Lmar;Ljava/util/concurrent/Executor;Lbtq;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->f:Lbtr;

    .line 45
    .line 46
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

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbtr;->h()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->f:Lbtr;

    .line 7
    .line 8
    invoke-virtual {v0}, Lbtr;->h()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lbts;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final onStartProximityUpdates(Landroid/service/attention/AttentionService$ProximityUpdateCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->f:Lbtr;

    .line 2
    .line 3
    new-instance v1, Lbtf;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lbtf;-><init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lbtr;->b(Lbtp;)V

    .line 10
    .line 11
    .line 12
    return-void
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

.method public final onStopProximityUpdates()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->f:Lbtr;

    .line 2
    .line 3
    new-instance v0, Lbtg;

    .line 4
    .line 5
    invoke-direct {v0}, Lbtg;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lbtr;->g(Lbtp;)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
