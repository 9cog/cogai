.class final Lf1/m$j;
.super Lkotlin/coroutines/jvm/internal/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf1/m;->t(Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "androidx.datastore.core.SingleProcessDataStore"
    f = "SingleProcessDataStore.kt"
    l = {
        0x142,
        0x15c,
        0x1f9
    }
    m = "readAndInit"
.end annotation


# instance fields
.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:Ljava/lang/Object;

.field h:Ljava/lang/Object;

.field i:Ljava/lang/Object;

.field j:Ljava/lang/Object;

.field synthetic k:Ljava/lang/Object;

.field final synthetic l:Lf1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf1/m<",
            "TT;>;"
        }
    .end annotation
.end field

.field m:I


# direct methods
.method constructor <init>(Lf1/m;Lq7/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf1/m<",
            "TT;>;",
            "Lq7/d<",
            "-",
            "Lf1/m$j;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lf1/m$j;->l:Lf1/m;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lq7/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lf1/m$j;->k:Ljava/lang/Object;

    iget p1, p0, Lf1/m$j;->m:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lf1/m$j;->m:I

    iget-object p1, p0, Lf1/m$j;->l:Lf1/m;

    invoke-static {p1, p0}, Lf1/m;->j(Lf1/m;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
