.class public final Lm8/i;
.super Lkotlin/coroutines/jvm/internal/d;
.source "SourceFile"

# interfaces
.implements Ll8/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlin/coroutines/jvm/internal/d;",
        "Ll8/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final e:Ll8/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll8/c<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final f:Lq7/g;

.field public final g:I

.field private h:Lq7/g;

.field private i:Lq7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll8/c;Lq7/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll8/c<",
            "-TT;>;",
            "Lq7/g;",
            ")V"
        }
    .end annotation

    sget-object v0, Lm8/g;->e:Lm8/g;

    sget-object v1, Lq7/h;->e:Lq7/h;

    invoke-direct {p0, v0, v1}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lq7/d;Lq7/g;)V

    iput-object p1, p0, Lm8/i;->e:Ll8/c;

    iput-object p2, p0, Lm8/i;->f:Lq7/g;

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget-object v0, Lm8/i$a;->e:Lm8/i$a;

    invoke-interface {p2, p1, v0}, Lq7/g;->u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, p0, Lm8/i;->g:I

    return-void
.end method

.method private final a(Lq7/g;Lq7/g;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g;",
            "Lq7/g;",
            "TT;)V"
        }
    .end annotation

    instance-of v0, p2, Lm8/e;

    if-eqz v0, :cond_0

    check-cast p2, Lm8/e;

    invoke-direct {p0, p2, p3}, Lm8/i;->h(Lm8/e;Ljava/lang/Object;)V

    :cond_0
    invoke-static {p0, p1}, Lm8/k;->a(Lm8/i;Lq7/g;)V

    return-void
.end method

.method private final e(Lq7/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-interface {p1}, Lq7/d;->getContext()Lq7/g;

    move-result-object v0

    invoke-static {v0}, Li8/u1;->f(Lq7/g;)V

    iget-object v1, p0, Lm8/i;->h:Lq7/g;

    if-eq v1, v0, :cond_0

    invoke-direct {p0, v0, v1, p2}, Lm8/i;->a(Lq7/g;Lq7/g;Ljava/lang/Object;)V

    iput-object v0, p0, Lm8/i;->h:Lq7/g;

    :cond_0
    iput-object p1, p0, Lm8/i;->i:Lq7/d;

    invoke-static {}, Lm8/j;->a()Ly7/q;

    move-result-object p1

    iget-object v0, p0, Lm8/i;->e:Ll8/c;

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>"

    invoke-static {p0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, v0, p2, p0}, Ly7/q;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Lkotlin/jvm/internal/k;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    const/4 p2, 0x0

    iput-object p2, p0, Lm8/i;->i:Lq7/d;

    :cond_1
    return-object p1
.end method

.method private final h(Lm8/e;Ljava/lang/Object;)V
    .locals 3

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lm8/e;->e:Ljava/lang/Throwable;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", but then emission attempt of value \'"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lh8/e;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    :try_start_0
    invoke-direct {p0, p2, p1}, Lm8/i;->e(Lq7/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    invoke-static {p2}, Lkotlin/coroutines/jvm/internal/h;->c(Lq7/d;)V

    :cond_0
    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1

    :catchall_0
    move-exception p1

    new-instance v0, Lm8/e;

    invoke-interface {p2}, Lq7/d;->getContext()Lq7/g;

    move-result-object p2

    invoke-direct {v0, p1, p2}, Lm8/e;-><init>(Ljava/lang/Throwable;Lq7/g;)V

    iput-object v0, p0, Lm8/i;->h:Lq7/g;

    throw p1
.end method

.method public getCallerFrame()Lkotlin/coroutines/jvm/internal/e;
    .locals 2

    iget-object v0, p0, Lm8/i;->i:Lq7/d;

    instance-of v1, v0, Lkotlin/coroutines/jvm/internal/e;

    if-eqz v1, :cond_0

    check-cast v0, Lkotlin/coroutines/jvm/internal/e;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public getContext()Lq7/g;
    .locals 1

    iget-object v0, p0, Lm8/i;->h:Lq7/g;

    if-nez v0, :cond_0

    sget-object v0, Lq7/h;->e:Lq7/h;

    :cond_0
    return-object v0
.end method

.method public getStackTraceElement()Ljava/lang/StackTraceElement;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lo7/k;->b(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lm8/e;

    invoke-virtual {p0}, Lm8/i;->getContext()Lq7/g;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lm8/e;-><init>(Ljava/lang/Throwable;Lq7/g;)V

    iput-object v1, p0, Lm8/i;->h:Lq7/g;

    :cond_0
    iget-object v0, p0, Lm8/i;->i:Lq7/d;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    :cond_1
    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public releaseIntercepted()V
    .locals 0

    invoke-super {p0}, Lkotlin/coroutines/jvm/internal/d;->releaseIntercepted()V

    return-void
.end method
