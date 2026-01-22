.class public final Lq8/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field private final b:Ljava/lang/Object;

.field public final c:Ly7/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/q<",
            "Lq8/b<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ly7/l<",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;>;"
        }
    .end annotation
.end field

.field public d:Ljava/lang/Object;

.field public e:I

.field final synthetic f:Lq8/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq8/a<",
            "TR;>;"
        }
    .end annotation
.end field


# virtual methods
.method public final a(Lq8/b;Ljava/lang/Object;)Ly7/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq8/b<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Ly7/l<",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lq8/a$a;->c:Ly7/q;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lq8/a$a;->b:Ljava/lang/Object;

    invoke-interface {v0, p1, v1, p2}, Ly7/q;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ly7/l;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, Lq8/a$a;->d:Ljava/lang/Object;

    iget-object v1, p0, Lq8/a$a;->f:Lq8/a;

    instance-of v2, v0, Ln8/e0;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v0, Ln8/e0;

    iget v2, p0, Lq8/a$a;->e:I

    invoke-virtual {v1}, Lq8/a;->getContext()Lq7/g;

    move-result-object v1

    invoke-virtual {v0, v2, v3, v1}, Ln8/e0;->o(ILjava/lang/Throwable;Lq7/g;)V

    goto :goto_0

    :cond_0
    instance-of v1, v0, Li8/x0;

    if-eqz v1, :cond_1

    move-object v3, v0

    check-cast v3, Li8/x0;

    :cond_1
    if-eqz v3, :cond_2

    invoke-interface {v3}, Li8/x0;->dispose()V

    :cond_2
    :goto_0
    return-void
.end method
