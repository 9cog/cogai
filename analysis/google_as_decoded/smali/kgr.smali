.class public final Lkgr;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lkgp;

.field public b:J

.field public final c:Lmnl;

.field public final d:Lbdy;

.field private e:J

.field private f:J

.field private g:J


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    sget-object v0, Lkgs;->a:Lkgs;

    .line 2
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    move-result-object v0

    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 3
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    move-result v1

    if-nez v1, :cond_0

    .line 4
    invoke-virtual {v0}, Lmns;->o()V

    :cond_0
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 5
    check-cast v1, Lkgs;

    iget v2, v1, Lkgs;->b:I

    or-int/lit8 v2, v2, 0x2

    iput v2, v1, Lkgs;->b:I

    const/4 v2, 0x1

    iput-boolean v2, v1, Lkgs;->f:Z

    .line 6
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    move-result-object v0

    check-cast v0, Lkgs;

    new-instance v1, Lkgn;

    .line 7
    const-string v2, "demopipeline"

    invoke-direct {v1, v0, v2}, Lkgn;-><init>(Lkgs;Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, v1}, Lkgr;-><init>(Lkgn;)V

    return-void
.end method

.method public constructor <init>(Lkgn;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 9
    iget-object v2, v1, Lkgn;->a:Lkgs;

    iget-object v1, v1, Lkgn;->b:Ljava/lang/String;

    invoke-static {}, Lmnl;->a()Lmnl;

    move-result-object v3

    if-nez v3, :cond_0

    .line 10
    sget-object v3, Lmpt;->a:Lmpt;

    sget-object v3, Lmnl;->a:Lmnl;

    :cond_0
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iget v4, v2, Lkgs;->c:I

    const/4 v5, 0x5

    if-ne v4, v5, :cond_1

    iget-object v4, v2, Lkgs;->d:Ljava/lang/Object;

    .line 11
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_1

    new-instance v1, Lkgq;

    invoke-direct {v1}, Lkgq;-><init>()V

    iput-object v1, v0, Lkgr;->a:Lkgp;

    goto :goto_0

    .line 12
    :cond_1
    iget v4, v2, Lkgs;->c:I

    const/4 v5, 0x6

    if-ne v4, v5, :cond_2

    iget-object v4, v2, Lkgs;->d:Ljava/lang/Object;

    .line 13
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_2

    new-instance v1, Lcom/google/android/libraries/vision/visionkit/pipeline/NativePipelineImpl;

    invoke-direct {v1, v0, v0, v3}, Lcom/google/android/libraries/vision/visionkit/pipeline/NativePipelineImpl;-><init>(Lkgr;Lkgr;Lmnl;)V

    iput-object v1, v0, Lkgr;->a:Lkgp;

    goto :goto_0

    :cond_2
    new-instance v4, Lcom/google/android/libraries/vision/visionkit/pipeline/NativePipelineImpl;

    .line 14
    invoke-direct {v4, v1, v0, v0, v3}, Lcom/google/android/libraries/vision/visionkit/pipeline/NativePipelineImpl;-><init>(Ljava/lang/String;Lkgr;Lkgr;Lmnl;)V

    iput-object v4, v0, Lkgr;->a:Lkgp;

    .line 15
    :goto_0
    iget v1, v2, Lkgs;->b:I

    and-int/lit8 v1, v1, 0x20

    const/4 v4, 0x0

    if-eqz v1, :cond_3

    new-instance v1, Lbdy;

    .line 16
    invoke-direct {v1, v4, v4, v4}, Lbdy;-><init>([B[B[B)V

    iput-object v1, v0, Lkgr;->d:Lbdy;

    goto :goto_1

    .line 17
    :cond_3
    new-instance v1, Lbdy;

    .line 18
    invoke-direct {v1, v4, v4, v4}, Lbdy;-><init>([B[B[B)V

    iput-object v1, v0, Lkgr;->d:Lbdy;

    .line 19
    :goto_1
    iput-object v3, v0, Lkgr;->c:Lmnl;

    iget-object v1, v0, Lkgr;->a:Lkgp;

    .line 20
    invoke-interface {v1}, Lkgp;->initializeFrameManager()J

    move-result-wide v3

    iget-object v1, v0, Lkgr;->a:Lkgp;

    .line 21
    invoke-interface {v1, v3, v4}, Lkgp;->initializeFrameBufferReleaseCallback(J)J

    move-result-wide v3

    iput-wide v3, v0, Lkgr;->e:J

    iget-object v1, v0, Lkgr;->a:Lkgp;

    .line 22
    invoke-interface {v1}, Lkgp;->initializeResultsCallback()J

    move-result-wide v3

    iput-wide v3, v0, Lkgr;->f:J

    iget-object v1, v0, Lkgr;->a:Lkgp;

    .line 23
    invoke-interface {v1}, Lkgp;->initializeIsolationCallback()J

    move-result-wide v3

    iput-wide v3, v0, Lkgr;->g:J

    iget-object v5, v0, Lkgr;->a:Lkgp;

    .line 24
    invoke-virtual {v2}, Lmmh;->toByteArray()[B

    move-result-object v6

    iget-wide v7, v0, Lkgr;->e:J

    iget-wide v9, v0, Lkgr;->f:J

    iget-wide v11, v0, Lkgr;->g:J

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    .line 25
    invoke-interface/range {v5 .. v16}, Lkgp;->initialize([BJJJJJ)J

    move-result-wide v1

    iput-wide v1, v0, Lkgr;->b:J

    return-void
.end method
