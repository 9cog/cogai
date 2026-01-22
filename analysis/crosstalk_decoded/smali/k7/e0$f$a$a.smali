.class public final Lk7/e0$f$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll8/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0$f$a;->a(Ll8/c;Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ll8/c<",
        "Li1/d;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ll8/c;

.field final synthetic f:Lk7/e0;

.field final synthetic g:Li1/d$a;


# direct methods
.method public constructor <init>(Ll8/c;Lk7/e0;Li1/d$a;)V
    .locals 0

    iput-object p1, p0, Lk7/e0$f$a$a;->e:Ll8/c;

    iput-object p2, p0, Lk7/e0$f$a$a;->f:Lk7/e0;

    iput-object p3, p0, Lk7/e0$f$a$a;->g:Li1/d$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lk7/e0$f$a$a$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lk7/e0$f$a$a$a;

    iget v1, v0, Lk7/e0$f$a$a$a;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lk7/e0$f$a$a$a;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lk7/e0$f$a$a$a;

    invoke-direct {v0, p0, p2}, Lk7/e0$f$a$a$a;-><init>(Lk7/e0$f$a$a;Lq7/d;)V

    :goto_0
    iget-object p2, v0, Lk7/e0$f$a$a$a;->e:Ljava/lang/Object;

    invoke-static {}, Lr7/b;->c()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Lk7/e0$f$a$a$a;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lo7/l;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lo7/l;->b(Ljava/lang/Object;)V

    iget-object p2, p0, Lk7/e0$f$a$a;->e:Ll8/c;

    check-cast p1, Li1/d;

    iget-object v2, p0, Lk7/e0$f$a$a;->f:Lk7/e0;

    iget-object v4, p0, Lk7/e0$f$a$a;->g:Li1/d$a;

    invoke-virtual {p1, v4}, Li1/d;->b(Li1/d$a;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v2, p1}, Lk7/e0;->q(Lk7/e0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Double;

    iput v3, v0, Lk7/e0$f$a$a$a;->f:I

    invoke-interface {p2, p1, v0}, Ll8/c;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
