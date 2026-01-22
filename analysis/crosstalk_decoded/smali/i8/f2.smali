.class final Li8/f2;
.super Li8/w1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li8/w1;"
    }
.end annotation


# instance fields
.field private final i:Li8/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/m<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Li8/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li8/m<",
            "-TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Li8/w1;-><init>()V

    iput-object p1, p0, Li8/f2;->i:Li8/m;

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Li8/f2;->u(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method

.method public u(Ljava/lang/Throwable;)V
    .locals 2

    invoke-virtual {p0}, Li8/w1;->v()Li8/x1;

    move-result-object p1

    invoke-virtual {p1}, Li8/x1;->a0()Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Li8/z;

    if-eqz v0, :cond_0

    iget-object v0, p0, Li8/f2;->i:Li8/m;

    sget-object v1, Lo7/k;->e:Lo7/k$a;

    check-cast p1, Li8/z;

    iget-object p1, p1, Li8/z;->a:Ljava/lang/Throwable;

    invoke-static {p1}, Lo7/l;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Li8/f2;->i:Li8/m;

    sget-object v1, Lo7/k;->e:Lo7/k$a;

    invoke-static {p1}, Li8/y1;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_0
    invoke-static {p1}, Lo7/k;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lq7/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
