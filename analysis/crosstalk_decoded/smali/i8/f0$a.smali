.class final Li8/f0$a;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li8/f0;->a(Lq7/g;Lq7/g;Z)Lq7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/p<",
        "Lq7/g;",
        "Lq7/g$b;",
        "Lq7/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:Li8/f0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Li8/f0$a;

    invoke-direct {v0}, Li8/f0$a;-><init>()V

    sput-object v0, Li8/f0$a;->e:Li8/f0$a;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lq7/g;Lq7/g$b;)Lq7/g;
    .locals 1

    instance-of v0, p2, Li8/e0;

    if-eqz v0, :cond_0

    check-cast p2, Li8/e0;

    invoke-interface {p2}, Li8/e0;->y()Li8/e0;

    move-result-object p2

    invoke-interface {p1, p2}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-interface {p1, p2}, Lq7/g;->l(Lq7/g;)Lq7/g;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lq7/g;

    check-cast p2, Lq7/g$b;

    invoke-virtual {p0, p1, p2}, Li8/f0$a;->a(Lq7/g;Lq7/g$b;)Lq7/g;

    move-result-object p1

    return-object p1
.end method
