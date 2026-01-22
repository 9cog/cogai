.class public final Lk5/m;
.super Lk5/j;
.source "SourceFile"


# instance fields
.field private final e:Lm5/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/h<",
            "Ljava/lang/String;",
            "Lk5/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lk5/j;-><init>()V

    new-instance v0, Lm5/h;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lm5/h;-><init>(Z)V

    iput-object v0, p0, Lk5/m;->e:Lm5/h;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    if-eq p1, p0, :cond_1

    instance-of v0, p1, Lk5/m;

    if-eqz v0, :cond_0

    check-cast p1, Lk5/m;

    iget-object p1, p1, Lk5/m;->e:Lm5/h;

    iget-object v0, p0, Lk5/m;->e:Lm5/h;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lk5/m;->e:Lm5/h;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public x(Ljava/lang/String;Lk5/j;)V
    .locals 1

    iget-object v0, p0, Lk5/m;->e:Lm5/h;

    if-nez p2, :cond_0

    sget-object p2, Lk5/l;->e:Lk5/l;

    :cond_0
    invoke-virtual {v0, p1, p2}, Lm5/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public y()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lk5/j;",
            ">;>;"
        }
    .end annotation

    iget-object v0, p0, Lk5/m;->e:Lm5/h;

    invoke-virtual {v0}, Lm5/h;->entrySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method
