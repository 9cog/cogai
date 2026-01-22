.class public final Ln8/l0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ln8/h0;

.field private static final b:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "Ljava/lang/Object;",
            "Lq7/g$b;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "Li8/j2<",
            "*>;",
            "Lq7/g$b;",
            "Li8/j2<",
            "*>;>;"
        }
    .end annotation
.end field

.field private static final d:Ly7/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/p<",
            "Ln8/p0;",
            "Lq7/g$b;",
            "Ln8/p0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln8/h0;

    const-string v1, "NO_THREAD_ELEMENTS"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Ln8/l0;->a:Ln8/h0;

    sget-object v0, Ln8/l0$a;->e:Ln8/l0$a;

    sput-object v0, Ln8/l0;->b:Ly7/p;

    sget-object v0, Ln8/l0$b;->e:Ln8/l0$b;

    sput-object v0, Ln8/l0;->c:Ly7/p;

    sget-object v0, Ln8/l0$c;->e:Ln8/l0$c;

    sput-object v0, Ln8/l0;->d:Ly7/p;

    return-void
.end method

.method public static final a(Lq7/g;Ljava/lang/Object;)V
    .locals 2

    sget-object v0, Ln8/l0;->a:Ln8/h0;

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    instance-of v0, p1, Ln8/p0;

    if-eqz v0, :cond_1

    check-cast p1, Ln8/p0;

    invoke-virtual {p1, p0}, Ln8/p0;->b(Lq7/g;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    sget-object v1, Ln8/l0;->c:Ly7/p;

    invoke-interface {p0, v0, v1}, Lq7/g;->u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Li8/j2;

    invoke-interface {v0, p0, p1}, Li8/j2;->N(Lq7/g;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public static final b(Lq7/g;)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, Ln8/l0;->b:Ly7/p;

    invoke-interface {p0, v0, v1}, Lq7/g;->u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/jvm/internal/k;->b(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final c(Lq7/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    invoke-static {p0}, Ln8/l0;->b(Lq7/g;)Ljava/lang/Object;

    move-result-object p1

    :cond_0
    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    if-ne p1, v0, :cond_1

    sget-object p0, Ln8/l0;->a:Ln8/h0;

    goto :goto_0

    :cond_1
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_2

    new-instance v0, Ln8/p0;

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-direct {v0, p0, p1}, Ln8/p0;-><init>(Lq7/g;I)V

    sget-object p1, Ln8/l0;->d:Ly7/p;

    invoke-interface {p0, v0, p1}, Lq7/g;->u(Ljava/lang/Object;Ly7/p;)Ljava/lang/Object;

    move-result-object p0

    goto :goto_0

    :cond_2
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Li8/j2;

    invoke-interface {p1, p0}, Li8/j2;->O(Lq7/g;)Ljava/lang/Object;

    move-result-object p0

    :goto_0
    return-object p0
.end method
