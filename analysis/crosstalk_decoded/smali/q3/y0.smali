.class final Lq3/y0;
.super Lq3/l0;
.source "SourceFile"


# instance fields
.field private final e:Ljava/lang/Object;

.field private f:I

.field final synthetic g:Lq3/a1;


# direct methods
.method constructor <init>(Lq3/a1;I)V
    .locals 0

    iput-object p1, p0, Lq3/y0;->g:Lq3/a1;

    invoke-direct {p0}, Lq3/l0;-><init>()V

    iget-object p1, p1, Lq3/a1;->g:[Ljava/lang/Object;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object p1, p1, p2

    iput-object p1, p0, Lq3/y0;->e:Ljava/lang/Object;

    iput p2, p0, Lq3/y0;->f:I

    return-void
.end method

.method private final a()V
    .locals 3

    iget v0, p0, Lq3/y0;->f:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v1, p0, Lq3/y0;->g:Lq3/a1;

    invoke-virtual {v1}, Lq3/a1;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v0, p0, Lq3/y0;->e:Ljava/lang/Object;

    iget-object v1, p0, Lq3/y0;->g:Lq3/a1;

    iget v2, p0, Lq3/y0;->f:I

    iget-object v1, v1, Lq3/a1;->g:[Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object v1, v1, v2

    invoke-static {v0, v1}, Lq3/r;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object v0, p0, Lq3/y0;->g:Lq3/a1;

    iget-object v1, p0, Lq3/y0;->e:Ljava/lang/Object;

    invoke-static {v0, v1}, Lq3/a1;->d(Lq3/a1;Ljava/lang/Object;)I

    move-result v0

    iput v0, p0, Lq3/y0;->f:I

    return-void
.end method


# virtual methods
.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/y0;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lq3/y0;->g:Lq3/a1;

    invoke-virtual {v0}, Lq3/a1;->j()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lq3/y0;->e:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-direct {p0}, Lq3/y0;->a()V

    iget v0, p0, Lq3/y0;->f:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v1, p0, Lq3/y0;->g:Lq3/a1;

    iget-object v1, v1, Lq3/a1;->h:[Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object v0, v1, v0

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lq3/y0;->g:Lq3/a1;

    invoke-virtual {v0}, Lq3/a1;->j()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lq3/y0;->e:Ljava/lang/Object;

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-direct {p0}, Lq3/y0;->a()V

    iget v0, p0, Lq3/y0;->f:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lq3/y0;->g:Lq3/a1;

    iget-object v1, p0, Lq3/y0;->e:Ljava/lang/Object;

    invoke-virtual {v0, v1, p1}, Lq3/a1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    return-object p1

    :cond_1
    iget-object v1, p0, Lq3/y0;->g:Lq3/a1;

    iget-object v1, v1, Lq3/a1;->h:[Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    aget-object v2, v1, v0

    aput-object p1, v1, v0

    return-object v2
.end method
