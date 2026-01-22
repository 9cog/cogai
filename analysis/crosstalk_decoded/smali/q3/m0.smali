.class abstract Lq3/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/w1;


# instance fields
.field private transient e:Ljava/util/Set;

.field private transient f:Ljava/util/Map;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lq3/m0;->e:Ljava/util/Set;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lq3/m0;->f()Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lq3/m0;->e:Ljava/util/Set;

    :cond_0
    return-object v0
.end method

.method public final d()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lq3/m0;->f:Ljava/util/Map;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lq3/m0;->e()Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lq3/m0;->f:Ljava/util/Map;

    :cond_0
    return-object v0
.end method

.method abstract e()Ljava/util/Map;
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    instance-of v0, p1, Lq3/w1;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    :goto_0
    return p1

    :cond_1
    check-cast p1, Lq3/w1;

    invoke-interface {p0}, Lq3/w1;->d()Ljava/util/Map;

    move-result-object v0

    invoke-interface {p1}, Lq3/w1;->d()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method abstract f()Ljava/util/Set;
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, Lq3/m0;->d()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lq3/m0;->d()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
