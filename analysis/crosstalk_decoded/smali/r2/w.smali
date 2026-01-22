.class public final Lr2/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm2/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lm2/b<",
        "Lr2/v;",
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
            "Ls2/d;",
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
            "Lt2/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/w;->a:Ln7/a;

    iput-object p2, p0, Lr2/w;->b:Ln7/a;

    iput-object p3, p0, Lr2/w;->c:Ln7/a;

    iput-object p4, p0, Lr2/w;->d:Ln7/a;

    return-void
.end method

.method public static a(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)Lr2/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ln7/a<",
            "Ls2/d;",
            ">;",
            "Ln7/a<",
            "Lr2/x;",
            ">;",
            "Ln7/a<",
            "Lt2/b;",
            ">;)",
            "Lr2/w;"
        }
    .end annotation

    new-instance v0, Lr2/w;

    invoke-direct {v0, p0, p1, p2, p3}, Lr2/w;-><init>(Ln7/a;Ln7/a;Ln7/a;Ln7/a;)V

    return-object v0
.end method

.method public static c(Ljava/util/concurrent/Executor;Ls2/d;Lr2/x;Lt2/b;)Lr2/v;
    .locals 1

    new-instance v0, Lr2/v;

    invoke-direct {v0, p0, p1, p2, p3}, Lr2/v;-><init>(Ljava/util/concurrent/Executor;Ls2/d;Lr2/x;Lt2/b;)V

    return-object v0
.end method


# virtual methods
.method public b()Lr2/v;
    .locals 4

    iget-object v0, p0, Lr2/w;->a:Ln7/a;

    invoke-interface {v0}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lr2/w;->b:Ln7/a;

    invoke-interface {v1}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls2/d;

    iget-object v2, p0, Lr2/w;->c:Ln7/a;

    invoke-interface {v2}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr2/x;

    iget-object v3, p0, Lr2/w;->d:Ln7/a;

    invoke-interface {v3}, Ln7/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lt2/b;

    invoke-static {v0, v1, v2, v3}, Lr2/w;->c(Ljava/util/concurrent/Executor;Ls2/d;Lr2/x;Lt2/b;)Lr2/v;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lr2/w;->b()Lr2/v;

    move-result-object v0

    return-object v0
.end method
