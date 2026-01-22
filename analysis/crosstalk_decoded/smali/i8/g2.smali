.class Li8/g2;
.super Li8/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li8/a<",
        "Lo7/r;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lq7/g;Z)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0, p2}, Li8/a;-><init>(Lq7/g;ZZ)V

    return-void
.end method


# virtual methods
.method protected b0(Ljava/lang/Throwable;)Z
    .locals 1

    invoke-virtual {p0}, Li8/a;->getContext()Lq7/g;

    move-result-object v0

    invoke-static {v0, p1}, Li8/i0;->a(Lq7/g;Ljava/lang/Throwable;)V

    const/4 p1, 0x1

    return p1
.end method
