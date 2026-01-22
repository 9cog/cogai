.class final Ll8/h$b$a;
.super Lkotlin/coroutines/jvm/internal/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll8/h$b;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1"
    f = "Limit.kt"
    l = {
        0x25,
        0x26,
        0x28
    }
    m = "emit"
.end annotation


# instance fields
.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field synthetic g:Ljava/lang/Object;

.field final synthetic h:Ll8/h$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll8/h$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field i:I


# direct methods
.method constructor <init>(Ll8/h$b;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll8/h$b<",
            "-TT;>;",
            "Lq7/d<",
            "-",
            "Ll8/h$b$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Ll8/h$b$a;->h:Ll8/h$b;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lq7/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Ll8/h$b$a;->g:Ljava/lang/Object;

    iget p1, p0, Ll8/h$b$a;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ll8/h$b$a;->i:I

    iget-object p1, p0, Ll8/h$b$a;->h:Ll8/h$b;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Ll8/h$b;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
