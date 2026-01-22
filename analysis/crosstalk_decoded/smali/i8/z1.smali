.class final Li8/z1;
.super Li8/g2;
.source "SourceFile"


# instance fields
.field private final h:Lq7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lq7/d<",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lq7/g;Ly7/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/g;",
            "Ly7/p<",
            "-",
            "Li8/j0;",
            "-",
            "Lq7/d<",
            "-",
            "Lo7/r;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Li8/g2;-><init>(Lq7/g;Z)V

    invoke-static {p2, p0, p0}, Lr7/b;->a(Ly7/p;Ljava/lang/Object;Lq7/d;)Lq7/d;

    move-result-object p1

    iput-object p1, p0, Li8/z1;->h:Lq7/d;

    return-void
.end method


# virtual methods
.method protected q0()V
    .locals 1

    iget-object v0, p0, Li8/z1;->h:Lq7/d;

    invoke-static {v0, p0}, Lo8/a;->b(Lq7/d;Lq7/d;)V

    return-void
.end method
