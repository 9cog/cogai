.class abstract Lq3/u1;
.super Ljava/util/AbstractMap;
.source "SourceFile"


# instance fields
.field private transient e:Ljava/util/Set;

.field private transient f:Ljava/util/Collection;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    return-void
.end method


# virtual methods
.method abstract a()Ljava/util/Set;
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lq3/u1;->e:Ljava/util/Set;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lq3/u1;->a()Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lq3/u1;->e:Ljava/util/Set;

    :cond_0
    return-object v0
.end method

.method public final values()Ljava/util/Collection;
    .locals 1

    iget-object v0, p0, Lq3/u1;->f:Ljava/util/Collection;

    if-nez v0, :cond_0

    new-instance v0, Lq3/t1;

    invoke-direct {v0, p0}, Lq3/t1;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, Lq3/u1;->f:Ljava/util/Collection;

    :cond_0
    return-object v0
.end method
