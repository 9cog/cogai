.class public Lg9/b;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lg9/a;-><init>()V

    const-string v0, "0"

    iput-object v0, p0, Lg9/b;->j:Ljava/lang/String;

    iput-object v0, p0, Lg9/b;->k:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public O()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public P()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lg9/b;->i:Ljava/lang/String;

    const-string v2, "defaultIcon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/b;->j:Ljava/lang/String;

    const-string v2, "silentHandle"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/b;->k:Ljava/lang/String;

    const-string v2, "awesomeDartBGHandle"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/b;->l:Ljava/lang/String;

    const-string v2, "bgHandleClass"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public R(Ljava/lang/String;)Lg9/b;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/b;

    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/b;->R(Ljava/lang/String;)Lg9/b;

    move-result-object p1

    return-object p1
.end method

.method public d(Ljava/util/Map;)Lg9/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/a;"
        }
    .end annotation

    const-class v0, Ljava/lang/String;

    const-string v1, "defaultIcon"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/b;->i:Ljava/lang/String;

    const-string v1, "silentHandle"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/b;->j:Ljava/lang/String;

    const-string v1, "awesomeDartBGHandle"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/b;->k:Ljava/lang/String;

    const-string v1, "bgHandleClass"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lg9/b;->l:Ljava/lang/String;

    return-object p0
.end method
