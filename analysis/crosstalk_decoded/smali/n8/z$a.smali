.class final Ln8/z$a;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln8/z;->a(Ly7/l;Ljava/lang/Object;Lq7/g;)Ly7/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Ljava/lang/Throwable;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "TE;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field final synthetic g:Lq7/g;


# direct methods
.method constructor <init>(Ly7/l;Ljava/lang/Object;Lq7/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-TE;",
            "Lo7/r;",
            ">;TE;",
            "Lq7/g;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ln8/z$a;->e:Ly7/l;

    iput-object p2, p0, Ln8/z$a;->f:Ljava/lang/Object;

    iput-object p3, p0, Ln8/z$a;->g:Lq7/g;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    iget-object p1, p0, Ln8/z$a;->e:Ly7/l;

    iget-object v0, p0, Ln8/z$a;->f:Ljava/lang/Object;

    iget-object v1, p0, Ln8/z$a;->g:Lq7/g;

    invoke-static {p1, v0, v1}, Ln8/z;->b(Ly7/l;Ljava/lang/Object;Lq7/g;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Ln8/z$a;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
