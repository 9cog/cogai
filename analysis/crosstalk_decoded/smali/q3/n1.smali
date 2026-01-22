.class public abstract Lq3/n1;
.super Lq3/f1;
.source "SourceFile"

# interfaces
.implements Ljava/util/Set;


# instance fields
.field private transient f:Lq3/k1;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lq3/f1;-><init>()V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-static {p0, p1}, Lq3/g2;->b(Ljava/util/Set;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 1

    invoke-static {p0}, Lq3/g2;->a(Ljava/util/Set;)I

    move-result v0

    return v0
.end method

.method public final v()Lq3/k1;
    .locals 1

    iget-object v0, p0, Lq3/n1;->f:Lq3/k1;

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lq3/n1;->w()Lq3/k1;

    move-result-object v0

    iput-object v0, p0, Lq3/n1;->f:Lq3/k1;

    :cond_0
    return-object v0
.end method

.method w()Lq3/k1;
    .locals 2

    invoke-virtual {p0}, Lq3/f1;->toArray()[Ljava/lang/Object;

    move-result-object v0

    sget v1, Lq3/k1;->g:I

    array-length v1, v0

    invoke-static {v0, v1}, Lq3/k1;->w([Ljava/lang/Object;I)Lq3/k1;

    move-result-object v0

    return-object v0
.end method
