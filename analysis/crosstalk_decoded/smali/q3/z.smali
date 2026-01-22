.class Lq3/z;
.super Lq3/k0;
.source "SourceFile"

# interfaces
.implements Lq3/p1;


# direct methods
.method protected constructor <init>(Ljava/util/Map;)V
    .locals 0

    invoke-direct {p0, p1}, Lq3/k0;-><init>(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Ljava/util/List;
    .locals 0

    invoke-super {p0, p1}, Lq3/k0;->j(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method final h(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 1

    check-cast p2, Ljava/util/List;

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lq3/k0;->k(Ljava/lang/Object;Ljava/util/List;Lq3/h0;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
