.class public final Lq3/lc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/jc;

.field private final b:Ljava/lang/Integer;

.field private final c:Ljava/lang/Integer;

.field private final d:Ljava/lang/Boolean;


# direct methods
.method synthetic constructor <init>(Lq3/ic;Lq3/kc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/ic;->c(Lq3/ic;)Lq3/jc;

    move-result-object p2

    iput-object p2, p0, Lq3/lc;->a:Lq3/jc;

    invoke-static {p1}, Lq3/ic;->e(Lq3/ic;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lq3/lc;->b:Ljava/lang/Integer;

    const/4 p1, 0x0

    iput-object p1, p0, Lq3/lc;->c:Ljava/lang/Integer;

    iput-object p1, p0, Lq3/lc;->d:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final a()Lq3/jc;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/lc;->a:Lq3/jc;

    return-object v0
.end method

.method public final b()Ljava/lang/Integer;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/lc;->b:Ljava/lang/Integer;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p1, p0, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lq3/lc;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lq3/lc;

    iget-object v1, p0, Lq3/lc;->a:Lq3/jc;

    iget-object v3, p1, Lq3/lc;->a:Lq3/jc;

    invoke-static {v1, v3}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lq3/lc;->b:Ljava/lang/Integer;

    iget-object p1, p1, Lq3/lc;->b:Ljava/lang/Integer;

    invoke-static {v1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x0

    invoke-static {p1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {p1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    iget-object v1, p0, Lq3/lc;->a:Lq3/jc;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Lq3/lc;->b:Ljava/lang/Integer;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    const/4 v1, 0x2

    const/4 v2, 0x0

    aput-object v2, v0, v1

    const/4 v1, 0x3

    aput-object v2, v0, v1

    invoke-static {v0}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method
