.class public final Lk7/e0$j$a$a$a;
.super Lkotlin/coroutines/jvm/internal/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk7/e0$j$a$a;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/f;
    c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1$2"
    f = "SharedPreferencesPlugin.kt"
    l = {
        0x88
    }
    m = "emit"
.end annotation


# instance fields
.field synthetic e:Ljava/lang/Object;

.field f:I

.field final synthetic g:Lk7/e0$j$a$a;


# direct methods
.method public constructor <init>(Lk7/e0$j$a$a;Lq7/d;)V
    .locals 0

    iput-object p1, p0, Lk7/e0$j$a$a$a;->g:Lk7/e0$j$a$a;

    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lq7/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lk7/e0$j$a$a$a;->e:Ljava/lang/Object;

    iget p1, p0, Lk7/e0$j$a$a$a;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lk7/e0$j$a$a$a;->f:I

    iget-object p1, p0, Lk7/e0$j$a$a$a;->g:Lk7/e0$j$a$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lk7/e0$j$a$a;->emit(Ljava/lang/Object;Lq7/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
