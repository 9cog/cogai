.class final Ln6/t$g;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln6/t;->O(Lz5/b;ZLx/q;ZLo6/b;Ly7/l;Ly7/l;Ly7/l;Ly7/l;JLandroid/util/Size;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/l<",
        "Lx/n1;",
        "Lo7/r;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/Double;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ly7/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Double;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Ln6/t$g;->e:Ly7/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lx/n1;)V
    .locals 3

    iget-object v0, p0, Ln6/t$g;->e:Ly7/l;

    invoke-interface {p1}, Lx/n1;->d()F

    move-result p1

    float-to-double v1, p1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-interface {v0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lx/n1;

    invoke-virtual {p0, p1}, Ln6/t$g;->a(Lx/n1;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method
