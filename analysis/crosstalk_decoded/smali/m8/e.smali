.class public final Lm8/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/g;


# instance fields
.field public final e:Ljava/lang/Throwable;

.field private final synthetic f:Lq7/g;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Lq7/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm8/e;->e:Ljava/lang/Throwable;

    iput-object p2, p0, Lm8/e;->f:Lq7/g;

    return-void
.end method


# virtual methods
.method public b(Lq7/g$c;)Lq7/g$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lq7/g$b;",
            ">(",
            "Lq7/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    iget-object v0, p0, Lm8/e;->f:Lq7/g;

    invoke-interface {v0, p1}, Lq7/g;->b(Lq7/g$c;)Lq7/g$b;

    move-result-object p1

    return-object p1
.end method

.method public i(Lq7/g$c;)Lq7/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g$c<",
            "*>;)",
            "Lq7/g;"
        }
    .end annotation

    iget-object v0, p0, Lm8/e;->f:Lq7/g;

    invoke-interface {v0, p1}, Lq7/g;->i(Lq7/g$c;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public l(Lq7/g;)Lq7/g;
    .locals 1

    iget-object v0, p0, Lm8/e;->f:Lq7/g;

    invoke-interface {v0, p1}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Ly7/p<",
            "-TR;-",
            "Lq7/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    iget-object v0, p0, Lm8/e;->f:Lq7/g;

    invoke-interface {v0, p1, p2}, Lq7/g;->u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
