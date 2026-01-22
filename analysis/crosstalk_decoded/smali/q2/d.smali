.class public final Lq2/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lq2/c;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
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
            "Lr2/x;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Ls2/d;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ln7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln7/a<",
            "Lt2/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Ll2/e;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq2/d;->a:Ln7/a;

    iput-object p2, p0, Lq2/d;->b:Ln7/a;

    iput-object p3, p0, Lq2/d;->c:Ln7/a;

    iput-object p4, p0, Lq2/d;->d:Ln7/a;

    iput-object p5, p0, Lq2/d;->e:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Lq2/d;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Ll2/e;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;)",
            "Lq2/d;"
        }
    .end annotation

    new-instance v6, Lq2/d;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lq2/d;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v6
.end method

.method public static c(Ljava/util/concurrent/Executor;Ll2/e;Lr2/x;Ls2/d;Lt2/b;)Lq2/c;
    .locals 7

    new-instance v6, Lq2/c;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lq2/c;-><init>(Ljava/util/concurrent/Executor;Ll2/e;Lr2/x;Ls2/d;Lt2/b;)V

    return-object v6
.end method


# virtual methods
.method public b()Lq2/c;
    .locals 5

    iget-object v0, p0, Lq2/d;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lq2/d;->b:Ln7/a;

    invoke-interface {v1}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll2/e;

    iget-object v2, p0, Lq2/d;->c:Ln7/a;

    invoke-interface {v2}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr2/x;

    iget-object v3, p0, Lq2/d;->d:Ln7/a;

    invoke-interface {v3}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls2/d;

    iget-object v4, p0, Lq2/d;->e:Ln7/a;

    invoke-interface {v4}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lt2/b;

    invoke-static {v0, v1, v2, v3, v4}, Lq2/d;->c(Ljava/util/concurrent/Executor;Ll2/e;Lr2/x;Ls2/d;Lt2/b;)Lq2/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lq2/d;->b()Lq2/c;

    move-result-object v0

    return-object v0
.end method
