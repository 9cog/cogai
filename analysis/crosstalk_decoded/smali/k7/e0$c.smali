.class final Lk7/e0$c;
.super Lkotlin/coroutines/jvm/internal/k;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0;->r(Ljava/lang/String;Ljava/lang/String;Lq7/d;)Ljava/lang/Object;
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
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2"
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
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Ljava/lang/String;


# direct methods
.method constructor <init>(Li1/d$a;Ljava/lang/String;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li1/d$a<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lq7/d<",
            "-",
            "Lk7/e0$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lk7/e0$c;->g:Li1/d$a;

    iput-object p2, p0, Lk7/e0$c;->h:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/k;-><init>(ILq7/d;)V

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

    invoke-virtual {p0, p1, p2}, Lk7/e0$c;->create(Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    check-cast p1, Lk7/e0$c;

    sget-object p2, Lo7/r;->a:Lo7/r;

    invoke-virtual {p1, p2}, Lk7/e0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lq7/d;)Lq7/d;
    .locals 3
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

    new-instance v0, Lk7/e0$c;

    iget-object v1, p0, Lk7/e0$c;->g:Li1/d$a;

    iget-object v2, p0, Lk7/e0$c;->h:Ljava/lang/String;

    invoke-direct {v0, v1, v2, p2}, Lk7/e0$c;-><init>(Li1/d$a;Ljava/lang/String;Lq7/d;)V

    iput-object p1, v0, Lk7/e0$c;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Li1/a;

    check-cast p2, Lq7/d;

    invoke-virtual {p0, p1, p2}, Lk7/e0$c;->a(Li1/a;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    iget v0, p0, Lk7/e0$c;->e:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Lk7/e0$c;->f:Ljava/lang/Object;

    check-cast p1, Li1/a;

    iget-object v0, p0, Lk7/e0$c;->g:Li1/d$a;

    iget-object v1, p0, Lk7/e0$c;->h:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Li1/a;->j(Li1/d$a;Ljava/lang/Object;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
