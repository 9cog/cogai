.class final Lk8/b$c;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/b;-><init>(ILy7/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/q<",
        "Lq8/b<",
        "*>;",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        "Ly7/l<",
        "-",
        "Ljava/lang/Throwable;",
        "+",
        "Lo7/r;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic e:Lk8/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk8/b<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lk8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/b<",
            "TE;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lk8/b$c;->e:Lk8/b;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lq8/b;Ljava/lang/Object;Ljava/lang/Object;)Ly7/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq8/b<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")",
            "Ly7/l<",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;"
        }
    .end annotation

    new-instance p2, Lk8/b$c$a;

    iget-object v0, p0, Lk8/b$c;->e:Lk8/b;

    invoke-direct {p2, p3, v0, p1}, Lk8/b$c$a;-><init>(Ljava/lang/Object;Lk8/b;Lq8/b;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lq8/b;

    invoke-virtual {p0, p1, p2, p3}, Lk8/b$c;->a(Lq8/b;Ljava/lang/Object;Ljava/lang/Object;)Ly7/l;

    move-result-object p1

    return-object p1
.end method
