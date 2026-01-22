.class public final Lm8/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ly7/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/q<",
            "Ll8/c<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lm8/j$a;->e:Lm8/j$a;

    const-string v1, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x3

    invoke-static {v0, v1}, Lkotlin/jvm/internal/w;->b(Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly7/q;

    sput-object v0, Lm8/j;->a:Ly7/q;

    return-void
.end method

.method public static final synthetic a()Ly7/q;
    .locals 1

    sget-object v0, Lm8/j;->a:Ly7/q;

    return-object v0
.end method
