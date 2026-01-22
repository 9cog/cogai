.class public final Lh8/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Lz7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh8/c;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Le8/c;",
        ">;",
        "Lz7/a;"
    }
.end annotation


# instance fields
.field private e:I

.field private f:I

.field private g:I

.field private h:Le8/c;

.field private i:I

.field final synthetic j:Lh8/c;


# direct methods
.method constructor <init>(Lh8/c;)V
    .locals 2

    iput-object p1, p0, Lh8/c$a;->j:Lh8/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lh8/c$a;->e:I

    invoke-static {p1}, Lh8/c;->d(Lh8/c;)I

    move-result v0

    invoke-static {p1}, Lh8/c;->b(Lh8/c;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    const/4 v1, 0x0

    invoke-static {v0, v1, p1}, Le8/d;->e(III)I

    move-result p1

    iput p1, p0, Lh8/c$a;->f:I

    iput p1, p0, Lh8/c$a;->g:I

    return-void
.end method

.method private final b()V
    .locals 6

    iget v0, p0, Lh8/c$a;->g:I

    const/4 v1, 0x0

    if-gez v0, :cond_0

    iput v1, p0, Lh8/c$a;->e:I

    const/4 v0, 0x0

    iput-object v0, p0, Lh8/c$a;->h:Le8/c;

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v0}, Lh8/c;->c(Lh8/c;)I

    move-result v0

    const/4 v2, -0x1

    const/4 v3, 0x1

    if-lez v0, :cond_1

    iget v0, p0, Lh8/c$a;->i:I

    add-int/2addr v0, v3

    iput v0, p0, Lh8/c$a;->i:I

    iget-object v4, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v4}, Lh8/c;->c(Lh8/c;)I

    move-result v4

    if-ge v0, v4, :cond_2

    :cond_1
    iget v0, p0, Lh8/c$a;->g:I

    iget-object v4, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v4}, Lh8/c;->b(Lh8/c;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-le v0, v4, :cond_3

    :cond_2
    new-instance v0, Le8/c;

    iget v1, p0, Lh8/c$a;->f:I

    iget-object v4, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v4}, Lh8/c;->b(Lh8/c;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-static {v4}, Lh8/o;->v(Ljava/lang/CharSequence;)I

    move-result v4

    invoke-direct {v0, v1, v4}, Le8/c;-><init>(II)V

    :goto_0
    iput-object v0, p0, Lh8/c$a;->h:Le8/c;

    :goto_1
    iput v2, p0, Lh8/c$a;->g:I

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v0}, Lh8/c;->a(Lh8/c;)Ly7/p;

    move-result-object v0

    iget-object v4, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v4}, Lh8/c;->b(Lh8/c;)Ljava/lang/CharSequence;

    move-result-object v4

    iget v5, p0, Lh8/c$a;->g:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v0, v4, v5}, Ly7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo7/j;

    if-nez v0, :cond_4

    new-instance v0, Le8/c;

    iget v1, p0, Lh8/c$a;->f:I

    iget-object v4, p0, Lh8/c$a;->j:Lh8/c;

    invoke-static {v4}, Lh8/c;->b(Lh8/c;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-static {v4}, Lh8/o;->v(Ljava/lang/CharSequence;)I

    move-result v4

    invoke-direct {v0, v1, v4}, Le8/c;-><init>(II)V

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, Lo7/j;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-virtual {v0}, Lo7/j;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget v4, p0, Lh8/c$a;->f:I

    invoke-static {v4, v2}, Le8/d;->g(II)Le8/c;

    move-result-object v4

    iput-object v4, p0, Lh8/c$a;->h:Le8/c;

    add-int/2addr v2, v0

    iput v2, p0, Lh8/c$a;->f:I

    if-nez v0, :cond_5

    const/4 v1, 0x1

    :cond_5
    add-int/2addr v2, v1

    goto :goto_1

    :goto_2
    iput v3, p0, Lh8/c$a;->e:I

    :goto_3
    return-void
.end method


# virtual methods
.method public c()Le8/c;
    .locals 3

    iget v0, p0, Lh8/c$a;->e:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-direct {p0}, Lh8/c$a;->b()V

    :cond_0
    iget v0, p0, Lh8/c$a;->e:I

    if-eqz v0, :cond_1

    iget-object v0, p0, Lh8/c$a;->h:Le8/c;

    const-string v2, "null cannot be cast to non-null type kotlin.ranges.IntRange"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/k;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    iput-object v2, p0, Lh8/c$a;->h:Le8/c;

    iput v1, p0, Lh8/c$a;->e:I

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public hasNext()Z
    .locals 2

    iget v0, p0, Lh8/c$a;->e:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    invoke-direct {p0}, Lh8/c$a;->b()V

    :cond_0
    iget v0, p0, Lh8/c$a;->e:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lh8/c$a;->c()Le8/c;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
