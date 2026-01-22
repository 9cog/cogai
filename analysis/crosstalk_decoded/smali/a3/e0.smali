.class public final La3/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ll0/a;

.field private final b:Ll0/a;

.field private final c:Lw3/m;

.field private d:I

.field private e:Z


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, La3/e0;->a:Ll0/a;

    invoke-virtual {v0}, Ll0/a;->keySet()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final b(La3/b;Ly2/a;Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, La3/e0;->a:Ll0/a;

    invoke-virtual {v0, p1, p2}, Ll0/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, La3/e0;->b:Ll0/a;

    invoke-virtual {v0, p1, p3}, Ll0/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, p0, La3/e0;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, La3/e0;->d:I

    invoke-virtual {p2}, Ly2/a;->f()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, La3/e0;->e:Z

    :cond_0
    iget p1, p0, La3/e0;->d:I

    if-nez p1, :cond_2

    iget-boolean p1, p0, La3/e0;->e:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, La3/e0;->a:Ll0/a;

    new-instance p2, Lz2/c;

    invoke-direct {p2, p1}, Lz2/c;-><init>(Ll0/a;)V

    iget-object p1, p0, La3/e0;->c:Lw3/m;

    invoke-virtual {p1, p2}, Lw3/m;->b(Ljava/lang/Exception;)V

    return-void

    :cond_1
    iget-object p1, p0, La3/e0;->c:Lw3/m;

    iget-object p2, p0, La3/e0;->b:Ll0/a;

    invoke-virtual {p1, p2}, Lw3/m;->c(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method
