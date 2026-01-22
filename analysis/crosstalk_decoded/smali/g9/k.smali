.class public Lg9/k;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/Long;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/a;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lg9/a;-><init>()V

    iput-object p1, p0, Lg9/k;->i:Ljava/lang/String;

    iput-object p2, p0, Lg9/k;->j:Ljava/lang/String;

    iput-object p3, p0, Lg9/k;->k:Ljava/lang/String;

    iput-object p4, p0, Lg9/k;->l:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lg9/k;->m:Ljava/lang/Long;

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

    iget-object v1, p0, Lg9/k;->i:Ljava/lang/String;

    const-string v2, "title"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/k;->j:Ljava/lang/String;

    const-string v2, "summary"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/k;->k:Ljava/lang/String;

    const-string v2, "messages"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/k;->l:Ljava/lang/String;

    const-string v2, "largeIcon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/k;->m:Ljava/lang/Long;

    const-string v2, "timestamp"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public R(Ljava/lang/String;)Lg9/c;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/c;

    return-object p1
.end method

.method public S(Ljava/util/Map;)Lg9/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/k;"
        }
    .end annotation

    const-class v0, Ljava/lang/String;

    const-string v1, "title"

    const/4 v2, 0x0

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/k;->i:Ljava/lang/String;

    const-string v1, "summary"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/k;->j:Ljava/lang/String;

    const-string v1, "messages"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/k;->k:Ljava/lang/String;

    const-string v1, "largeIcon"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/k;->l:Ljava/lang/String;

    const-class v0, Ljava/lang/Long;

    const-string v1, "timestamp"

    invoke-virtual {p0, p1, v1, v0, v2}, Lg9/a;->i(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lg9/k;->m:Ljava/lang/Long;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/k;->R(Ljava/lang/String;)Lg9/c;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/k;->S(Ljava/util/Map;)Lg9/k;

    move-result-object p1

    return-object p1
.end method
