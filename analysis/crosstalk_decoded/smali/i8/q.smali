.class public final Li8/q;
.super Li8/s1;
.source "SourceFile"


# instance fields
.field public final i:Li8/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li8/m<",
            "*>;"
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
            "*>;)V"
        }
    .end annotation

    invoke-direct {p0}, Li8/s1;-><init>()V

    iput-object p1, p0, Li8/q;->i:Li8/m;

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Li8/q;->u(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method

.method public u(Ljava/lang/Throwable;)V
    .locals 1

    iget-object p1, p0, Li8/q;->i:Li8/m;

    invoke-virtual {p0}, Li8/w1;->v()Li8/x1;

    move-result-object v0

    invoke-virtual {p1, v0}, Li8/m;->u(Li8/q1;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {p1, v0}, Li8/m;->H(Ljava/lang/Throwable;)V

    return-void
.end method
