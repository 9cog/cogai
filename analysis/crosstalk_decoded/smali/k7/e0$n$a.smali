.class final Lk7/e0$n$a;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/k;",
        "Ly7/p<",
        "Li1/a;",
        "Lq7/d<",
        "-",
        "Lo7/r;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1"
    f = "SharedPreferencesPlugin.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field e:I

.field synthetic f:Ljava/lang/Object;

.field final synthetic g:Li1/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li1/d$a<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:D


# direct methods
.method constructor <init>(Li1/d$a;DLq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/d$a<",
            "Ljava/lang/Double;",
            ">;D",
            "Lq7/d<",
            "-",
            "Lk7/e0$n$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lk7/e0$n$a;->g:Li1/d$a;

    iput-wide p2, p0, Lk7/e0$n$a;->h:D

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

    return-void
.end method


# virtual methods
.method public final a(Li1/a;Lq7/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/a;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lk7/e0$n$a;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lk7/e0$n$a;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lk7/e0$n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lq7/d;)Lq7/d;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lq7/d<",
            "*>;)",
            "Lq7/d<",
            "Lo7/r;",
            ">;"
        }
    .end annotation

    new-instance v0, Lk7/e0$n$a;

    iget-object v1, p0, Lk7/e0$n$a;->g:Li1/d$a;

    iget-wide v2, p0, Lk7/e0$n$a;->h:D

    invoke-direct {v0, v1, v2, v3, p2}, Lk7/e0$n$a;-><init>(Li1/d$a;DLq7/d;)V

    iput-object p1, v0, Lk7/e0$n$a;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li1/a;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lk7/e0$n$a;->a(Li1/a;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    iget v0, p0, Lk7/e0$n$a;->e:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lk7/e0$n$a;->f:Ljava/lang/Object;

    check-cast p1, Li1/a;

    iget-object v0, p0, Lk7/e0$n$a;->g:Li1/d$a;

    iget-wide v1, p0, Lk7/e0$n$a;->h:D

    invoke-static {v1, v2}, Lkotlin/coroutines/jvm/internal/b;->b(D)Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Li1/a;->j(Li1/d$a;Ljava/lang/Object;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
