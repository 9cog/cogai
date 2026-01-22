.class public Ln8/d0;
.super Li8/a;
.source "SourceFile"

# interfaces
.implements Lkotlin/coroutines/jvm/internal/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li8/a<",
        "TT;>;",
        "Lkotlin/coroutines/jvm/internal/e;"
    }
.end annotation


# instance fields
.field public final h:Lq7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq7/d<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq7/g;Lq7/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g;",
            "Lq7/d<",
            "-TT;>;)V"
        }
    .end annotation

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0, v0}, Li8/a;-><init>(Lq7/g;ZZ)V

    iput-object p2, p0, Ln8/d0;->h:Lq7/d;

    return-void
.end method


# virtual methods
.method protected F0(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Ln8/d0;->h:Lq7/d;

    invoke-static {p1, v0}, Li8/d0;->a(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method protected final f0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getCallerFrame()Lkotlin/coroutines/jvm/internal/e;
    .locals 2

    iget-object v0, p0, Ln8/d0;->h:Lq7/d;

    instance-of v1, v0, Lkotlin/coroutines/jvm/internal/e;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlin/coroutines/jvm/internal/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method protected s(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Ln8/d0;->h:Lq7/d;

    invoke-static {v0}, Lr7/b;->b(Lq7/d;)Lq7/d;

    move-result-object v0

    iget-object v1, p0, Ln8/d0;->h:Lq7/d;

    invoke-static {p1, v1}, Li8/d0;->a(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, p1, v1, v2, v1}, Ln8/k;->c(Lq7/d;Ljava/lang/Object;Ly7/l;ILjava/lang/Object;)V

    return-void
.end method
