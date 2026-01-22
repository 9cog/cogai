.class public final Lr2/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lr2/r;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ll2/e;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/d;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lr2/x;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lt2/b;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lu2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lu2/a;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;",
            "Ln7/a<",
            "Ll2/e;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Ls2/c;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/s;->a:Ln7/a;

    iput-object p2, p0, Lr2/s;->b:Ln7/a;

    iput-object p3, p0, Lr2/s;->c:Ln7/a;

    iput-object p4, p0, Lr2/s;->d:Ln7/a;

    iput-object p5, p0, Lr2/s;->e:Ln7/a;

    iput-object p6, p0, Lr2/s;->f:Ln7/a;

    iput-object p7, p0, Lr2/s;->g:Ln7/a;

    iput-object p8, p0, Lr2/s;->h:Ln7/a;

    iput-object p9, p0, Lr2/s;->i:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Lr2/s;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Landroid/content/Context;",
            ">;",
            "Ln7/a<",
            "Ll2/e;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Lu2/a;",
            ">;",
            "Ln7/a<",
            "Ls2/c;",
            ">;)",
            "Lr2/s;"
        }
    .end annotation

    new-instance v10, Lr2/s;

    move-object v0, v10

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v9}, Lr2/s;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v10
.end method

.method public static c(Landroid/content/Context;Ll2/e;Ls2/d;Lr2/x;Ljava/util/concurrent/Executor;Lt2/b;Lu2/a;Lu2/a;Ls2/c;)Lr2/r;
    .locals 11

    new-instance v10, Lr2/r;

    move-object v0, v10

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v9}, Lr2/r;-><init>(Landroid/content/Context;Ll2/e;Ls2/d;Lr2/x;Ljava/util/concurrent/Executor;Lt2/b;Lu2/a;Lu2/a;Ls2/c;)V

    return-object v10
.end method


# virtual methods
.method public b()Lr2/r;
    .locals 10

    iget-object v0, p0, Lr2/s;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    iget-object v0, p0, Lr2/s;->b:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ll2/e;

    iget-object v0, p0, Lr2/s;->c:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ls2/d;

    iget-object v0, p0, Lr2/s;->d:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lr2/x;

    iget-object v0, p0, Lr2/s;->e:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/util/concurrent/Executor;

    iget-object v0, p0, Lr2/s;->f:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lt2/b;

    iget-object v0, p0, Lr2/s;->g:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lu2/a;

    iget-object v0, p0, Lr2/s;->h:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Lu2/a;

    iget-object v0, p0, Lr2/s;->i:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Ls2/c;

    invoke-static/range {v1 .. v9}, Lr2/s;->c(Landroid/content/Context;Ll2/e;Ls2/d;Lr2/x;Ljava/util/concurrent/Executor;Lt2/b;Lu2/a;Lu2/a;Ls2/c;)Lr2/r;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lr2/s;->b()Lr2/r;

    move-result-object v0

    return-object v0
.end method
