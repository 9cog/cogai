.class public final Li8/s;
.super Li8/s1;
.source "SourceFile"

# interfaces
.implements Li8/r;


# instance fields
.field public final i:Li8/t;


# direct methods
.method public constructor <init>(Li8/t;)V
    .locals 0

    invoke-direct {p0}, Li8/s1;-><init>()V

    iput-object p1, p0, Li8/s;->i:Li8/t;

    return-void
.end method


# virtual methods
.method public getParent()Li8/q1;
    .locals 1

    invoke-virtual {p0}, Li8/w1;->v()Li8/x1;

    move-result-object v0

    return-object v0
.end method

.method public i(Ljava/lang/Throwable;)Z
    .locals 1

    invoke-virtual {p0}, Li8/w1;->v()Li8/x1;

    move-result-object v0

    invoke-virtual {v0, p1}, Li8/x1;->M(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Li8/s;->u(Ljava/lang/Throwable;)V

    sget-object p1, Lo7/r;->a:Lo7/r;

    return-object p1
.end method

.method public u(Ljava/lang/Throwable;)V
    .locals 1

    iget-object p1, p0, Li8/s;->i:Li8/t;

    invoke-virtual {p0}, Li8/w1;->v()Li8/x1;

    move-result-object v0

    invoke-interface {p1, v0}, Li8/t;->c(Li8/e2;)V

    return-void
.end method
