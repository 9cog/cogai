.class final Li8/p1;
.super Li8/w1;
.source "SourceFile"


# instance fields
.field private final i:Ly7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly7/l<",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ly7/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly7/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lo7/r;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Li8/w1;-><init>()V

    iput-object p1, p0, Li8/p1;->i:Ly7/l;

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Li8/p1;->u(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method

.method public u(Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, Li8/p1;->i:Ly7/l;

    invoke-interface {v0, p1}, Ly7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
