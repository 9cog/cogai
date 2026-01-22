.class public final Lq3/bh;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/k1;


# direct methods
.method synthetic constructor <init>(Lq3/zg;Lq3/ah;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/zg;->a(Lq3/zg;)Lq3/k1;

    move-result-object p1

    iput-object p1, p0, Lq3/bh;->a:Lq3/k1;

    return-void
.end method


# virtual methods
.method public final a()Lq3/k1;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/bh;->a:Lq3/k1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Lq3/bh;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    check-cast p1, Lq3/bh;

    iget-object v0, p0, Lq3/bh;->a:Lq3/k1;

    iget-object p1, p1, Lq3/bh;->a:Lq3/k1;

    invoke-static {v0, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    iget-object v1, p0, Lq3/bh;->a:Lq3/k1;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-static {v0}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method
