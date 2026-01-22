.class Ln5/o$i;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Lm5/g;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lk5/w;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Ln5/o$i;->e(Ls5/a;)Lm5/g;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lm5/g;

    invoke-virtual {p0, p1, p2}, Ln5/o$i;->f(Ls5/c;Lm5/g;)V

    return-void
.end method

.method public e(Ls5/a;)Lm5/g;
    .locals 2

    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    sget-object v1, Ls5/b;->NULL:Ls5/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Ls5/a;->K()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, Lm5/g;

    invoke-virtual {p1}, Ls5/a;->O()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Lm5/g;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public f(Ls5/c;Lm5/g;)V
    .locals 0

    invoke-virtual {p1, p2}, Ls5/c;->R(Ljava/lang/Number;)Ls5/c;

    return-void
.end method
